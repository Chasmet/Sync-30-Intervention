# Sync 30 Intervention
Éditeur : Sync 30 Numérique. Android autonome, FR/EN/ES/DE. Photos et dossiers locaux, aide ML Kit embarquée, rapport déterministe. Aucun compte ni serveur requis. La détection n'est pas exhaustive : vérifier et masquer manuellement les données personnelles avant partage.

## Build
JDK 17, Gradle 8.9, Android SDK 35. `gradle :app:assembleDebug` pour test uniquement. Pour publier l'APK stable, configurer les secrets `ANDROID_KEYSTORE_BASE64`, `ANDROID_KEYSTORE_PASSWORD`, `ANDROID_KEY_ALIAS`, `ANDROID_KEY_PASSWORD` avec une clé permanente sauvegardée hors dépôt, puis lancer le workflow Release. Les tags v1, v2… correspondent au versionCode. Ne jamais changer la signature. Version Play future : désactiver le programme de mise à jour externe.
