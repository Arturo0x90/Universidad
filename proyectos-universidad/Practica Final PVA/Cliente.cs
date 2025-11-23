using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace PC_CRAFTING_SIMULATOR
{
    class Cliente : Persona
    {
        int balance;
        private int nivel_p;
        public int nivel
        {
            get
            {
                return nivel_p;
            }
            set
            {
                if (value > 5 || value < 0)
                {

                }
                else
                {
                    nivel_p = value;
                }
            }
        }
    }
}
