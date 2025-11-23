using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Windows.Forms;

namespace PC_CRAFTING_SIMULATOR
{
    public partial class Form1: Form
    {
        public Form1()
        {
            InitializeComponent();
        }

        private void Form1_Load(object sender, EventArgs e)
        {

        }
        private void lbTitulo_Click(object sender, EventArgs e)
        {

        }

        private void btnPedido_Click(object sender, EventArgs e)
        {
            this.Hide();
            Resumen resumenForm = new Resumen();
            resumenForm.Show();
        }

        private void bntLaboratorio_Click(object sender, EventArgs e)
        {
            this.Hide();
            Laboratorio labForm = new Laboratorio();
            labForm.Show();
        }
        private void boton_MouseEnter(object sender, EventArgs e)
        {
            Button b = sender as Button;
            b.FlatAppearance.BorderColor = Color.White;
        }

        private void boton_MouseLeave(object sender, EventArgs e)
        {
            Button b = sender as Button;
            b.FlatAppearance.BorderColor = Color.Lime;
        }

        private void btnSalir_Click(object sender, EventArgs e)
        {
            Application.Exit();
        }
    }
}
