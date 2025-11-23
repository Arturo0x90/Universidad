using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace PC_CRAFTING_SIMULATOR
{
    class Producto
    {
        String nombre;
        private List<Materia_prima> materia_Primas_p;
        List<Materia_prima> materia_Primas
        {
            get
            {
                return materia_Primas_p;
            }
            set
            {
                if (materia_Primas_p == null)
                {
                    materia_Primas_p = new List<Materia_prima>();
                }
                /*Una vez creada la lista no se vuelve a cambiar el objeto
                 ni a reemplazar. 
                 */
            }
        }
        private int precio_p;
        bool activo = false;
        int precio
        {
            get
            {
                return precio_p;
            }
            set
            {
                if (value > 1000 || value < 0)
                    precio_p = -1;
                else
                    precio_p = value;
            }
        }
    }
}
