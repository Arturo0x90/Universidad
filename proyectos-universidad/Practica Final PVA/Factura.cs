using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace PC_CRAFTING_SIMULATOR
{
    class Factura
    {

        Pedido pedido;
        int id_factura;
        int coste; /*Se puede extender para hacer que el get sea la funcion de 
                    sumar todos los costes si no esta hecho ya*/
        Cliente cliente;

        /*En todas las clases, se agrega esta funcion busqueda ya que la base de
        datos funciona por referencias y generalmente se requiere una funcion
        que devuelva el objeto que coincida con una clave primaria
 */
        Factura BuscarFacturaPorID(List<Factura> lista, int id_facturaBuscada)
        {
            return lista.SingleOrDefault(busqueda => busqueda.id_factura == id_facturaBuscada);
        }

    }
}
