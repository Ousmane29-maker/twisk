#include <stdio.h>
#include "../ressources/codeC/Mac_OS/def.h"

#define ENTREE 0
#define SORTIE 3
#define GUICHET 1
#define ACTIVITE 2

#define NUM_SEMAPHORE_GUICHET 1

void simulation(int ids){
    entrer(ENTREE);
    delai(6,3);
    transfert(ENTREE, GUICHET);
    P(ids, NUM_SEMAPHORE_GUICHET);
    delai(7,4);
    transfert(GUICHET, ACTIVITE);
    V(ids, NUM_SEMAPHORE_GUICHET);
    delai(5,2);
    transfert(ACTIVITE, SORTIE);
}


