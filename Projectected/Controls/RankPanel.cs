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
    public partial class RankPanel : UserControl
    {
        public Image Img { get => pictureBox1.Image; set  { if (value != null) pictureBox1.Image = value; else return; } }
        public new string Name { get=> lblName.Text; set => lblName.Text = value; }
        public string Amount { get=> lblAmount.Text; set => lblAmount.Text = value; }

        public RankPanel()
        {
            InitializeComponent();
        }
    }
}
