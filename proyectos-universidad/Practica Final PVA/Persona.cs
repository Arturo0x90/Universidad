using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace PC_CRAFTING_SIMULATOR
{
    class Persona
    {
        private String DNI_p;
        public int ano_nacimiento;
        public String nombre;
        public String DNI
        {
            set
            {
                if (value.Length != 9)
                    DNI_p = null;
            }
            get
            {
                return DNI_p;
            }
        }
    }
}
