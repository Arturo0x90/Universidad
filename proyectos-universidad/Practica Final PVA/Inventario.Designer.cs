namespace PC_CRAFTING_SIMULATOR
{
    partial class Inventario
    {
        /// <summary>
        /// Required designer variable.
        /// </summary>
        private System.ComponentModel.IContainer components = null;

        /// <summary>
        /// Clean up any resources being used.
        /// </summary>
        /// <param name="disposing">true if managed resources should be disposed; otherwise, false.</param>
        protected override void Dispose(bool disposing)
        {
            if (disposing && (components != null))
            {
                components.Dispose();
            }
            base.Dispose(disposing);
        }

        #region Windows Form Designer generated code

        /// <summary>
        /// Required method for Designer support - do not modify
        /// the contents of this method with the code editor.
        /// </summary>
        private void InitializeComponent()
        {
            this.ltbMateriasPrimas = new System.Windows.Forms.ListBox();
            this.lbtitulo = new System.Windows.Forms.Label();
            this.pnProductos = new System.Windows.Forms.Panel();
            this.lblProductos = new System.Windows.Forms.Label();
            this.lbProdcuctos = new System.Windows.Forms.ListBox();
            this.btnSiguiente = new System.Windows.Forms.Button();
            this.btnSiguiente2 = new System.Windows.Forms.Button();
            this.btnAñadir2 = new System.Windows.Forms.Button();
            this.panel1 = new System.Windows.Forms.Panel();
            this.label1 = new System.Windows.Forms.Label();
            this.button1 = new System.Windows.Forms.Button();
            this.pnProductos.SuspendLayout();
            this.panel1.SuspendLayout();
            this.SuspendLayout();
            // 
            // ltbMateriasPrimas
            // 
            this.ltbMateriasPrimas.BackColor = System.Drawing.Color.FromArgb(((int)(((byte)(64)))), ((int)(((byte)(64)))), ((int)(((byte)(64)))));
            this.ltbMateriasPrimas.BorderStyle = System.Windows.Forms.BorderStyle.FixedSingle;
            this.ltbMateriasPrimas.Font = new System.Drawing.Font("OCR A Extended", 12F, System.Drawing.FontStyle.Regular, System.Drawing.GraphicsUnit.Point, ((byte)(0)));
            this.ltbMateriasPrimas.ForeColor = System.Drawing.Color.LimeGreen;
            this.ltbMateriasPrimas.FormattingEnabled = true;
            this.ltbMateriasPrimas.ItemHeight = 23;
            this.ltbMateriasPrimas.Location = new System.Drawing.Point(42, 134);
            this.ltbMateriasPrimas.Name = "ltbMateriasPrimas";
            this.ltbMateriasPrimas.Size = new System.Drawing.Size(229, 140);
            this.ltbMateriasPrimas.TabIndex = 24;
            // 
            // lbtitulo
            // 
            this.lbtitulo.AutoSize = true;
            this.lbtitulo.BackColor = System.Drawing.SystemColors.ControlDark;
            this.lbtitulo.Font = new System.Drawing.Font("OCR A Extended", 24.2F, System.Drawing.FontStyle.Bold);
            this.lbtitulo.ForeColor = System.Drawing.Color.LimeGreen;
            this.lbtitulo.Location = new System.Drawing.Point(50, 38);
            this.lbtitulo.Name = "lbtitulo";
            this.lbtitulo.Size = new System.Drawing.Size(695, 43);
            this.lbtitulo.TabIndex = 23;
            this.lbtitulo.Text = "INVERNTARIO DE COMPONENTES";
            // 
            // pnProductos
            // 
            this.pnProductos.BackColor = System.Drawing.Color.Black;
            this.pnProductos.Controls.Add(this.lblProductos);
            this.pnProductos.Controls.Add(this.lbProdcuctos);
            this.pnProductos.Location = new System.Drawing.Point(26, 132);
            this.pnProductos.Name = "pnProductos";
            this.pnProductos.Size = new System.Drawing.Size(318, 354);
            this.pnProductos.TabIndex = 34;
            this.pnProductos.Paint += new System.Windows.Forms.PaintEventHandler(this.pnProductos_Paint);
            // 
            // lblProductos
            // 
            this.lblProductos.AutoSize = true;
            this.lblProductos.BackColor = System.Drawing.Color.FromArgb(((int)(((byte)(67)))), ((int)(((byte)(67)))), ((int)(((byte)(67)))));
            this.lblProductos.Font = new System.Drawing.Font("OCR A Extended", 18F, System.Drawing.FontStyle.Regular, System.Drawing.GraphicsUnit.Point, ((byte)(0)));
            this.lblProductos.ForeColor = System.Drawing.Color.LimeGreen;
            this.lblProductos.Location = new System.Drawing.Point(61, 38);
            this.lblProductos.Name = "lblProductos";
            this.lblProductos.Size = new System.Drawing.Size(176, 32);
            this.lblProductos.TabIndex = 32;
            this.lblProductos.Text = "Productos";
            this.lblProductos.Click += new System.EventHandler(this.lblProductos_Click);
            // 
            // lbProdcuctos
            // 
            this.lbProdcuctos.BackColor = System.Drawing.Color.FromArgb(((int)(((byte)(64)))), ((int)(((byte)(64)))), ((int)(((byte)(64)))));
            this.lbProdcuctos.BorderStyle = System.Windows.Forms.BorderStyle.FixedSingle;
            this.lbProdcuctos.Font = new System.Drawing.Font("OCR A Extended", 12F, System.Drawing.FontStyle.Regular, System.Drawing.GraphicsUnit.Point, ((byte)(0)));
            this.lbProdcuctos.ForeColor = System.Drawing.Color.LimeGreen;
            this.lbProdcuctos.FormattingEnabled = true;
            this.lbProdcuctos.ItemHeight = 23;
            this.lbProdcuctos.Location = new System.Drawing.Point(50, 134);
            this.lbProdcuctos.Name = "lbProdcuctos";
            this.lbProdcuctos.Size = new System.Drawing.Size(221, 140);
            this.lbProdcuctos.TabIndex = 31;
            this.lbProdcuctos.Visible = false;
            // 
            // btnSiguiente
            // 
            this.btnSiguiente.BackColor = System.Drawing.Color.Black;
            this.btnSiguiente.FlatStyle = System.Windows.Forms.FlatStyle.Flat;
            this.btnSiguiente.Font = new System.Drawing.Font("OCR A Extended", 11F);
            this.btnSiguiente.ForeColor = System.Drawing.Color.LimeGreen;
            this.btnSiguiente.Location = new System.Drawing.Point(526, 561);
            this.btnSiguiente.Name = "btnSiguiente";
            this.btnSiguiente.Size = new System.Drawing.Size(209, 38);
            this.btnSiguiente.TabIndex = 40;
            this.btnSiguiente.Text = "Añadir Producto";
            this.btnSiguiente.UseVisualStyleBackColor = false;
            // 
            // btnSiguiente2
            // 
            this.btnSiguiente2.BackColor = System.Drawing.Color.Black;
            this.btnSiguiente2.FlatStyle = System.Windows.Forms.FlatStyle.Flat;
            this.btnSiguiente2.Font = new System.Drawing.Font("OCR A Extended", 11F);
            this.btnSiguiente2.ForeColor = System.Drawing.Color.LimeGreen;
            this.btnSiguiente2.Location = new System.Drawing.Point(536, 561);
            this.btnSiguiente2.Name = "btnSiguiente2";
            this.btnSiguiente2.Size = new System.Drawing.Size(148, 38);
            this.btnSiguiente2.TabIndex = 39;
            this.btnSiguiente2.Text = "Siguiente";
            this.btnSiguiente2.UseVisualStyleBackColor = false;
            // 
            // btnAñadir2
            // 
            this.btnAñadir2.BackColor = System.Drawing.Color.Black;
            this.btnAñadir2.FlatStyle = System.Windows.Forms.FlatStyle.Flat;
            this.btnAñadir2.Font = new System.Drawing.Font("OCR A Extended", 11F);
            this.btnAñadir2.ForeColor = System.Drawing.Color.LimeGreen;
            this.btnAñadir2.Location = new System.Drawing.Point(278, 561);
            this.btnAñadir2.Name = "btnAñadir2";
            this.btnAñadir2.Size = new System.Drawing.Size(219, 38);
            this.btnAñadir2.TabIndex = 37;
            this.btnAñadir2.Text = "Abrir Laboratorio";
            this.btnAñadir2.UseVisualStyleBackColor = false;
            // 
            // panel1
            // 
            this.panel1.BackColor = System.Drawing.Color.Black;
            this.panel1.Controls.Add(this.label1);
            this.panel1.Controls.Add(this.ltbMateriasPrimas);
            this.panel1.Location = new System.Drawing.Point(417, 132);
            this.panel1.Name = "panel1";
            this.panel1.Size = new System.Drawing.Size(318, 354);
            this.panel1.TabIndex = 35;
            // 
            // label1
            // 
            this.label1.AutoSize = true;
            this.label1.BackColor = System.Drawing.Color.FromArgb(((int)(((byte)(67)))), ((int)(((byte)(67)))), ((int)(((byte)(67)))));
            this.label1.Font = new System.Drawing.Font("OCR A Extended", 18F, System.Drawing.FontStyle.Regular, System.Drawing.GraphicsUnit.Point, ((byte)(0)));
            this.label1.ForeColor = System.Drawing.Color.LimeGreen;
            this.label1.Location = new System.Drawing.Point(21, 38);
            this.label1.Name = "label1";
            this.label1.Size = new System.Drawing.Size(284, 32);
            this.label1.TabIndex = 32;
            this.label1.Text = "Materias Primas";
            this.label1.Click += new System.EventHandler(this.label1_Click);
            // 
            // button1
            // 
            this.button1.BackColor = System.Drawing.Color.Black;
            this.button1.FlatStyle = System.Windows.Forms.FlatStyle.Flat;
            this.button1.Font = new System.Drawing.Font("OCR A Extended", 11F);
            this.button1.ForeColor = System.Drawing.Color.LimeGreen;
            this.button1.Location = new System.Drawing.Point(26, 561);
            this.button1.Name = "button1";
            this.button1.Size = new System.Drawing.Size(219, 38);
            this.button1.TabIndex = 41;
            this.button1.Text = "Añadir Materia";
            this.button1.UseVisualStyleBackColor = false;
            // 
            // Inventario
            // 
            this.AutoScaleDimensions = new System.Drawing.SizeF(8F, 16F);
            this.AutoScaleMode = System.Windows.Forms.AutoScaleMode.Font;
            this.BackColor = System.Drawing.Color.FromArgb(((int)(((byte)(64)))), ((int)(((byte)(64)))), ((int)(((byte)(64)))));
            this.ClientSize = new System.Drawing.Size(782, 653);
            this.Controls.Add(this.button1);
            this.Controls.Add(this.panel1);
            this.Controls.Add(this.btnSiguiente);
            this.Controls.Add(this.btnSiguiente2);
            this.Controls.Add(this.pnProductos);
            this.Controls.Add(this.btnAñadir2);
            this.Controls.Add(this.lbtitulo);
            this.Name = "Inventario";
            this.Text = "Inventario";
            this.pnProductos.ResumeLayout(false);
            this.pnProductos.PerformLayout();
            this.panel1.ResumeLayout(false);
            this.panel1.PerformLayout();
            this.ResumeLayout(false);
            this.PerformLayout();

        }

        #endregion
        private System.Windows.Forms.ListBox ltbMateriasPrimas;
        private System.Windows.Forms.Label lbtitulo;
        private System.Windows.Forms.Panel pnProductos;
        private System.Windows.Forms.Label lblProductos;
        private System.Windows.Forms.ListBox lbProdcuctos;
        private System.Windows.Forms.Button btnSiguiente;
        private System.Windows.Forms.Button btnSiguiente2;
        private System.Windows.Forms.Button btnAñadir2;
        private System.Windows.Forms.Panel panel1;
        private System.Windows.Forms.Label label1;
        private System.Windows.Forms.Button button1;
    }
}