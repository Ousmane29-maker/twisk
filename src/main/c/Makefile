# Definition des variables pour plus de clarté
CC = gcc
CFLAGS = -Wall
LDFLAGS = -dynamiclib
LIBNAME = libTwisk.dylib
PROG_O = ../ressources/codeC/programmeC.o

# Compilation de client.o
client.o: client.c
	$(CC) $(CFLAGS) -c client.c -o client.o

# Creation de la bibliothèque dynamique
$(LIBNAME): $(PROG_O) client.o
	$(CC) $(LDFLAGS) -o $(LIBNAME) $(PROG_O) client.o

# Compilation du main
main: main.c $(LIBNAME)
	$(CC) $(CFLAGS) -L. main.c -o main -lTwisk

# Nettoyage des fichiers objets et binaires
clean:
	rm -f client.o
	rm -f $(LIBNAME)
	rm -f main
