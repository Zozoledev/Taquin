<div align="center">

# 🧩 Taquin

**Le jeu du Taquin en Java, construit avec le pattern MVC et l'Observer.**

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Swing](https://img.shields.io/badge/UI-Swing-4B8BBE?style=for-the-badge)
![Pattern](https://img.shields.io/badge/Pattern-MVC%20%2B%20Observer-8A2BE2?style=for-the-badge)

*Projet universitaire · Interfaces Graphiques et Design Patterns · 2025 – 2026*

![Demo](demo.gif)

</div>

---

## 🎯 C'est quoi ?

Le Taquin est un puzzle à glissières : une grille de taille `n × m`, des tuiles numérotées et **une seule case vide**. On ne peut qu'échanger la case vide avec une case voisine. Le puzzle est résolu quand toutes les tuiles sont rangées dans l'ordre, case vide dans le coin en bas à droite.

Le jeu propose deux interfaces au choix : une version **graphique 2D** (Swing) et une version **terminal**.

| Puzzle mélangé | Puzzle résolu |
|:---:|:---:|
| ![mélangé](docs/puzzle-melange.png) | ![résolu](docs/puzzle-resolu.png) |

## ✨ Fonctionnalités

- Grille de taille configurable (`n × m`)
- Mélange aléatoire au démarrage (`randomMizer()`)
- Déplacement des tuiles au **clavier** (`Z` `Q` `S` `D`) ou à la **souris** (clic sur une tuile) en mode graphique
- Détection automatique de la victoire (`playerhaswin()`)
- Compteur de coups
- Deux vues interchangeables sur le même modèle : Swing et terminal

## 🎮 Contrôles

| Touche | Action |
|:---:|---|
| `Z` | Haut |
| `Q` | Gauche |
| `S` | Bas |
| `D` | Droite |
| Clic | Déplace la tuile cliquée si elle est adjacente à la case vide |



> **Prérequis :** JDK 17+ (à adapter selon ta version)

## 🏗️ Architecture

Le projet suit le modèle **MVC**, avec le pattern **Observer** pour que le modèle puisse prévenir les vues sans les connaître.

- **Modèle** (`Matrice`) : gère la grille et toutes les règles du jeu. Il est **totalement indépendant** des autres packages.
- **Vue** (`LauncherGraphic`, `Cell`, `Launcher`) : affiche la matrice, en 2D ou dans le terminal, et capte les clics.
- **Contrôleur** (`Controller`) : reçoit les commandes et agit sur le modèle.

### Le cycle d'une action

1. L'utilisateur appuie sur une touche ou clique
2. Le `Controller` appelle la bonne méthode du modèle (`pressUp()`, `pressLeft()`...)
3. Le modèle modifie sa matrice, puis appelle `fireChangement()`
4. Tous les écouteurs enregistrés reçoivent `modeleMisAJour()` et la vue se redessine

### Diagramme de classes

```mermaid
classDiagram
    class ModeleEcoutable {
        <<interface>>
        +ajouterEcouteur(e)
        +retraitEcouteur(e)
    }
    class EcouteurModele {
        <<interface>>
        +modeleMisAJour(source)
    }
    class AbstractModeleEcoutable {
        <<abstract>>
        #ecouteurs: ArrayList
        +ajouterEcouteur(e)
        +retraitEcouteur(e)
        +fireChangement()
    }
    class Matrice {
        -matrice: int[][]
        -hauteur: int
        -largeur: int
        -cpt: int
        +canSwap()
        +playerhaswin() boolean
        +randomMizer()
        +swapNumber(n1)
        +swap(before, after)
        +pressUp()
        +pressDown()
        +pressLeft()
        +pressRight()
    }
    class Controller {
        -modele: Matrice
        +pressUp()
        +pressDown()
        +pressLeft()
        +pressRight()
    }
    class LauncherGraphic {
        -modele: Matrice
        -cells: ArrayList
        +initGrid()
        +updateGrid()
        +modeleMisAJour(source)
    }
    class Cell {
        -numero: int
        +setNumber(num)
    }
    class Launcher {
        <<Terminal>>
        +start()
        +update()
        +render()
    }

    ModeleEcoutable <|.. AbstractModeleEcoutable
    AbstractModeleEcoutable <|-- Matrice
    EcouteurModele <|.. LauncherGraphic
    Controller --> Matrice
    LauncherGraphic --> Matrice
    LauncherGraphic --> Controller
    LauncherGraphic *-- Cell
```

## 📁 Structure du dépôt

```
.
├── src/
│   ├── modele/        # Matrice, AbstractModeleEcoutable, ModeleEcoutable
│   ├── vue/           # LauncherGraphic, Cell, Launcher (terminal)
│   └── controleur/    # Controller, EcouteurModele
├── docs/              # captures d'écran, rapport
└── README.md
```

> À adapter à l'arborescence réelle du projet.

## 👥 Équipe

| | |
|---|---|
| **Yael Legris** | |
| **Enzo Mottier** | |
| **Riwan Lavenant** | |
| **Jules Renouf** | |

Répartition : deux membres sur le modèle, deux sur la vue (séances 1 et 2), puis développement du contrôleur sur les séances suivantes.


