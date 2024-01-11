# **_CHASSE AU MONSTRE_**

Développés par HOCINE CHEBOUT, ILLIES DOUHAB, MANEL DOUHAB & PAUL-LOUIS GOMIS

Contacts :
* <hocine.chebout.etu@univ-lille.fr>
* <manel.boumansour.etu@univ-lille.fr>
* <illies.douhab.etu@univ-lille.fr>
* <paullouis.gomis.etu@univ-lille.fr>

## Présentation de la "Chasse au Monstre"
> [!NOTE]
>  * `java -jar G4_SAE3A` ou `java --module-path C:\javafx-sdk-18.0.1\lib --add-modules=javafx.controls,javafx.fxml,javafx.media -jar G4_SAE3A.jar` en modifiant le chemin vers vos libs pour excuter le programme
>  * En cas de problème, avec le jar, vous pouvez lancer dans fichier `PlayTurn.java` dans le package `party` avec votre IDE. Une méthode `public static void main(String[] args)` est présente dans ce fichier.
>  * Vous trouverez le sujet en pdf expliquant l'intégralité du projet [ici](doc/Sujet%20SAE.pdf)
>  * Pour générér la documentation du projet, la commande (à faire a la racine du projet) est `javadoc -author -d doc/javadoc -classpath src/main/resources/cam-player-api-base.jar src/main/java/actors/.java src/main/java/exception/.java src/main/java/strategy/.java src/main/java/.java

## Attendus

### Criteres projets

- [x] Une ergonomie qui dépend des joueurs (IA, humains)
- [x] Une IHM pour contrôler les différents personnages (chasseur, monstre)
- [x] De multiples versions des règles (déplacements, plateau de jeu, retour d’information)

### Etat du projet

Pour le moment, il est possible de jouer une partie classique avec 2 joueurs, Humain ou Ordinateur.
Un ecran de menu est disponible avec plusieurs options :
* Jouer une partie classique
* Jouer une partie avec des règles personnalisées
* Voir les règles du jeu
* Voir les Crédits
* Quitter le jeu
Dans les regles personnalisées, il est possible de choisir :
* Importer une configuration pré-enregistrée
* Les dimensions du plateau de jeu
* Le nom des joueurs
* Importé un plateau de jeu pré-enregistré
* Si ils sont humains ou ordinateurs
* Le pourcentage de murs sur le plateau
* Si le monstre peut se déplacé en diagonale
* Le niveau de difficulté de l'ordinateur
* La distance de vue du monstre
* Activé ou non la musique
* Choisir le volume de la musique
* Choisir parmis differents pack de textures

### Nos points forts
* Nous avons respecter la conception MVC pour notre projet.
* Trés bonne cohésion d"équipe et bonne entente : Nous avons tous participé au projet et nous avons tous fait des efforts et se répartissant au mieux les taches en fonction de nos qualités pour que le projet soit le plus réussi possible.
* Nous avons réussi à faire un jeu fonctionnel avec une interface graphique simple d'utilisation et des règles personnalisables.
* Nos IAs sont assez performantes et peuvent battre un joueur humain.
* Nous avons avons tout fait pour respecter les principes SOLID.

### Nos points faibles
* Malgrés notre vigilance, notre code n'est pas parfaitement propre et il reste des choses à améliorer/optimiser.
* Malgré nos efforts, nous n'avons pas réussi à ajouté un mode en réseau.
* Nous n'avons pas pu établir la boucle TDD car nous avions commencé à coder avant de connaitre cette méthode de travail.



### Problèmes rencontrés

<!-- README.md rédigé par HOCINE CHEBOUT -->