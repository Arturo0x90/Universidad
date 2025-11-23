#include "pila.h"
struct nodolista *crearlista(){
return NULL;
};

struct nodolista *borrartope(struct nodolista *tope){
struct nodolista *apoyo;

        if(tope->anterior==NULL){ //Si es el ultimo
            free(tope);
            return NULL; /*Destruida la lista por completo*/
        }else{
            apoyo = tope->anterior;
            tope->anterior->siguiente = NULL;
            free(tope);
            return apoyo;
        }


};


/*Mi estructura de datos es una pila, ya que no es necesario realizar operaciones del tipo insertar en una posicion especifica. Simplemente se inserta, otra cosa
es para borrar.
*/
struct nodolista *introducir(struct nodolista *tope, void *ptr, char *identificador){
    /*Le pongo un puntero GENERICO a ptr ya que puede ser un puntero de pieza, categoria, etc...;
la idea es que cada nodo almacene su puntero correspondiente, no que existan muchos tipos de nodos. Un puntero ocupa lo que una direccion de memoria, por
lo que simplemente hace falta castearlo a la hora de usarlo como pieza, cliente o categoria y ya.
*/
if(tope == NULL){
    tope = (struct nodolista *)malloc(sizeof(struct nodolista));
    tope->anterior = NULL; //Este sera el final de nuestra lista
}else{
    tope->siguiente = (struct nodolista *)malloc(sizeof(struct nodolista)); /*En mi caso, agrego por encima de la lista (actualizo la cabeza de lista).
    Mi lista es una enlazada (tiene el elemento anterior y el siguiente a la vez)
    */
    tope->siguiente->anterior = tope; /*Enlazo el que acabamos de crear con el desde que venimos
    */
    tope = tope->siguiente; /*El nodo ahora sera el siguiente nodo*/
}
tope->siguiente = NULL;
tope->ptr = ptr;
tope->identificador = identificador; /*Aqui se supone que la memoria ya esta reservada, solo copio el puntero*/
return tope;
};


struct nodolista *buscarnodo(struct nodolista *tope, char *busqueda, char *tipolista){

for(tope;tope!=NULL;tope = tope->anterior){ /*Reuso tope ya que serian instrucciones extra crear un apoyo, pero tope actua como el que va iterando*/
if(strcmp(tope->identificador, busqueda)==0){
    return tope;
}
}
printf("\nNo se ha encontrado tu %s", tipolista);
return NULL;
};


struct nodolista *eliminarnodo(struct nodolista *tope, char *busqueda, char *tipolista){
struct nodolista *apoyo;

if(strcmp(tope->identificador, busqueda) == 0 && tope->anterior == NULL){ /*Solo existe un nodo*/
    free(tope->identificador);
    free(tope);
    return NULL;
}

for(apoyo=tope->anterior;apoyo != NULL;apoyo=apoyo->anterior){
    if(strcmp(apoyo->identificador, busqueda)==0){
        /*Aqui ya tiene que estar liberada de antemano la memoria de la pieza, cliente o categoria*/
        if(apoyo->anterior==NULL){ //Si es la ultima
            apoyo = apoyo->siguiente;
            free(apoyo->anterior);
            free(apoyo->anterior->identificador);
            apoyo->anterior = NULL;
            return tope;
        }else{
            apoyo->anterior->siguiente = apoyo->siguiente;/*Apunto el siguiente del anterior al siguiente del que vamos a borrar*/
            apoyo->siguiente->anterior = apoyo->anterior;
            free(apoyo->identificador);
            free(apoyo);
            return tope;
        }
    }
}
printf("No se ha encontrado tu %s", tipolista);
};

struct nodolista *purgarlista(struct nodolista *tope){

for(;tope!=NULL;){
    tope = borrartope(tope);
}
return NULL;

};

struct pieza{

char *identificador;

char *modelo;

char *proveedor;

char *descripcion;

char *categoria;

struct tiempo *fecha;

int n_unidades;
};
