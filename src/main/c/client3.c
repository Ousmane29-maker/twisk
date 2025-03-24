#include <stdio.h>
#include <time.h>
#include "../ressources/codeC/Mac_OS/def.h"

#define ENTREE 0
#define SORTIE 6
#define GUICHET1 1
#define ACTIVITE1 2
#define ACTIVITE2 3
#define GUICHET2 4
#define ACTIVITE3 5

#define NUM_SEM_GUICHET1 1
#define NUM_SEM_GUICHET2 2


void simulation(int ids){
    entrer(ENTREE);
    delai(6, 3);
    transfert(ENTREE, GUICHET1);
    P(ids, NUM_SEM_GUICHET1);
    transfert(GUICHET1, ACTIVITE1);
    delai(4, 2);
    V(ids,NUM_SEM_GUICHET1);
    delai(5, 3);
    transfert(ACTIVITE1, ACTIVITE2);
    delai(5, 3);
    transfert(ACTIVITE2, GUICHET2);
    delai(5,2);
    P(ids, NUM_SEM_GUICHET2);
    transfert(GUICHET2, ACTIVITE3);
    delai(2, 1);
    V(ids, NUM_SEM_GUICHET2);
    transfert(ACTIVITE3, SORTIE);

}