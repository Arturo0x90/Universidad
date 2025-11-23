#ifndef PILA_H_INCLUDED
#define PILA_H_INCLUDED

#include <stdio.h>
#include <stdlib.h>
#include <string.h>

// Definición de estructuras
struct nodolista {
    struct nodolista *anterior, *siguiente;
    void *ptr;
    char *identificador;
};

struct tiempo {
    int dia, mes, hora, anio;
};

// Declaración de funciones
struct nodolista *crearlista(void);
struct nodolista *borrartope(struct nodolista *tope);
struct nodolista *introducir(struct nodolista *tope, void *ptr, char *identificador);
struct nodolista *buscarnodo(struct nodolista *tope, char *busqueda, char *tipolista);
struct nodolista *eliminarnodo(struct nodolista *tope, char *busqueda, char *tipolista);
struct nodolista *purgarlista(struct nodolista *tope);
#endif // PILA_H_INCLUDED
