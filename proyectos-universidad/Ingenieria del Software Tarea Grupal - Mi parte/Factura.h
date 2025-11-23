#ifndef FACTURA_H_INCLUDED
#define FACTURA_H_INCLUDED

typedef struct {
    int id_factura;
    int id_venta;      // FK -> Venta
    char descripcion[255];
} Factura;

#endif // FACTURA_H_INCLUDED
