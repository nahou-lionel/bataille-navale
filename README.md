# Bataille Navale

Jeu de bataille navale en Java avec interface graphique Swing, opposant un joueur humain à une IA.

## Fonctionnalités

- Grille 10×10 avec 4 bateaux (tailles 5, 4, 3, 2)
- Placement manuel (ex. `1A` + orientation H/V) ou aléatoire en un clic
- IA adversaire avec stratégie **Hunt/Target** optimisée par parité
- Animations graphiques pour les tirs (GIF eau, feu, impact)
- Thème visuel FlatLaf (macOS light)

## IA — Stratégie Hunt/Target

L'IA alterne entre deux modes :

- **CHASSE** : tirs aléatoires sur les cases de parité impaire (`ligne + colonne` impair), ce qui réduit de moitié l'espace de recherche tout en garantissant de détecter tous les bateaux.
- **CIBLE** : dès qu'un tir touche un bateau, les 4 cases adjacentes sont ajoutées à une file de priorité. L'IA vide cette file avant de revenir en mode Chasse.

## Prérequis

- Java 11+
- [Apache Ant](https://ant.apache.org/)

## Lancement

```bash
# Compiler et lancer
ant run

# Générer le JAR distribuable + libs + Javadoc dans dist/
ant dist

# Lancer le JAR
java -jar dist/BatailleNavale.jar
```

## Architecture

Le projet suit le patron **MVC** avec le pattern **Observer** :

```
src/
├── Main.java                  # Point d'entrée, initialise la fenêtre (1500×820)
├── model/
│   ├── Orchestrateur.java     # Boucle de jeu, alterne les tours
│   ├── Partie.java            # État de la partie (joueurs, grilles, fin de partie)
│   ├── Joueur.java            # Classe abstraite joueur
│   ├── Humain.java            # Joueur humain
│   ├── JoueurAleatoire.java   # IA Hunt/Target
│   ├── Mer.java               # Grille (bateaux + tirs)
│   ├── Bateau.java            # Bateau (position, orientation, état)
│   ├── Tir.java               # Résultat d'un tir
│   ├── Position.java          # Coordonnées (ligne, colonne)
│   └── AbstractModeleEcoutable.java / EcouteurModele.java  # Pattern Observer
├── controller/
│   ├── Commencez.java         # Saisie du nom, initialisation de la partie
│   ├── Placer.java            # Placement manuel des bateaux
│   ├── Aleatoire.java         # Placement aléatoire
│   └── MerMouseListener.java  # Clics sur la grille adverse (tirs)
└── vue/
    ├── PanelApp.java          # Écran d'accueil
    ├── PanelJeu.java          # Interface de jeu complète
    └── PanelMer.java          # Rendu d'une grille (bateaux + animations)
```

## Dépendances

| Librairie | Version | Rôle |
|---|---|---|
| [FlatLaf](https://www.formdev.com/flatlaf/) | 3.0 | Thème graphique Swing |
