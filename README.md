# 🐍 Jeu Snake – Java Swing

Ce projet est une implémentation du célèbre jeu **Snake** réalisée en **Java Swing**.

## 🚀 Lancer le projet

Placez-vous dans le dossier du projet puis exécutez :
```bash
# Compiler tous les fichiers .java et placer les .class dans l'arborescence correspondant aux packages
javac -d . *.java # Lancer l'application (remplacez 'Affichage' par le nom exact de la classe contenant main,
# et respectez la casse ; si la classe est dans le package 'aff' : aff.Affichage)
java -cp . aff.Affichage
```
## 🎮 Fonctionnalités

- Déplacement fluide du serpent  
- Score affiché et mis à jour en temps réel  
- Interface graphique construite avec Swing  
- Gestion des collisions avec les murs et le corps du serpent  
- Apparition aléatoire de la nourriture

## 📁 Structure du projet

- **aff/** : contient les classes responsables de l'affichage  
- **logic/** : contient la logique du jeu (selon ton organisation)  
- Fichiers `.java` compilables directement  

## 📌 Prérequis

- Java JDK 8 ou supérieur  
- Aucun framework externe nécessaire

---
