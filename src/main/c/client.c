#include <stdio.h>
#include "../ressources/codeC/def.h"

//#define ENTREE 0
//#define SORTIE 2
//#define ACTIVITE 1
//
//void simulation(int ids){
//    entrer(ENTREE);
//    delai(6,3);
//    transfert(ENTREE, ACTIVITE);
//    delai(5,2);
//    transfert(ACTIVITE, SORTIE);
//}

#define ENTREE 0
#define ACTIVITE1 1
#define ACTIVITE2 2
#define ACTIVITE3 3
#define SORTIE 4

void simulation(int ids){
    entrer(ENTREE);
    transfert(ENTREE,ACTIVITE1);
    delai(6, 3);
    transfert(ACTIVITE1, ACTIVITE2);
    delai(8, 2);
    transfert(ACTIVITE2, ACTIVITE3);
    delai(5, 3);
    transfert(ACTIVITE3, SORTIE);
    delai(12, 5);

}
