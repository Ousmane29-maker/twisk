#!/bin/bash

# Definir la variable d'environnement d'abord
export LD_LIBRARY_PATH=$LD_LIBRARY_PATH:/usr/local/lib

# Compilation du main
echo "Compilation du main..."
make main

# Exécution du main
echo "Exécution du main..."
./main

