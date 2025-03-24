#include "../ressources/codeC/Mac_OS/def.h"

#define NB_ETAPES 7
#define NB_GUICHETS 2
#define NB_CLIENTS 6


int main(int argc, char** argv) {
  int tab_jetons[2] = {2, 5};
  int* tab_num_processus = start_simulation(NB_ETAPES, NB_GUICHETS, NB_CLIENTS, tab_jetons) ;

  // Affichage des numéros des clients
  printf("Les clients : ");
  for (int i = 0; i < NB_CLIENTS; i++) {
      printf("%d", tab_num_processus[i]);
      if (i < NB_CLIENTS - 1) {
          printf(", ") ;
      }
  }
  printf("\n\n");

    int* pos_clients ;
    int stop = 0;
    while(!stop){
        pos_clients = ou_sont_les_clients(NB_ETAPES, NB_CLIENTS) ;
        // Affichage des positions des clients dans chaque etape
          for (int i = 0; i < NB_ETAPES; i++) {
              // i * (NB_CLIENTS + 1) : la postion de la premiere case à l'etape i.
              int nb_client_actuel = pos_clients[i * (NB_CLIENTS + 1)];
              printf("étape %d - %d client", i, nb_client_actuel);
              if (nb_client_actuel > 1) {
                  printf("s : ");
              } else if (nb_client_actuel == 1) {
                  printf(" : ");
              }

              for (int j = 1; j <= nb_client_actuel; j++) {
                  printf("%d", pos_clients[i * (NB_CLIENTS + 1) + j]);
                  if (j < nb_client_actuel) {
                      printf(", ");
                  }
              }
              printf("\n");
               if(i == NB_ETAPES - 1 && nb_client_actuel == NB_CLIENTS){ // conditon d'arrets
                   stop = 1 ;
               }
          }

          sleep(1); // pour voir les deplacements
    }


    nettoyage();


    return 0 ;
}