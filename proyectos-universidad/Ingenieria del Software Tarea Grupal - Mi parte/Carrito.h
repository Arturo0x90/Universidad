#ifndef CARRITO_H_INCLUDED
#define CARRITO_H_INCLUDED

typedef struct {
    char *id_cliente; // FK -> Cliente
    int id_carrito; //clave primaria
    char fecha_creacion[11];
} Cesta;

#endif // CARRITO_H_INCLUDED
