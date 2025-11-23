#ifndef DEVOLUCION_H_INCLUDED
#define DEVOLUCION_H_INCLUDED

typedef struct {
    int id_devolucion; //Clave primaria
    int id_venta;      // FK -> Venta
    int cantidad;
    char *motivo;
    char fecha_devolucion[11];
} Devolucion;

#endif // DEVOLUCION_H_INCLUDED
