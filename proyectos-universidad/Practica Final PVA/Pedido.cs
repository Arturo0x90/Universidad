using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace PC_CRAFTING_SIMULATOR
{
    class Pedido 
    {
        List<String> productos = new List<String>();
        int id_pedido;


        /*En todas las clases, se agrega esta funcion busqueda ya que la base de
 datos funciona por referencias y generalmente se requiere una funcion
que devuelva el objeto que coincida con una clave primaria
 */
        Pedido BuscarMateriaPorNombre(List<Pedido> lista, int id_pedido_busqueda)
        {
            return lista.SingleOrDefault(busqueda => busqueda.id_pedido == id_pedido_busqueda);
        }
    }
}
