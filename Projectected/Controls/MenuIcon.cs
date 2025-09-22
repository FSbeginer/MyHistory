using Projectected.View;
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
    public partial class MenuIcon : UserControl
    {
        public string txt { get { return label1.Text; } set { label1.Text = value; } }
        public Image Image { get { return pictureBox1.Image; } set { pictureBox1.Image = value; } }

        public int idx { get; set; }

        public MenuIcon()
        {
            InitializeComponent();
        }

        private void pictureBox1_Click(object sender, EventArgs e)
        {
            (FindForm() as MainForm).ChagePage(idx);
        }
    }
}
