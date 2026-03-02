# 🎮 Guess The Number - Jeu Android

Un jeu "Devinez le Nombre" moderne et élégant pour Android, incluant une gestion du score, un historique des tentatives et une persistence des données. Développé en Java avec Material Design.

## ✨ Fonctionnalités

- **Système de Score Dynamique** : Les points sont attribués en fonction de la rapidité avec laquelle vous trouvez le nombre secret. Plus vous devinez vite, plus votre récompense est élevée !
- **Score Persistant** : Grâce à `SharedPreferences`, votre score cumulé est sauvegardé même après avoir fermé l'application ou fait pivoter l'écran.
- **Historique Interactif** : Une liste visuelle de toutes vos tentatives pour la manche en cours, avec un retour immédiat (Trop Grand / Trop Petit).
- **Indicateurs Visuels** : Une barre de progression personnalisée suit vos tentatives restantes (maximum 6).
- **Interface Moderne** : Design "Glassmorphism" avec une `MaterialCardView` pour le score et des boutons avec dégradés personnalisés.
- **Cycle de Jeu Intelligent** : Réinitialisation automatique après une victoire ou un "Game Over", avec des transitions fluides.

## 🛠️ Stack Technique

- **Plateforme** : Android
- **Langage** : Java
- **Composants UI** : 
  - `ConstraintLayout` pour un design réactif.
  - `MaterialCardView` pour l'effet de transparence (glass).
  - `ProgressBar` (Horizontale) pour le suivi des tentatives.
  - `ListView` pour l'historique des essais.
- **Persistance des données** : `SharedPreferences` pour la gestion du score.

## 🚀 Comment Jouer

1. L'application génère un nombre secret aléatoire entre **1 et 100**.
2. Entrez votre proposition dans le champ de saisie et appuyez sur **OK**.
3. Consultez l'**Historique** et l'**Indication** pour savoir si votre nombre est trop grand ou trop petit.
4. Vous avez **6 tentatives** pour trouver le nombre.
5. **Victoire** : Votre score augmente en fonction des tentatives restantes.
6. **Défaite (Game Over)** : Si vous épuisez vos tentatives, votre score actuel est réinitialisé à 0.

## 📂 Structure du Projet

- `MainActivity.java` : Contient la logique du jeu, la persistance du score et la gestion des événements UI.
- `activity_main.xml` : Définition de la mise en page moderne utilisant les composants Material Design.
- `colors.xml` & `strings.xml` : Centralisation du style et de la localisation.
- `drawable/*.xml` : Arrière-plans personnalisés pour l'effet de verre et les dégradés des boutons.

## 📝 Licence

Ce projet est open-source et disponible à des fins éducatives.
