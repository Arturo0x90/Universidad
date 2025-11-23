#ifndef TRANSPORTE_H_INCLUDED
#define TRANSPORTE_H_INCLUDED

typedef struct {
int id_transporte; // Clave primaria
int id_venta; // FW KEY
bool estado_envio;
int num_seguimiento;
}Transporte;


#endif // TRANSPORTE_H_INCLUDED
