# Definition des variables pour plus de clarté
CC = gcc
CFLAGS = -Wall
LDFLAGS = -dynamiclib
LIBNAME = libTwisk.dylib
PROG_O = ../ressources/codeC/programmeC.o

# Compilation de client.o
#client.o: client.c
#	$(CC) $(CFLAGS) -c client.c -o client.o

# Compilation de client2.o
client2.o: client2.c
	$(CC) $(CFLAGS) -c client2.c -o client2.o

# Creation de la bibliothèque dynamique
#$(LIBNAME): $(PROG_O) client.o
#	$(CC) $(LDFLAGS) -o $(LIBNAME) $(PROG_O) client.o

# Creation de la bibliothèque dynamique
$(LIBNAME): $(PROG_O) client2.o
	$(CC) $(LDFLAGS) -o $(LIBNAME) $(PROG_O) client2.o

# Compilation du main
main: main.c $(LIBNAME)
	$(CC) $(CFLAGS) -L. main.c -o main -lTwisk

# Nettoyage des fichiers objets et binaires
clean:
	rm -f client.o client2.o
	rm -f $(LIBNAME)
	rm -f main


