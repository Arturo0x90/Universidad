#ifndef OFERTA_H_INCLUDED
#define OFERTA_H_INCLUDED

typedef struct {
    int id_oferta;
    int id_producto; // FK -> Producto
    float descuento;
    char fecha_inicio[11]; // formato "YYYY-MM-DD"
    char fecha_fin[11];
} Oferta;

#endif // OFERTA_H_INCLUDED
