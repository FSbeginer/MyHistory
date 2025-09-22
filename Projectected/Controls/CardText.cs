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
    public partial class CardText : UserControl
    {
        public string Card { get { return textBox1.Text + "-" + textBox2.Text + "-" + textBox3.Text + "-" + textBox4.Text; } }

        public CardText()
        {
            InitializeComponent();
        }

        private void textBox1_TextChanged(object sender, EventArgs e)
        {
            var tbox = (sender as TextBox);
            var txt = tbox.Text;
            if(txt.Length == 4)
                SelectNextControl(tbox, true, true, true, false);     
        }

        private void CardText_Load(object sender, EventArgs e)
        {
            pictureBox1.Image = Data.GetImage($@"logo\card.png");
        }
    }
}
