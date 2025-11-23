#include "pila.h"
#include "gestionador.h"
struct nodolista *agregarcategoria(struct nodolista *tope, char *n_archivo){
char buffer[255];
struct categoria *categoria_a;
int n_categorias;
FILE *fichero;
fichero = fopen(n_archivo, "r");

if(fichero==NULL){
    printf("Ha ocurrido un error con su archivo. Porfavor revise el nombre");
    return tope;
}else{
    fgets(buffer, 8, fichero);
    n_categorias = atoi(buffer);
    if(n_categorias > 10 ){
        printf("Solo se pueden introducir hasta 10 categorias de una sola vez.");
    }
    for(n_categorias;n_categorias>0;n_categorias--){

        /*Reservar espacio para la estructura*/
        categoria_a = (struct categoria *)malloc(sizeof(struct categoria));
        /*Reservar espacio para la fecha*/
        printf("\nRecogiendo la clave de tu categoria");fgets(buffer, 100, fichero);
        categoria_a->clave = (char *)malloc(sizeof(char)*strlen(buffer) + 1);
        strcpy(categoria_a->clave, buffer);

        printf("\nRecogiendo la descripcion de tu categoria");fgets(buffer, 100, fichero);
        categoria_a->descripcion = (char *)malloc(sizeof(char)*strlen(buffer) + 1);
        strcpy(categoria_a->descripcion, buffer);

        printf("\nRecogiendo el nombre de tu categoria");fgets(buffer, 100, fichero);
        categoria_a->nombre = (char *)malloc(sizeof(char)*strlen(buffer) + 1);
        strcpy(categoria_a->nombre, buffer);

        categoria_a->n_piezas = 0;
        tope = introducir(tope, categoria_a, categoria_a->clave);
    printf("\nSe ha agregado tu categoria correctamente.");
    }
    return tope;
}

};


struct nodolista *agregarpieza(struct nodolista *topepiezas, struct nodolista *topecategorias, char *n_archivo){

char buffer[255];
struct pieza *pieza_a;
struct nodolista *nodo_a;
struct categoria *categoria_a;
int n_piezas;
FILE *fichero;
fichero = fopen(n_archivo, "r");

if(fichero==NULL){
    printf("Ha ocurrido un error con su archivo. Porfavor revise el nombre");
    return topepiezas;
}else{
    fgets(buffer, 8, fichero);
    n_piezas = atoi(buffer);
    if(n_piezas > 10 ){
        printf("Solo se pueden introducir hasta 10 clientes de una sola vez.");
    }
    for(n_piezas;n_piezas>0;n_piezas--){

        /*Reservar espacio para la estructura*/
        pieza_a = (struct pieza *)malloc(sizeof(struct pieza));
        /*Reservar espacio para la fecha*/
        pieza_a->fecha = (struct tiempo *)malloc(sizeof(struct tiempo));
        printf("\nRecogiendo el identificador de tu pieza");fgets(buffer, 100, fichero);
        pieza_a->identificador = (char *)malloc(sizeof(char)*strlen(buffer) + 1);
        strcpy(pieza_a->identificador, buffer);

        printf("\nRecogiendo el modelo de tu pieza");fgets(buffer, 100, fichero);
        pieza_a->modelo = (char *)malloc(sizeof(char)*strlen(buffer) + 1);
        strcpy(pieza_a->modelo, buffer);

        printf("\nRecogiendo la descripcion de tu pieza");fgets(buffer, 100, fichero);
        pieza_a->descripcion = (char *)malloc(sizeof(char)*strlen(buffer) + 1);
        strcpy(pieza_a->descripcion, buffer);

        printf("\nRecogiendo el proveedor de tu pieza");fgets(buffer, 100, fichero);
        pieza_a->proveedor = (char *)malloc(sizeof(char)*strlen(buffer) + 1);
        strcpy(pieza_a->proveedor, buffer);

        printf("\nRecogiendo la categoria de tu pieza");fgets(buffer, 100, fichero);
        pieza_a->categoria = (char *)malloc(sizeof(char)*strlen(buffer) + 1);
        strcpy(pieza_a->categoria, buffer);

        printf("\nRecogiendo la fecha de creacion de tu pieza");fgets(buffer, 100, fichero);
        /*Por hacer, usar scanf para separar la fecha*/


        fgets(buffer, 8, fichero);
        pieza_a->n_unidades = atoi(buffer);


        if((nodo_a = buscarnodo(topecategorias, pieza_a->categoria, "categoria"))==NULL){
                /*Tambien se podria poner la categoria de la pieza antes y verificarlo, pero es el formato de archivo que he decidido */

            printf("\nHa ocurrido un error agregando tu pieza, abortando... ");
            free(pieza_a->identificador);
            free(pieza_a->descripcion);
            free(pieza_a->modelo);
            free(pieza_a->proveedor);
            free(pieza_a->fecha);
            return topepiezas;
        }else{
            categoria_a = (struct categoria *)(nodo_a->ptr);
            topepiezas = introducir(topepiezas, (void *)pieza_a, pieza_a->identificador); /*En este caso, el dni actua como identificador unico de cada cliente*/
            (categoria_a->n_piezas)++;
        }


    }
    printf("\nSe ha agregado tu pieza correctamente.");
    return topepiezas;
}


};


struct nodolista *agregarcliente(struct nodolista *tope, char *n_archivo){

char buffer[255];
struct cliente *cliente_a;
int n_clientes;
FILE *fichero;
fichero = fopen(n_archivo, "r");

if(fichero==NULL){
    printf("Ha ocurrido un error con su archivo. Porfavor revise el nombre");
    return tope;
}else{

    fgets(buffer, 8, fichero);
    n_clientes = atoi(buffer);
    if(n_clientes > 10 ){
        printf("Solo se pueden introducir hasta 10 clientes de una sola vez.");
    }
    for(n_clientes;n_clientes>0;n_clientes--){

        /*Reservar espacio para la estructura*/
        cliente_a = (struct cliente *)malloc(sizeof(struct cliente));

        printf("\nRecogiendo el nombre de tu cliente");fgets(buffer, 100, fichero);
        cliente_a->nombre = (char *)malloc(sizeof(char)*strlen(buffer) + 1);
        strcpy(cliente_a->nombre, buffer);

        printf("\nRecogiendo los apellidos de tu cliente");fgets(buffer, 100, fichero);
        cliente_a->apellidos = (char *)malloc(sizeof(char)*strlen(buffer) + 1);
        strcpy(cliente_a->apellidos, buffer);

        printf("\nRecogiendo el dni de tu cliente");fgets(buffer, 100, fichero);
        cliente_a->dni = (char *)malloc(sizeof(char)*strlen(buffer) + 1);
        strcpy(cliente_a->dni, buffer);

        printf("\nRecogiendo la direccion de tu cliente");fgets(buffer, 100, fichero);
        cliente_a->direccion = (char *)malloc(sizeof(char)*strlen(buffer) + 1);
        strcpy(cliente_a->direccion, buffer);

        cliente_a->n_compras = 0;
        /*
        Crear una cabeza para las compras. Una vez creada la cabeza agregar cada compra.
        */
        tope = introducir(tope, (void *)cliente_a, cliente_a->dni); /*En este caso, el dni actua como identificador unico de cada cliente*/
        printf("\nSe ha agregado tu cliente correctamente.");
    }

    return tope;
}


};


struct nodolista *borrarcliente(struct nodolista *tope, char *n_archivo){
char buffer[255];
struct cliente *cliente_a;
struct nodolista *nodo_a;
FILE *fichero;
fichero = fopen(n_archivo, "r");

if(fichero==NULL){
    printf("\nHa ocurrido un error con su archivo. Porfavor revise el nombre");
    return tope;
}else{
    fgets(buffer, 100, fichero);
   if((nodo_a = buscarnodo(tope, buffer, "cliente"))==NULL){
    return tope;
   }
    cliente_a = (struct cliente *)(nodo_a->ptr);

    free(cliente_a->apellidos);
    free(cliente_a->direccion);
    /*Como en las demas, no hago free al dni (identificador) porque ya lo hace la funcion borrartope. Si lo hiciera aqui crashearia el programa*/
    free(cliente_a->nombre);

    /*La pila de compras siempre tendra vacia el puntero a una estructura (void *ptr) */
    for(cliente_a->compras;cliente_a->compras != NULL;cliente_a->n_compras--){
        free(cliente_a->compras->identificador); /*Puedo hacer esto sin buscar ni nada ya que constantemente
        se borra el tope.
    */
        cliente_a->compras = borrartope(cliente_a->compras);
    }
    tope = eliminarnodo(cliente_a, buffer, "cliente");/*PARA MEJORAR:
    HACER UNA FUNCION ELIMINARNODO CON UN NODO DIRECTAMENTE, YA QUE EN ESTE CASO YA LO HEMOS ENCONTRADO
    */
    printf("\nSe ha borrado tu cliente correctamente.");
    return tope;
    }
};


struct nodolista *borrarpieza(struct nodolista *tope, char *n_archivo){
char buffer[255];
struct pieza *pieza_a;
struct nodolista *nodo_a;
FILE *fichero;
fichero = fopen(n_archivo, "r");

if(fichero==NULL){
    printf("\nHa ocurrido un error con su archivo. Porfavor revise el nombre");
    return tope;
}else{

fgets(buffer, 100, fichero);
nodo_a = buscarnodo(tope, buffer, "pieza");
if(nodo_a == NULL){
    printf("Ha ocurrido un error. Abortando...");
    return tope;
}
pieza_a = (struct pieza *)(nodo_a->ptr);

free(pieza_a->proveedor);
free(pieza_a->categoria);
free(pieza_a->fecha);
free(pieza_a->identificador);
free(pieza_a->modelo);
eliminarnodo(tope, buffer, "pieza");
printf("\nSe ha borrado tu pieza correctamente.");
return tope;
}


};


struct nodolista *borrarcategoria(struct nodolista *tope_c, char *n_archivo){

char buffer[255];
struct categoria *categoria_a;
struct nodolista *apoyo;
FILE *fichero;
fichero = fopen(n_archivo, "r");

if(fichero==NULL){
    printf("\nHa ocurrido un error con su archivo. Porfavor revise el nombre");
    return tope_c;
}
fgets(buffer, 100, fichero);

if((apoyo = buscarnodo(tope_c, buffer, "categoria"))==NULL){
    printf("Ha ocurrido un error al borrar tu categoria, abortando...");
}else{

    categoria_a = (struct categoria *)(apoyo->ptr);
    free(categoria_a->descripcion);
    free(categoria_a->nombre);
    tope_c = eliminarnodo(tope_c, buffer, "categoria");
    printf("\nSe ha borrado tu categoria correctamente.");
}

return tope_c;
}







struct nodolista *crearcompra(struct nodolista *tope_c, char *n_archivo, struct nodolista *tope_p){
char buffer[255], decision;
struct cliente *cliente_a;
struct pieza *pieza_a;
struct nodolista *nodo_a;
int *cantidadcompras = malloc(sizeof(int));
char *memoria;
FILE *fichero;
fichero = fopen(n_archivo, "r");

if(fichero==NULL){
    printf("\nHa ocurrido un error con su archivo. Porfavor revise el nombre");
    return tope_c;
}else{
    fgets(buffer, 100, fichero);
    tope_c = buscarnodo(tope_c, buffer, "cliente");
    if(tope_c == NULL){ /*Me aseguro de que exista el cliente*/
        printf("Hubo un error, abortando...");
        return NULL;
    }else{
        cliente_a = (struct cliente *)(tope_c->ptr);
        cliente_a->compras = crearlista();
        fgets(buffer, 8, fichero); //Leer cantidad de compras
        *cantidadcompras = atoi(buffer);
        *cantidadcompras = (*cantidadcompras)+cliente_a->n_compras;
        for(cliente_a->n_compras;(cliente_a->n_compras)<(*cantidadcompras);(cliente_a->n_compras)++){
                /*Esta linea anterior es un poco larga, basicamente en vez de ir desde cero hasta cantidadcompras, reuso el contador de cliente_a
                n_compras para iterar sobre n_compras + las nuevas (empezando desde contador n_compras), para ir sumandole asi uno directamente a cliente_a->n_compras
                */
            fgets(buffer, 100, fichero);
            if((nodo_a = buscarnodo(tope_p, buffer, "pieza")) == NULL){
                printf("\nHa ocurrido un error con identificador de una de tus piezas (%s).", buffer);
                return tope_c;
            }
            pieza_a = (struct pieza *)(nodo_a->ptr);
            if(pieza_a->n_unidades <= 0){
                printf("\nNo quedan unidades de la pieza %s. El programa la descartara y seguira introduciendo las demas. ", buffer);
            }
            if(pieza_a->n_unidades < 2){
                printf("\nQuedan menos de dos piezas de %s, ¿Quiere continuar con el proceso? S/N", buffer);scanf("%c", &decision);
                if(decision != 'S')
                    return tope_c;
            }

            memoria = (char *)malloc(sizeof(char) * strlen(buffer)+1); /*Ir creando memoria*/
            strcpy(memoria, buffer);
            cliente_a->compras = introducir(cliente_a->compras, NULL, memoria);
            printf("\nSe ha agregado tu compra %s correctamente.", cliente_a->compras->identificador);
        }

    }

}
};

informacion(){
char buffer[255];
FILE *fichero;
fichero = fopen("informacion.txt", "r");

if(fichero==NULL){
    printf("\nPORQUE BORRAS/MUEVES EL ARCHIVO DE INFORMACION ._____. WTF ¿Te aburres, verdad?");
    return;
}else{
    for(;(fgets(buffer, 200, fichero))!=NULL;){
        printf("%s", buffer);
    }
}
}
