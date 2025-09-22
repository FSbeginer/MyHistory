using Projectected.Model;
using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Windows.Forms;

namespace Projectected.Controls
{
    public partial class UpdatePanel : UserControl
    {
        public new updates Update { get; set; }

        public UpdatePanel()
        {
            InitializeComponent();
        }

        private void UpdatePanel_Load(object sender, EventArgs e)
        {
            label1.Text = Update.Title;
            label2.Text = Update.Division;
            string path = Update.No <= 10 ? Update.No + ".png" : Update.No + "(타이틀).jpg";
            pictureBox1.Image = Data.GetImage($@"탐색\{path}");
        }

        private void button1_Click(object sender, EventArgs e)
        {
            if (Update.No <= 10)
            {
                new News() { Update = this.Update }.ShowDialog();
            }
            else
            {
                new Advertisement() { Update = this.Update }.ShowDialog();
            }
        }
    }
}
