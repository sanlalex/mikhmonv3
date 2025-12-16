# 🚀 Guide de Démarrage Rapide - MikHmon Android

## En 5 minutes chrono !

### Étape 1 : Prérequis ✅

Téléchargez et installez **Android Studio** :
- 🌐 https://developer.android.com/studio
- Choisissez la version pour votre système (Windows/Mac/Linux)

### Étape 2 : Ouvrir le projet 📂

1. Lancez Android Studio
2. Cliquez sur **"Open"**
3. Naviguez vers le dossier `mikhmonv3/android-app`
4. Cliquez sur **"OK"**

### Étape 3 : Attendre la synchronisation ⏳

Android Studio va automatiquement :
- ✅ Télécharger Gradle
- ✅ Télécharger les dépendances
- ✅ Configurer le projet

**Attendez que la barre de progression en bas disparaisse** (peut prendre 3-5 minutes la première fois)

### Étape 4 : Compiler l'APK 🔨

#### Option A : Avec Android Studio (le plus simple)

1. Cliquez sur **Build** dans le menu
2. Sélectionnez **Build Bundle(s) / APK(s)**
3. Cliquez sur **Build APK(s)**
4. Attendez la notification "APK built successfully"
5. Cliquez sur **locate** pour trouver l'APK

L'APK sera dans : `app/build/outputs/apk/debug/app-debug.apk`

#### Option B : En ligne de commande

```bash
cd android-app

# Sur Linux/Mac
./gradlew assembleDebug

# Sur Windows
gradlew.bat assembleDebug
```

### Étape 5 : Installer sur votre téléphone 📱

#### Méthode 1 : Via USB (Recommandé)

1. **Activez le mode développeur sur votre téléphone** :
   - Allez dans Paramètres > À propos du téléphone
   - Tapez 7 fois sur "Numéro de build"
   - Revenez en arrière et accédez à "Options pour les développeurs"
   - Activez "Débogage USB"

2. **Connectez votre téléphone** à l'ordinateur via USB

3. **Dans Android Studio** :
   - Cliquez sur le bouton ▶️ **Run**
   - Sélectionnez votre appareil dans la liste
   - L'application s'installera automatiquement

#### Méthode 2 : Installation manuelle de l'APK

1. Copiez le fichier `app-debug.apk` sur votre téléphone
2. Sur le téléphone, ouvrez le fichier avec le gestionnaire de fichiers
3. Autorisez l'installation depuis des sources inconnues si demandé
4. Appuyez sur **Installer**

### Étape 6 : Première utilisation 🎉

1. **Lancez l'application** "MikHmon V3"
2. **Accordez les permissions** demandées (obligatoire)
3. **Attendez 3-5 secondes** que le serveur démarre
4. **Connectez-vous** :
   - Utilisateur : `mikhmon`
   - Mot de passe : `1234`

### Étape 7 : Configuration du routeur 🌐

1. Assurez-vous d'être connecté au **même réseau WiFi** que votre routeur Mikrotik
2. Dans MikHmon, allez dans **Settings**
3. Ajoutez votre routeur :
   - **IP** : L'adresse IP de votre routeur (ex: 192.168.88.1)
   - **Username** : admin (ou votre utilisateur Mikrotik)
   - **Password** : Votre mot de passe Mikrotik
4. Cliquez sur **Save**

---

## ⚠️ Problèmes courants et solutions

### 🔴 "Build failed" - Échec de compilation

**Solution** :
```bash
# Nettoyez le projet
cd android-app
./gradlew clean

# Recompilez
./gradlew assembleDebug
```

### 🔴 "Gradle sync failed"

**Solution** :
1. Dans Android Studio, allez dans **File > Invalidate Caches**
2. Cochez toutes les options
3. Cliquez sur **Invalidate and Restart**

### 🔴 "SDK not found"

**Solution** :
1. Dans Android Studio, allez dans **File > Settings** (ou **Preferences** sur Mac)
2. Allez dans **Appearance & Behavior > System Settings > Android SDK**
3. Installez au minimum **Android 13.0 (API 33)**

### 🔴 L'application ne démarre pas sur le téléphone

**Solutions** :
- ✅ Vérifiez que vous avez accordé TOUTES les permissions
- ✅ Redémarrez l'application
- ✅ Désinstallez et réinstallez
- ✅ Vérifiez que votre Android est version 5.0 ou supérieure

### 🔴 "Cannot connect to router"

**Solutions** :
- ✅ Vérifiez que vous êtes sur le même réseau WiFi
- ✅ Vérifiez l'IP du routeur (essayez de ping depuis un navigateur)
- ✅ Vérifiez que l'API Mikrotik est activée sur le routeur
- ✅ Testez les identifiants en vous connectant via Winbox

### 🔴 Les pages PHP ne s'affichent pas

**C'est normal !** Pour le moment, l'application sert les fichiers mais n'exécute pas PHP.

**Solutions** :
1. **Solution temporaire** : Utilisez l'interface pour voir la structure
2. **Solution complète** : Ajoutez les binaires PHP (voir INSTRUCTIONS_FR.md)
3. **Alternative** : Utilisez Termux + PHP + Apache

---

## 🎯 Prochaines étapes

Une fois l'application installée et fonctionnelle :

1. **Changez le mot de passe** par défaut de MikHmon
2. **Configurez vos profils** utilisateurs
3. **Générez vos premiers vouchers**
4. **Testez la connexion** avec un appareil

---

## 📚 Documentation complète

- **README.md** : Documentation technique complète
- **INSTRUCTIONS_FR.md** : Guide détaillé en français
- **QUICKSTART.md** : Ce guide de démarrage rapide

---

## 🆘 Besoin d'aide ?

### Support technique

1. Consultez d'abord ce guide
2. Lisez INSTRUCTIONS_FR.md pour plus de détails
3. Vérifiez les logs Android :
   ```bash
   adb logcat | grep MikHmon
   ```

### Communauté

- 🌐 Site officiel MikHmon : https://laksa19.github.io/
- 💬 Forum MikroTik : https://forum.mikrotik.com/
- 🐛 Issues GitHub : Ouvrez une issue sur le repo

---

## 🎉 C'est tout !

Vous avez maintenant une application Android complète pour gérer vos hotspots Mikrotik !

**Bon courage et bonne gestion de hotspot ! 🚀**

---

### Checklist finale ✓

Avant de déployer en production :

- [ ] Changez les mots de passe par défaut
- [ ] Testez avec votre routeur Mikrotik
- [ ] Testez la génération de vouchers
- [ ] Testez les rapports et statistiques
- [ ] Sauvegardez votre configuration
- [ ] Créez une version signée de l'APK pour production

### Commandes utiles

```bash
# Voir les logs en temps réel
adb logcat | grep -i mikhmon

# Lister les appareils connectés
adb devices

# Installer l'APK via ADB
adb install app/build/outputs/apk/debug/app-debug.apk

# Désinstaller l'application
adb uninstall com.mikhmon.app

# Voir les informations de l'application
adb shell dumpsys package com.mikhmon.app
```

### Raccourcis Android Studio

- `Shift + F10` : Run (Lancer l'app)
- `Ctrl + F9` : Build (Compiler)
- `Shift + F9` : Debug (Déboguer)
- `Alt + 6` : Voir les logs (Logcat)
