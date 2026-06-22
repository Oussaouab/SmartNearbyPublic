# Configuration Firebase locale

Le fichier `app/google-services.json` n'est pas inclus dans le repository public pour des raisons de sécurité.

Pour compiler et exécuter l'application localement :

1. Créer ou ouvrir un projet dans Firebase Console.
2. Ajouter une application Android avec le package : `com.oussaouab.smartnearby`.
3. Ajouter le SHA-1 debug, et le SHA-1 release si une version release est prévue.
4. Activer Firebase Authentication.
5. Activer le fournisseur Google Sign-In.
6. Télécharger le fichier `google-services.json` depuis Firebase Console.
7. Copier ce fichier dans :

```text
app/google-services.json
```

Ne jamais publier un fichier `google-services.json` contenant les valeurs réelles d'un projet sensible sans audit préalable.
