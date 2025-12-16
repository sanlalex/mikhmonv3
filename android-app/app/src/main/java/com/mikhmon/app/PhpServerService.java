package com.mikhmon.app;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class PhpServerService extends Service {

    private static final String TAG = "PhpServerService";
    private static final int SERVER_PORT = 8080;
    private PhpWebServer server;

    @Override
    public void onCreate() {
        super.onCreate();
        Log.d(TAG, "Service created");
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        Log.d(TAG, "Starting PHP server...");

        try {
            // Copy PHP files from assets to internal storage
            copyAssetsToInternalStorage();

            // Start the web server
            File wwwDir = new File(getFilesDir(), "www");
            server = new PhpWebServer(SERVER_PORT, wwwDir);
            server.start();

            Log.d(TAG, "PHP Server started on port " + SERVER_PORT);
        } catch (IOException e) {
            Log.e(TAG, "Error starting server", e);
        }

        return START_STICKY;
    }

    private void copyAssetsToInternalStorage() {
        File wwwDir = new File(getFilesDir(), "www");
        if (!wwwDir.exists()) {
            wwwDir.mkdirs();
            try {
                copyAssetFolder("www", wwwDir.getAbsolutePath());
            } catch (IOException e) {
                Log.e(TAG, "Error copying assets", e);
            }
        }
    }

    private void copyAssetFolder(String srcFolder, String destPath) throws IOException {
        String[] files = getAssets().list(srcFolder);
        if (files == null || files.length == 0) {
            // It's a file, copy it
            copyAssetFile(srcFolder, destPath);
            return;
        }

        // It's a folder, create it and copy contents
        File destFolder = new File(destPath);
        if (!destFolder.exists()) {
            destFolder.mkdirs();
        }

        for (String file : files) {
            String srcFile = srcFolder.isEmpty() ? file : srcFolder + "/" + file;
            String destFile = destPath + "/" + file;
            copyAssetFolder(srcFile, destFile);
        }
    }

    private void copyAssetFile(String srcFile, String destFile) throws IOException {
        InputStream in = getAssets().open(srcFile);
        File outFile = new File(destFile);

        // Create parent directories if needed
        File parent = outFile.getParentFile();
        if (parent != null && !parent.exists()) {
            parent.mkdirs();
        }

        OutputStream out = new FileOutputStream(outFile);
        byte[] buffer = new byte[1024];
        int read;
        while ((read = in.read(buffer)) != -1) {
            out.write(buffer, 0, read);
        }
        in.close();
        out.flush();
        out.close();
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (server != null) {
            server.stop();
            Log.d(TAG, "PHP Server stopped");
        }
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}
