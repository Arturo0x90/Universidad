using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace PC_CRAFTING_SIMULATOR
{
    class Materia_prima
    {
        private int peso_p;
        String nombre;
        int peso
        {
            get
            {
                return peso_p;
            }
            set
            {
                if (value > 100 || value < 0)
                    peso_p = -1;
                else
                    peso_p = value;
            }
        }
    }
}
