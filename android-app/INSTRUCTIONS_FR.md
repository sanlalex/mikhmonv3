# MikHmon V3 pour Android - Instructions en Français

## 📱 Qu'est-ce que c'est ?

Cette application transforme **MikHmon V3** (application web PHP) en une application Android installable qui fonctionne de manière autonome sur votre téléphone ou tablette.

## 🎯 Pourquoi cette application ?

- ✅ **Pas besoin de serveur externe** : Tout fonctionne localement sur votre appareil
- ✅ **Portable** : Gérez vos hotspots Mikrotik où que vous soyez
- ✅ **Facile à utiliser** : Une seule application à installer
- ✅ **Hors ligne** : Fonctionne sans connexion Internet (sauf pour se connecter au routeur)

## 📋 Ce qui a été créé

J'ai créé une application Android complète qui contient :

### 1. **Structure Android Native**
- `MainActivity.java` : L'écran principal avec un navigateur intégré (WebView)
- `PhpServerService.java` : Un service qui gère le serveur web local
- `PhpWebServer.java` : Le serveur web qui exécute PHP (basé sur NanoHTTPD)

### 2. **Tous les fichiers PHP de MikHmon**
- Copiés dans `app/src/main/assets/www/`
- Automatiquement installés sur l'appareil au premier lancement

### 3. **Configuration Android**
- Permissions pour accéder au réseau et au stockage
- Icônes et ressources de l'application
- Scripts de compilation Gradle

## 🚀 Comment compiler l'application

### Méthode 1 : Avec Android Studio (Recommandé)

1. **Téléchargez et installez Android Studio**
   - Visitez : https://developer.android.com/studio
   - Installez-le sur votre ordinateur

2. **Ouvrez le projet**
   - Lancez Android Studio
   - Cliquez sur "Open an existing project"
   - Sélectionnez le dossier `android-app`

3. **Attendez la synchronisation**
   - Android Studio va télécharger automatiquement toutes les dépendances
   - Cela peut prendre quelques minutes la première fois

4. **Compilez l'application**
   - Connectez votre téléphone Android via USB (avec le débogage USB activé)
   - OU lancez un émulateur Android
   - Cliquez sur le bouton ▶️ "Run"

5. **Récupérez l'APK**
   - L'APK sera dans `android-app/app/build/outputs/apk/debug/app-debug.apk`
   - Vous pouvez installer cet APK sur n'importe quel appareil Android

### Méthode 2 : En ligne de commande

```bash
# Allez dans le dossier du projet
cd android-app

# Donner les permissions d'exécution au script Gradle (Linux/Mac)
chmod +x gradlew

# Compiler l'APK
./gradlew assembleDebug

# L'APK sera dans : app/build/outputs/apk/debug/app-debug.apk
```

## ⚠️ Point Important : Support PHP

**ATTENTION** : Pour que l'application fonctionne COMPLÈTEMENT, vous devez ajouter les binaires PHP pour Android.

### Pourquoi ?

- PHP ne fonctionne pas nativement sur Android
- Il faut des binaires compilés spécifiquement pour Android
- Sans ça, l'application affichera les fichiers mais ne pourra pas exécuter le code PHP

### Solutions :

#### Solution 1 : Mode Test (Sans PHP complet)
L'application actuelle peut servir les fichiers mais sans exécuter PHP. C'est suffisant pour tester l'interface et la structure.

#### Solution 2 : Ajouter PHP (Pour une application complète)

**Option A - Utiliser des binaires précompilés :**
```bash
# Créez le dossier pour les binaires
mkdir -p android-app/app/src/main/assets/bin

# Téléchargez PHP pour Android depuis :
# - https://github.com/sskaje/php-android
# - https://github.com/termux/termux-packages

# Copiez le binaire php dans :
# android-app/app/src/main/assets/bin/php
```

**Option B - Utiliser une solution alternative :**

J'ai aussi créé le code pour utiliser un serveur PHP alternatif. Vous pouvez :

1. Modifier `PhpWebServer.java` pour utiliser une autre bibliothèque PHP
2. Utiliser des applications existantes comme KSWEB ou Termux
3. Convertir certaines parties PHP en JavaScript (pour fonctionner dans le navigateur)

#### Solution 3 : Utiliser une application serveur existante

Au lieu de compiler PHP, vous pouvez :

1. **Installer Termux** sur Android
2. **Installer PHP dans Termux** :
   ```bash
   pkg install php apache2
   ```
3. **Copier les fichiers MikHmon** dans le dossier web de Termux
4. **Démarrer le serveur** :
   ```bash
   httpd
   ```

## 📦 Installer l'application sur votre téléphone

### Option 1 : Via USB
1. Copiez le fichier `app-debug.apk` sur votre téléphone
2. Ouvrez-le avec un gestionnaire de fichiers
3. Autorisez l'installation depuis des sources inconnues si demandé
4. Installez l'application

### Option 2 : Via ADB
```bash
# Connectez votre téléphone avec le débogage USB activé
adb install android-app/app/build/outputs/apk/debug/app-debug.apk
```

## 🔧 Configuration après installation

1. **Première ouverture**
   - L'application demandera des permissions
   - Acceptez toutes les permissions demandées

2. **Connexion**
   - Utilisateur par défaut : `mikhmon`
   - Mot de passe par défaut : `1234`

3. **Configuration du routeur Mikrotik**
   - Entrez l'adresse IP de votre routeur
   - Entrez les identifiants du routeur
   - Sauvegardez la configuration

## 🐛 Résolution des problèmes

### L'application ne démarre pas
- ✅ Vérifiez que vous avez accordé toutes les permissions
- ✅ Réinstallez l'application
- ✅ Vérifiez que votre Android est version 5.0 ou supérieure

### L'interface ne s'affiche pas
- ✅ Attendez 5-10 secondes au démarrage
- ✅ Vérifiez votre connexion réseau
- ✅ Redémarrez l'application

### Impossible de se connecter au routeur
- ✅ Vérifiez que vous êtes sur le même réseau WiFi que le routeur
- ✅ Vérifiez l'adresse IP du routeur
- ✅ Vérifiez que l'API Mikrotik est activée
- ✅ Vérifiez les identifiants du routeur

### Les pages PHP ne fonctionnent pas
- ⚠️ C'est normal si vous n'avez pas ajouté les binaires PHP
- ✅ Suivez les instructions de la section "Support PHP" ci-dessus

## 📱 Fonctionnalités de l'application

- ✅ Interface complète de MikHmon V3
- ✅ Gestion des utilisateurs hotspot
- ✅ Génération de vouchers
- ✅ Rapports et statistiques
- ✅ Monitoring en temps réel
- ✅ Configuration des profils utilisateurs
- ⚠️ Impression de vouchers (nécessite configuration supplémentaire)

## 🎨 Personnalisation

### Changer l'icône de l'application
1. Remplacez les images dans `app/src/main/res/mipmap-*/`
2. Formats : hdpi, mdpi, xhdpi, xxhdpi, xxxhdpi

### Changer le nom de l'application
1. Modifiez `app/src/main/res/values/strings.xml`
2. Changez `<string name="app_name">MikHmon V3</string>`

### Changer les couleurs
1. Modifiez `app/src/main/res/values/colors.xml`

### Changer le port du serveur
1. Ouvrez `MainActivity.java`
2. Changez `private static final int SERVER_PORT = 8080;`
3. Faites de même dans `PhpServerService.java`

## 🔒 Sécurité

⚠️ **IMPORTANT** :

1. **Changez les mots de passe par défaut**
2. **N'exposez pas l'application sur Internet**
3. **Utilisez un VPN** si vous devez accéder à distance
4. **Sauvegardez vos configurations** régulièrement

## 📊 Améliorations futures possibles

### Version 2.0 (Suggestions)
- [ ] Support PHP natif intégré
- [ ] Interface native Android (sans WebView)
- [ ] Notifications push pour les alertes
- [ ] Widget Android pour les statistiques rapides
- [ ] Support de plusieurs routeurs simultanés
- [ ] Sauvegarde cloud des configurations
- [ ] Mode sombre natif
- [ ] Support tablette optimisé

## 🤝 Besoin d'aide ?

### Pour les problèmes de compilation
1. Consultez la documentation Android Studio
2. Vérifiez que Java JDK est installé
3. Vérifiez que Android SDK est à jour

### Pour les problèmes d'utilisation
1. Consultez la documentation MikHmon : https://laksa19.github.io/
2. Vérifiez les logs Android : `adb logcat | grep MikHmon`

### Pour contribuer
1. Forkez le projet
2. Créez une branche pour vos modifications
3. Soumettez une pull request

## 📄 Licence

GNU General Public License v2.0 - Voir le fichier LICENSE pour plus de détails.

## 👏 Remerciements

- **Laksamadi Guko** - Créateur de MikHmon V3
- **NanoHTTPD** - Pour le serveur web léger
- **Communauté Mikrotik** - Pour le support et les tests

---

**Bon développement ! 🚀**

Si vous avez des questions, n'hésitez pas à ouvrir une issue sur GitHub.
