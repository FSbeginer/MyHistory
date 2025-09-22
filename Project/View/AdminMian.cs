using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Windows.Forms;

namespace Project.View
{
    public partial class AdminMian : BF
    {
        public AdminMian()
        {
            InitializeComponent();
        }

        private void AdminMian_Load(object sender, EventArgs e)
        {
            setLogo(pictureBox1);
        }

        private void pictureBox4_Click(object sender, EventArgs e)
        {
            Dispose();
        }

        private void pictureBox2_Click(object sender, EventArgs e)
        {
            showPage(new UserInfo(), this);
        }

        private void pictureBox3_Click(object sender, EventArgs e)
        {
            showPage(new ChartForm(), this);
        }
    }
}
