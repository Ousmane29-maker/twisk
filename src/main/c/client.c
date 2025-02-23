#include <stdio.h>
#include "../ressources/codeC/def.h"

#define ENTREE 0
#define SORTIE 2
#define ACTIVITE 1

void simulation(int ids){
    entrer(ENTREE);
    delai(6,3);
    transfert(ENTREE, ACTIVITE);
    delai(5,2);
    transfert(ACTIVITE, SORTIE);
}


