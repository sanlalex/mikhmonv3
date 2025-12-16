package com.mikhmon.app;

import android.util.Log;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

import fi.iki.elonen.NanoHTTPD;

public class PhpWebServer extends NanoHTTPD {

    private static final String TAG = "PhpWebServer";
    private final File wwwRoot;
    private final String phpBinaryPath;

    public PhpWebServer(int port, File wwwRoot) {
        super(port);
        this.wwwRoot = wwwRoot;
        this.phpBinaryPath = wwwRoot.getParentFile().getAbsolutePath() + "/bin/php";
    }

    @Override
    public Response serve(IHTTPSession session) {
        String uri = session.getUri();
        Method method = session.getMethod();

        Log.d(TAG, "Request: " + method + " " + uri);

        // Default to index.php if directory is requested
        if (uri.endsWith("/")) {
            uri += "index.php";
        }

        File file = new File(wwwRoot, uri);

        // Check if file exists
        if (!file.exists()) {
            return newFixedLengthResponse(Response.Status.NOT_FOUND, "text/plain", "File not found");
        }

        try {
            // Handle PHP files
            if (uri.endsWith(".php")) {
                return servePhpFile(file, session);
            } else {
                // Serve static files
                return serveStaticFile(file);
            }
        } catch (IOException e) {
            Log.e(TAG, "Error serving file", e);
            return newFixedLengthResponse(Response.Status.INTERNAL_ERROR, "text/plain", "Internal server error");
        }
    }

    private Response servePhpFile(File phpFile, IHTTPSession session) throws IOException {
        // Check if PHP binary exists
        File phpBinary = new File(phpBinaryPath);
        if (!phpBinary.exists() || !phpBinary.canExecute()) {
            Log.w(TAG, "PHP binary not found or not executable at: " + phpBinaryPath);
            // Fallback: serve PHP file as text for debugging
            return servePlainPhp(phpFile);
        }

        try {
            // Prepare environment variables
            Map<String, String> env = new HashMap<>();
            env.put("REDIRECT_STATUS", "200");
            env.put("SCRIPT_FILENAME", phpFile.getAbsolutePath());
            env.put("QUERY_STRING", session.getQueryParameterString());
            env.put("REQUEST_METHOD", session.getMethod().toString());

            // Build PHP command
            ProcessBuilder pb = new ProcessBuilder(
                phpBinaryPath,
                "-f",
                phpFile.getAbsolutePath()
            );
            pb.redirectErrorStream(true);

            // Add environment variables
            Map<String, String> processEnv = pb.environment();
            processEnv.putAll(env);

            // Execute PHP
            Process process = pb.start();

            // Read output
            StringBuilder output = new StringBuilder();
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String line;
            while ((line = reader.readLine()) != null) {
                output.append(line).append("\n");
            }

            int exitCode = process.waitFor();
            reader.close();

            if (exitCode != 0) {
                Log.e(TAG, "PHP execution failed with exit code: " + exitCode);
                return newFixedLengthResponse(Response.Status.INTERNAL_ERROR, "text/plain",
                    "PHP execution error");
            }

            return newFixedLengthResponse(Response.Status.OK, "text/html", output.toString());

        } catch (Exception e) {
            Log.e(TAG, "Error executing PHP", e);
            return servePlainPhp(phpFile);
        }
    }

    private Response servePlainPhp(File phpFile) throws IOException {
        // Fallback: serve raw PHP content (for debugging)
        FileInputStream fis = new FileInputStream(phpFile);
        return newFixedLengthResponse(Response.Status.OK, "text/plain", fis, phpFile.length());
    }

    private Response serveStaticFile(File file) throws IOException {
        String mimeType = getMimeType(file.getName());
        FileInputStream fis = new FileInputStream(file);
        return newFixedLengthResponse(Response.Status.OK, mimeType, fis, file.length());
    }

    private String getMimeType(String filename) {
        if (filename.endsWith(".html") || filename.endsWith(".htm")) {
            return "text/html";
        } else if (filename.endsWith(".css")) {
            return "text/css";
        } else if (filename.endsWith(".js")) {
            return "application/javascript";
        } else if (filename.endsWith(".json")) {
            return "application/json";
        } else if (filename.endsWith(".png")) {
            return "image/png";
        } else if (filename.endsWith(".jpg") || filename.endsWith(".jpeg")) {
            return "image/jpeg";
        } else if (filename.endsWith(".gif")) {
            return "image/gif";
        } else if (filename.endsWith(".svg")) {
            return "image/svg+xml";
        } else if (filename.endsWith(".ico")) {
            return "image/x-icon";
        }
        return "application/octet-stream";
    }
}
