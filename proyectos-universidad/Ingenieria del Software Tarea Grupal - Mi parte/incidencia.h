#ifndef INCIDENCIA_H_INCLUDED
#define INCIDENCIA_H_INCLUDED

typedef struct {
int estado;
int id_trabajador; //fw key trabajador
int id_incidencia; //Clave primaria
int id_cliente; //fw key cliente
char *descripcion;
char fecha_registro[11];

}Incidencia;

#endif // INCIDENCIA_H_INCLUDED
