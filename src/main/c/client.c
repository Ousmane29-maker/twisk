#include <stdio.h>
#include "../ressources/codeC/def.h"

#define ENTREE 0
#define SORTIE 1
#define ACTIVITE 2

void simulation(int ids){
    entrer(ENTREE);
    delai(5,2);
    transfert(ENTREE, ACTIVITE);
    delai(3,2);
    transfert(ACTIVITE, SORTIE);
}