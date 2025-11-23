#ifndef VENTA_H_INCLUDED
#define VENTA_H_INCLUDED

typedef struct {
    int id_venta; //clave primaria
    char fecha_venta[11];
    float precio_total;
    int id_cliente; //fw key cliente
} Venta;

#endif // VENTA_H_INCLUDED
