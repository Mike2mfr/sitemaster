# SiteMaster

Application Android de suivi de chantier : avancement pondéré et planning, plans, matériaux, comparatif de devis, paiements, achats Chine, expéditions, journal, réserves, Espace Pro.

## Structure
- `web/index.html` : l'application complète (un seul fichier HTML, fonctionne aussi dans un navigateur).
- `android/` : l'enveloppe Android (WebView + fonctions natives).
- `build_apk.sh` : fabrique l'APK signé.

## Fabriquer l'APK
Il faut le SDK Android (platform 34, build-tools 34) et Java 17.

```
cp web/index.html android/assets/index.html
./build_apk.sh android /chemin/vers/cle.jks MOT_DE_PASSE sitemaster.apk
```

La clé de signature (`.jks`) n'est **pas** dans ce dépôt. Gardez-la en lieu sûr :
sans elle, on ne peut plus publier de mise à jour qui s'installe par-dessus l'app existante.
