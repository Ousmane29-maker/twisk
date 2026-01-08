# 🎯 Twisk - Simulateur à Événements Discrets

Application JavaFX de simulation à événements discrets permettant de modéliser et visualiser le cheminement de clients dans un système de files d'attente et d'activités.

---

## 📸 Aperçu de l'Application

|                 **Intro**                 |                **Configuration**                |             **Renommage**              |
|:-----------------------------------------:|:-----------------------------------------------:|:--------------------------------------:|
|      ![Intro](screenshots/start.png)      | ![Configuration](screenshots/configuration.png) | ![Renommage](screenshots/renaming.png) |
|              *Commencement*               |           *Configuration d'une étape*           |          *Renommer une étape*          |
|             **Avertissement**             |                 **Simulation**                  |               **Thème**                |
| ![Avertissement](screenshots/warning.png) |    ![Simulation](screenshots/simulation.png)    |    ![Thème](screenshots/styles.png)    |
|              *Avertissement*              |               *Simulation lancée*               |          *Thèmes magnifiques*          |

---

## 📋 Description

**Twisk** est un projet de synthèse académique développé en binôme, implémentant un simulateur à événements discrets. L'application permet de modéliser des systèmes complexes (parcs d'attractions, systèmes de transport, processus industriels) sous forme de graphes, puis de simuler le comportement de clients évoluant dans ces environnements.

Le projet combine **programmation Java** (interface et logique) et **programmation C** (gestion de la simulation multi-processus) avec communication inter-langage via **JNI** (Java Native Interface).

---

## 🎯 Fonctionnalités Principales

### 🎨 Mode Conception
- **Création graphique** : Ajout/suppression d'activités et de guichets par glisser-déposer
- **Gestion des arcs** : Connexion des étapes avec courbes de Bézier et points de contrôle
- **Paramétrage** : Configuration des temps (moyenne ± écart) pour chaque étape
- **Validation** : Vérification de la cohérence du graphe (entrées/sorties, cycles)
- **Sauvegarde/Chargement** : Persistence du monde en format JSON
- **Renommage** : Personnalisation des noms d'étapes

### 🚀 Mode Simulation
- **Multi-processus** : Simulation de N clients (processus C) parcourant le monde
- **Visualisation temps réel** : Affichage animé des clients se déplaçant
- **Gestion des jetons** : Contrôle d'accès aux activités restreintes (guichets)
- **Files d'attente** : Simulation réaliste des attentes devant les guichets
- **Lois statistiques** : Temps d'activité suivant des distributions aléatoires

### 🎨 Personnalisation
- **4 thèmes visuels** : Styles prédéfinis pour l'interface
- **Validation en temps réel** : Alertes pour les configurations invalides
- **Interface intuitive** : Barre d'outils avec icônes explicites

---

## 🏗️ Architecture Technique

### Composants Principaux

```
┌─────────────────────────────────────────────┐
│              JAVA (JavaFX)                  │
│  ┌────────────────────────────────────┐    │
│  │         MondeIG (UI)               │    │
│  │  - Création graphique du graphe    │    │
│  │  - Pattern Observer                │    │
│  └────────────────────────────────────┘    │
│         ▲                                    │
│         │                                    │
│  ┌──────▼──────────────────────────────┐    │
│  │      Monde (Modèle)                 │    │
│  │  - Activité, Guichet                │    │
│  │  - Validation, Génération code C    │    │
│  └─────────────────────────────────────┘    │
│         │                                    │
│         │ JNI (Java Native Interface)       │
│         ▼                                    │
├─────────────────────────────────────────────┤
│              C (Simulation)                 │
│  ┌─────────────────────────────────────┐   │
│  │  Bibliothèque dynamique (.so/.dylib)│   │
│  │  - Gestion multi-processus          │   │
│  │  - Sémaphores (jetons)              │   │
│  │  - Files d'attente                  │   │
│  └─────────────────────────────────────┘   │
└─────────────────────────────────────────────┘
```

### Packages

#### 📦 `twisk.monde`
- **Etape** : Classe abstraite (Activité, Guichet, SasEntree, SasSortie)
- **Monde** : Gestionnaire du graphe, génération du code C
- **GestionnaireEtapes** : Singleton pour la numérotation des étapes

#### 🎨 `twisk.mondeIG`
- **MondeIG** : Modèle graphique du monde (pattern Observer)
- **EtapeIG** : Représentation visuelle des étapes
- **ArcIG** : Courbes de Bézier avec points de contrôle
- **SimulationIG** : Gestion de la simulation graphique
- **ClientIG** : Visualisation des clients en mouvement

#### 🖥️ `twisk.vues`
- **VueMondeIG** : Vue principale de l'application
- **VueEtapeIG** : Rendu graphique des étapes
- **VueArcIG** : Rendu des arcs et courbes
- **VueMenu** : Barre de menus (Fichier, Édition, Monde, Paramètres, Style)
- **Écouteurs** : Gestion des événements (clics, drag & drop)

#### ⚙️ `twisk.simulation`
- **Simulation** : Interface JNI avec le code C
- **Client** : Représentation Java d'un processus client
- **GestionnaireClients** : Suivi de l'état des clients

#### 🛠️ `twisk.outils`
- **KitC** : Compilation et chargement dynamique du code C
- **FabriqueNumero** : Singleton pour génération d'identifiants
- **SaveMondeIG / ChargerMondeIG** : Sérialisation JSON
- **ThreadsManager** : Gestion du thread de simulation

#### ⚠️ `twisk.exceptions`
- **TwiskException** : Hiérarchie d'exceptions personnalisées
- **MondeException**, **ArcException**, **TempsException**

---

## 🛠️ Stack Technique

| Composant | Technologie |
|-----------|-------------|
| **Langage principal** | Java 17+ |
| **Interface graphique** | JavaFX |
| **Simulation** | C (processus natifs) |
| **Communication** | JNI (Java Native Interface) |
| **Bibliothèques natives** | `.so` (Linux), `.dylib` (macOS) |
| **Persistence** | JSON (Gson) |
| **Tests** | JUnit 5 |
| **Documentation** | Javadoc |
| **Build** | IntelliJ IDEA |

---

## 📂 Structure du Projet

```
twisk/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── twisk/
│   │   │       ├── monde/           # Modèle métier (Activité, Guichet, Monde)
│   │   │       ├── mondeIG/         # Modèle graphique (UI)
│   │   │       ├── vues/            # Vues JavaFX et écouteurs
│   │   │       ├── simulation/      # Interface JNI et gestion clients
│   │   │       ├── outils/          # Utilitaires (KitC, Factories, JSON)
│   │   │       ├── exceptions/      # Exceptions personnalisées
│   │   │       ├── MainTwisk.java   # Point d'entrée
│   │   │       └── ClientTwisk.java # Client de test
│   │   ├── c/                       # Code C de test (prototypes)
│   │   └── ressources/
│   │       ├── codeC/
│   │       │   ├── Linux/           # Bibliothèque native Linux
│   │       │   └── Mac_OS/          # Bibliothèque native macOS
│   │       ├── css/
│   │       │   └── styles.css       # Styles de l'interface
│   │       ├── images/              # Icônes de l'interface
│   │       └── META-INF/
│   └── test/
│       └── java/                    # Tests JUnit
├── screenshots/                     # Captures d'écran
├── javadoc/                         # Documentation générée
├── README.md
└── .gitignore
```

---

## 🚀 Installation & Lancement

### Prérequis

- **Java JDK 17** ou supérieur
- **JavaFX SDK** (si non inclus dans le JDK)
- **GCC** (pour compilation du code C)
- **Système d'exploitation** : Linux ou macOS

### Installation

```bash
# Clone le projet
git clone https://github.com/Ousmane29-maker/twisk.git
cd twisk

# Compile (IntelliJ IDEA recommandé)
# Ou avec javac
javac -d out --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls,javafx.fxml src/main/java/twisk/**/*.java
```

### Lancement

```bash
# Avec IntelliJ IDEA
Run → Run 'MainTwisk'

# En ligne de commande
java --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls,javafx.fxml -cp out twisk.MainTwisk
```

---

## 💡 Utilisation

### Création d'un Monde

1. **Ajouter des étapes** : Cliquez sur ➕ Activité ou ➕ Guichet
2. Il existe trois méthodes pour créer des liens entre vos points de contrôle :

    -Ligne directe (Clic-Clic) : Cliquez sur un premier point de contrôle, puis cliquez simplement sur le deuxième pour les relier.

    -Glisser-déposer (Drag & Drop) : Maintenez le clic sur un point de contrôle et faites-le glisser directement sur le point de destination.

    -Ligne courbe (Points intermédiaires) : 1. Cliquez sur le premier point de contrôle. 2. Cliquez deux fois dans l'espace vide entre les deux étapes pour définir l'inflexion de la courbe. 3. Cliquez enfin sur le deuxième point de contrôle pour valider la liaison.
3. **Définir entrée/sortie** : Menu Monde → Définir comme Entrée/Sortie
4. **Configurer** : clic sur une étape Menu-Edition, régler les paramètres
5. **Renommer** : Clic droit → Renommer

### Simulation

1. **Valider le monde** : Le graphe doit avoir au moins une entrée et une sortie
2. **Lancer** : Cliquez sur ▶️ Simuler
3. **Observer** : Les clients (points colorés) se déplacent dans le graphe
4. **Arrêter** : Cliquez sur ⏹️ Stop

### Sauvegarde

- **Sauvegarder** : Fichier → Sauvegarder (format JSON)
- **Charger** : Fichier → Ouvrir

---

## 🔧 Fonctionnalités Techniques Avancées

### Communication Java-C via JNI

```java
// Java : Chargement dynamique de la bibliothèque native
public class Simulation {
    static {
        System.loadLibrary("twisk"); // charge libtwisk.so ou libtwisk.dylib
    }
    
    public native int[] start_simulation(int nbEtapes, int nbClients, int[] tabJetons);
}
```

```c
// C : Implémentation native
JNIEXPORT jintArray JNICALL Java_twisk_simulation_Simulation_start_1simulation
  (JNIEnv *env, jobject obj, jint nbEtapes, jint nbClients, jintArray tabJetons) {
    // Création de N processus clients
    // Gestion des sémaphores (jetons)
    // Retour de l'état des clients
}
```

### Détection Automatique de l'OS

```java
// Compilation dans /tmp pour ne pas polluer l'environnement
String os = System.getProperty("os.name").toLowerCase();
String codeSource = os.contains("linux") ? "codeC/Linux/" : "codeC/Mac_OS/";
```

### Pattern Observer pour l'Interface

```java
// MondeIG notifie toutes les vues lors de modifications
public class MondeIG extends SujetObserve {
    public void ajouter(EtapeIG etape) {
        etapes.add(etape);
        notifierObservateurs(); // Toutes les vues se mettent à jour
    }
}
```

---

## 🧪 Tests

Le projet inclut des tests JUnit complets :

```bash
# Lancer les tests
src/test/java/
├── ClientTest.java
├── EtapeTest.java
├── FabriqueIdentifiantTest.java
├── FabriqueNumeroTest.java
├── GestionnaireClientsTest.java
├── GestionnaireEtapesTest.java
├── MondeTest.java
├── MondeIGTest.java
└── SimulationIGTest.java
```

Tests couverts :
- ✅ Validation de la structure du graphe
- ✅ Génération du code C
- ✅ Gestion des identifiants uniques
- ✅ Chargement/sauvegarde JSON
- ✅ Logique de simulation

---

## 🎓 Concepts Pédagogiques

### Programmation Multi-langage
- **Java** : Interface, logique métier, sérialisation
- **C** : Gestion bas niveau (processus, sémaphores)
- **JNI** : Pont entre les deux mondes

### Design Patterns
- **Observer** : Synchronisation automatique des vues
- **Singleton** : GestionnaireEtapes, FabriqueNumero
- **Factory** : Création d'étapes via les fabriques

### Programmation Système
- **Processus** : `fork()`, `exec()`, `wait()`
- **Sémaphores** : Gestion des jetons (sections critiques)
- **IPC** : Communication inter-processus

### Architecture MVC
- **Modèle** : `Monde`, `Etape`
- **Vue** : `VueMondeIG`, `VueEtapeIG`
- **Contrôleur** : Écouteurs d'événements

---

## 👥 Équipe de Développement

**Binôme :**
- **Ousmane DIA**
- **Xiao QIN**

**Encadrement :**
- Julien Provillard
- Brigitte Wrobel-Dautcourt

**Contexte :** Projet de Synthèse L2 Informatique — Université de Lorraine (2025)

---

## 📄 Licence

Projet académique — Usage éducatif uniquement.

