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
    public partial class PhoneText : UserControl
    {
        public string Phone { get { return textBox1.Text + "-" + textBox3.Text + "-" + textBox4.Text; } }
        public PhoneText()
        {
            InitializeComponent();
        }

        private void textBox1_TextChanged(object sender, EventArgs e)
        {
            var tbox = (TextBox)sender;
            if(tbox == textBox1 && tbox.TextLength == 3) {
                SelectNextControl(tbox, true, true, true, false);
            }
            else if(tbox.TextLength > 3) 
            {
                SelectNextControl(tbox, true, true, true, false);
            }
        }

        private void PhoneText_Load(object sender, EventArgs e)
        {
            pictureBox1.Image = Data.GetImage($@"logo\telephone.png");
        }
    }
}
