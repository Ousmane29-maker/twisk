# Definition des variables pour plus de clarté
CC = gcc
CFLAGS = -Wall
LDFLAGS = -dynamiclib
LIBNAME = libTwisk.dylib
PROG_O = ../ressources/codeC/Mac_OS/programmeC.o


client.o: client.c
	$(CC) $(CFLAGS) -c client.c -o client.o

# Compilation de client2.o
client2.o: client2.c
	$(CC) $(CFLAGS) -c client2.c -o client2.o

client3.o: client3.c
	$(CC) $(CFLAGS) -c client3.c -o client3.o

## Creation de la bibliothèque dynamique avec client.o
#$(LIBNAME): $(PROG_O) client.o
#	$(CC) $(LDFLAGS) -o $(LIBNAME) $(PROG_O) client.o

# Creation de la bibliothèque dynamique avec client2.o
#$(LIBNAME): $(PROG_O) client2.o
#	$(CC) $(LDFLAGS) -o $(LIBNAME) $(PROG_O) client2.o

# Creation de la bibliothèque dynamique avec client3.o
$(LIBNAME): $(PROG_O) client3.o
	$(CC) $(LDFLAGS) -o $(LIBNAME) $(PROG_O) client3.o

# Compilation du main
main: main.c $(LIBNAME)
	$(CC) $(CFLAGS) -L. main.c -o main -lTwisk

# Nettoyage des fichiers objets et binaires
clean:
	rm -f client.o client2.o client3.o
	rm -f $(LIBNAME)
	rm -f main


