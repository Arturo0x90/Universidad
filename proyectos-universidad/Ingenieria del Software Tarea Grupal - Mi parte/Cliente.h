#ifndef CLIENTE_H_INCLUDED
#define CLIENTE_H_INCLUDED
#include "Carrito.h"
#include "Cliente.h"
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
/*Aunque ya estan agregados en las opciones del compilador,
si se copiara el codigo directamente no tiene porque funcionar
asi que se agregan todos los includes manualmente
*/

typedef struct {
    char dni[20]; // PK
    char fecha_registro[11];
} Cliente;

void inicio_sesion(char *dni, int contraseña);
/*bool inicio_sesion(char *dni, int contraseña);*/
bool registrarse(char *dni);
Producto **busqueda_producto(char *busqueda);
Cesta *anadir_cesta(int id_producto, int cantidad); //True OK, false no se ha confirmado la compra
int realizar_pedido(Cesta *cesta, char *numero_tarjeta, int cvv); /*Devuelve el numero de pedido como confirmacion*/
int consultar_pedido(int n_pedido); /*aqui se usarian diferentes codigos numericos para los estados*/
bool solicitar_devolucion(int n_pedido, int id_producto, char *motivoDevolucion);
bool valorar_producto(int id_producto, Valoracion *valoracion);





#endif // CLIENTE_H_INCLUDED
