#ifndef ADMIN_H_INCLUDED
#define ADMIN_H_INCLUDED
#include "Carrito.h"
#include "Devolucion.h"
#include "Factura.h"
#include "Idioma.h"
#include "incidencia.h"
#include "lugar.h"
#include "Oferta.h"
#include "producto.h"
#include "trabajador.h"
#include "transporte.h"
#include "valoracion.h"
#include "Venta.h"

bool inicio_sesion_admin(char *dni, int codigo);
bool anadir_producto(Producto *producto);
bool actualizar_stock(int id_producto, int cantidad);
bool aceptar_devolucion(int id_devolucion); /*Solicitud devolucion == id_devolucion*/

#endif // ADMIN_H_INCLUDED
