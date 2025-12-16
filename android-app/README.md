# MikHmon V3 - Application Android

Cette application Android permet d'utiliser MikHmon V3 directement sur votre appareil Android sans avoir besoin d'un serveur PHP externe.

## Fonctionnalités

- ✅ Serveur web intégré (NanoHTTPD)
- ✅ Interface WebView pour afficher l'application
- ✅ Toutes les fonctionnalités de MikHmon V3
- ✅ Fonctionne hors ligne (après installation)

## Prérequis

Pour compiler cette application, vous aurez besoin de :

- Android Studio (version 4.0 ou supérieure)
- JDK 8 ou supérieur
- SDK Android (API 21 minimum, API 33 recommandé)
- Binaires PHP pour Android (voir section suivante)

## Installation des binaires PHP

**IMPORTANT:** Pour que l'application puisse exécuter du PHP, vous devez ajouter les binaires PHP compilés pour Android.

### Option 1: Utiliser PHP from Termux

1. Téléchargez les binaires PHP depuis [Termux packages](https://github.com/termux/termux-packages)
2. Extrayez le binaire `php` et placez-le dans `app/src/main/assets/bin/php`
3. Assurez-vous que le fichier a les permissions d'exécution

### Option 2: Compiler PHP pour Android

Vous pouvez compiler PHP pour Android en utilisant le NDK (Native Development Kit):

```bash
# Clonez le repo PHP
git clone https://github.com/php/php-src.git
cd php-src

# Configurez et compilez pour Android
./buildconf
./configure --host=arm-linux-androideabi \
    --disable-opcache \
    --disable-cli \
    --enable-embed \
    --without-iconv
make
```

### Option 3: Solution Hybride (Recommandé pour les tests)

Pour tester l'application sans PHP complet, vous pouvez :

1. Modifier `PhpWebServer.java` pour servir les fichiers PHP comme du HTML statique (mode debug)
2. Utiliser une solution serveur comme [PHP-Android](https://github.com/sskaje/php-android)
3. Intégrer [lighttpd-for-android](https://github.com/F-Droid/lighttpd-for-android)

## Structure du projet

```
android-app/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/mikhmon/app/
│   │   │   │   ├── MainActivity.java          # Activité principale
│   │   │   │   ├── PhpServerService.java      # Service du serveur PHP
│   │   │   │   └── PhpWebServer.java          # Serveur web NanoHTTPD
│   │   │   ├── assets/
│   │   │   │   ├── www/                       # Fichiers PHP de MikHmon
│   │   │   │   └── bin/                       # Binaires PHP (à ajouter)
│   │   │   ├── res/                           # Ressources Android
│   │   │   └── AndroidManifest.xml
│   │   └── build.gradle
│   └── proguard-rules.pro
├── build.gradle
├── settings.gradle
└── README.md
```

## Compilation

### Depuis Android Studio

1. Ouvrez Android Studio
2. Sélectionnez "Open an existing project"
3. Naviguez vers le dossier `android-app`
4. Attendez que Gradle synchronise les dépendances
5. Connectez votre appareil Android ou lancez un émulateur
6. Cliquez sur le bouton "Run" (▶️)

### Depuis la ligne de commande

```bash
cd android-app

# Compiler l'APK debug
./gradlew assembleDebug

# Compiler l'APK release
./gradlew assembleRelease

# Installer sur un appareil connecté
./gradlew installDebug
```

L'APK sera généré dans : `app/build/outputs/apk/`

## Configuration

### Permissions

L'application demande les permissions suivantes :

- `INTERNET` : Pour communiquer avec les routeurs Mikrotik
- `ACCESS_NETWORK_STATE` : Pour vérifier la connectivité réseau
- `WRITE_EXTERNAL_STORAGE` : Pour sauvegarder les configurations
- `READ_EXTERNAL_STORAGE` : Pour lire les configurations
- `ACCESS_WIFI_STATE` : Pour gérer les connexions WiFi
- `FOREGROUND_SERVICE` : Pour maintenir le serveur PHP actif

### Port du serveur

Par défaut, le serveur web fonctionne sur le port **8080**. Pour changer le port :

1. Ouvrez `MainActivity.java`
2. Modifiez la constante `SERVER_PORT`
3. Ouvrez `PhpServerService.java`
4. Modifiez également `SERVER_PORT`

## Utilisation

1. Installez l'application sur votre appareil Android
2. Lancez l'application
3. Accordez les permissions demandées
4. Attendez que le serveur démarre (environ 3 secondes)
5. L'interface MikHmon s'affichera automatiquement
6. Connectez-vous avec vos identifiants MikHmon

### Identifiants par défaut

- Utilisateur : `mikhmon`
- Mot de passe : `1234`

## Résolution des problèmes

### L'application ne démarre pas

- Vérifiez que vous avez accordé toutes les permissions
- Vérifiez les logs Android avec `adb logcat`

### Les fichiers PHP ne s'affichent pas correctement

- Assurez-vous que les binaires PHP sont présents dans `assets/bin/php`
- Vérifiez les permissions du binaire PHP
- Consultez les logs avec le tag `PhpWebServer`

### Le serveur ne démarre pas

- Vérifiez que le port 8080 n'est pas déjà utilisé
- Vérifiez que les fichiers ont été correctement copiés dans `/data/data/com.mikhmon.app/files/www/`

### Erreur de connexion au routeur Mikrotik

- Assurez-vous d'être sur le même réseau que le routeur
- Vérifiez l'adresse IP du routeur dans les paramètres
- Vérifiez que l'API Mikrotik est activée sur le routeur

## Optimisations possibles

### Pour améliorer les performances :

1. **Minifier les fichiers PHP et JavaScript**
   - Utilisez des outils comme PHP-CS-Fixer
   - Minifiez les CSS et JS avec UglifyJS

2. **Activer le cache**
   - Implémentez un système de cache pour les fichiers statiques
   - Utilisez SharedPreferences pour les données de configuration

3. **Mode offline**
   - Sauvegardez les données localement
   - Synchronisez quand le réseau est disponible

## Licence

Ce projet est sous licence GNU General Public License v2.0 - voir le fichier [LICENSE](../LICENSE) pour plus de détails.

## Crédits

- **MikHmon V3** : Laksamadi Guko
- **NanoHTTPD** : Projet NanoHTTPD
- **Android Application** : Adaptation pour Android

## Support

Pour toute question ou problème :

1. Consultez la [documentation MikHmon](https://laksa19.github.io/)
2. Ouvrez une issue sur GitHub
3. Rejoignez la communauté MikHmon

## Notes importantes

⚠️ **Attention** : Cette application nécessite des binaires PHP pour Android pour fonctionner correctement. Sans ces binaires, seuls les fichiers statiques (HTML, CSS, JS, images) seront servis.

⚠️ **Sécurité** : Changez les mots de passe par défaut avant d'utiliser l'application en production.

⚠️ **Performance** : Sur certains appareils Android anciens, les performances peuvent être limitées en raison du serveur PHP embarqué.

## Alternatives

Si cette solution ne répond pas à vos besoins, vous pouvez :

1. Utiliser **Termux** avec Apache/Nginx et PHP
2. Utiliser **KSWEB** (serveur web pour Android avec PHP)
3. Utiliser **Server Ultimate** (solution commerciale)
4. Héberger MikHmon sur un serveur externe et y accéder via un navigateur

## Contribution

Les contributions sont les bienvenues ! N'hésitez pas à :

- Reporter des bugs
- Proposer de nouvelles fonctionnalités
- Améliorer la documentation
- Soumettre des pull requests

## Changelog

### Version 1.0 (Initial)

- ✅ Structure de base de l'application Android
- ✅ Serveur web NanoHTTPD intégré
- ✅ Interface WebView
- ✅ Service en arrière-plan pour le serveur PHP
- ✅ Copie automatique des fichiers PHP depuis les assets
- ✅ Support des permissions Android
