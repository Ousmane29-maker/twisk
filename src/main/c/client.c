#include <stdio.h>
#include "../ressources/codeC/def.h"

#define ENTREE 0
#define SORTIE 1
#define ACTIVITE 2

void simulation(int ids){

    printf("Client %d : Commence de la simulation\n", ids);
    entrer(ENTREE);
    printf("Client %d : entrer dans sasEntree\n ", ids);
    transfert(ENTREE, ACTIVITE);
    printf("Client %d : transfer de sasEntree a activite\n", ids);
    delai(12,5);
    printf("Client %d : delais arrete dans l'acticite\n", ids);
    transfert(ACTIVITE, SORTIE);
    printf("Client %d : transfer d'acticite a sasSortie\n", ids);
    printf("Client %d : simulation a fini\n", ids);

}

int main(){
    printf("lancer du programmation du client: \n");
    simulation(1);
    return 0;
}
