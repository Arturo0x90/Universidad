#ifndef GESTIONADOR_H_INCLUDED
#define GESTIONADOR_H_INCLUDED

#ifndef DEFINICIONES_H_INCLUDED
#define DEFINICIONES_H_INCLUDED
#include "pila.h"

struct pieza{

char *identificador;

char *modelo;

char *proveedor;

char *descripcion;

char *categoria;

struct tiempo *fecha;

int n_unidades;
};


struct categoria{

char *clave;

char *nombre;

char *descripcion;

int n_piezas;

};


struct cliente{

char *nombre;

char *apellidos;

char *dni;

char *direccion;

struct nodolista *compras;

int n_compras;

};

struct nodolista *agregarcategoria(struct nodolista *tope, char *n_archivo);
struct nodolista *agregarpieza(struct nodolista *topepiezas, struct nodolista *topecategorias, char *n_archivo);
struct nodolista *agregarcliente(struct nodolista *tope, char *n_archivo);
struct nodolista *borrarcliente(struct nodolista *tope, char *n_archivo);
struct nodolista *borrarpieza(struct nodolista *tope, char *n_archivo);
struct nodolista *borrarcategoria(struct nodolista *tope_c, char *n_archivo);
struct nodolista *crearcompra(struct nodolista *tope_c, char *n_archivo, struct nodolista *tope_p);
void informacion(void);


#endif // DEFINICIONES_H_INCLUDED


#endif // GESTIONADOR_H_INCLUDED
