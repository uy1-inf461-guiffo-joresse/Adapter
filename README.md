# Patron Adapter — INF461 (Devoir n° 1 de structuration)

**Étudiant :** GUIFFO TATCHIM JORESSE — **Matricule :** 25G2037
**Formation :** Master 1 Professionnel SIGL — Université de Yaoundé I
**Enseignante :** Pr KIMBI XAVERIA

Ce dépôt contient le code source des exemples vus en cours et celui de l'exemple modifié pour le patron **Adapter**.

## Contenu

| Package | Rôle |
|---|---|
| `src/exemple1/` | Exemple 1 du cours : `ServeurWeb` (client), interface `Document`, `DocumentHtml`, `DocumentPdf` (adaptateur) et `ComposantPdf` (adapté) |
| `src/exemple2_cours/` | Exemple 2 du cours : interface `Icarre`, `Carre`, `AdaptRectangle` (adaptateur) et `Rectangle` (adapté) |
| `src/exemple3_modifie/` | Variante : ajout du `Trapeze` (adapté) et de `AdaptTrapeze` (adaptateur) sans modifier `Icarre` ni le programme |
| `src/App.java` | Programme principal illustrant les trois exemples |
| `src/tests/` | `ValidationAdapterTest` : contrôles par assertions |
| `docs/` | Diagrammes de classes (PNG et SVG) |

## Compiler et exécuter

Depuis la racine du projet, avec un JDK :

```sh
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out App
java -ea -cp out tests.ValidationAdapterTest
```
