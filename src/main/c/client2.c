#include <stdio.h>
#include "../ressources/codeC/def.h"

#define ENTREE 0
#define ACTIVITE1 1
#define ACTIVITE2 2
#define ACTIVITE3 3
#define SORTIE 4

void simulation(int ids){
    entrer(ENTREE);
    delai(10, 9);
    transfert(ENTREE,ACTIVITE1);
    delai(8, 2);
    transfert(ACTIVITE1, ACTIVITE2);
    delai(5, 3);
    transfert(ACTIVITE2, ACTIVITE3);
    delai(12, 5);
    transfert(ACTIVITE3, SORTIE);


}