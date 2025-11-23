#include "gestionador.h"

int main()
{
    char buffer[255];
    struct nodolista *tope_categorias, *tope_piezas, *tope_clientes;
    int decision = 0;
    tope_piezas = NULL;
    tope_categorias = NULL;
    tope_clientes = NULL;



    for(;;){
    printf("\n1. Crear categoria\n2. Borrar categoria\n3. Introducir pieza\n4. Borrar pieza\n5. Introducir cliente\n6. Borrar cliente\n7. Registrar una compra\n8. INFORMACION SOBRE LOS FORMATOS\nIntroduce una opcion:");
    fflush(stdin);scanf("%d", &decision);

    if(decision == 8){
        informacion();
        continue;
    }
    printf("\nIntroduce el nombre del archivo: ");
    fflush(stdin);gets(buffer);
    switch(decision){
    case 1:
        tope_categorias = agregarcategoria(tope_categorias, buffer);
        break;
    case 2:
        tope_categorias = borrarcategoria(tope_categorias, buffer);
        break;
    case 3:
        tope_piezas = agregarpieza(tope_piezas, tope_categorias, buffer);
        break;
    case 4:
        tope_piezas = borrarpieza(tope_piezas, buffer);
        break;
    case 5:
        tope_clientes = agregarcliente(tope_clientes, buffer);
        break;
    case 6:
        tope_clientes = borrarcliente(tope_clientes, buffer);
        break;
    case 7:
        crearcompra(tope_clientes, buffer, tope_piezas);
        break;
    }
    }


    return 0;
}
