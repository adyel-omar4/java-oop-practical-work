# Activite_pratique — Java OOP + Swing

Projet Maven de référence regroupant les six exercices du TP et une interface Swing minimaliste.

## Prérequis
- JDK 25
- Maven 3.9+ (ou Maven intégré à IntelliJ IDEA)

## Lancer
Depuis le dossier contenant `pom.xml` :

```powershell
mvn clean compile
mvn exec:java
```

L'application démarre sur `app.ActivitePratiqueApp`. Le tableau de bord propose un bouton par exercice ; les résultats s'affichent dans le panneau de sortie.

## Structure
- `app/` : tableau de bord Swing et lancement des démonstrations
- `exercice1/` : héritage — bibliothèque
- `exercice3/` : héritage et redéfinition — véhicules
- `exercice4/` : classe abstraite — employés
- `exercice5/` : abstraction — figures géométriques
- `exercice6/` : interface — empruntable
- `exercice7/` : polymorphisme — paiement

## Intégration à un projet existant
Sauvegardez votre projet avant toute fusion. Comparez les packages et remplacez uniquement les fichiers dont vous avez besoin. Ne copiez pas deux fois une classe portant le même nom dans le même package.
