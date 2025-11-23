#ifndef PRODUCTO_H_INCLUDED
#define PRODUCTO_H_INCLUDED
#include "valoracion.h"
typedef struct {
    int id_producto; //clave primaria
    char *nombre;
    char *descripcion;
    int stock;
    float precio;
    char *categoria;
    Valoracion **valoraciones;
} Producto;

#endif // PRODUCTO_H_INCLUDED
