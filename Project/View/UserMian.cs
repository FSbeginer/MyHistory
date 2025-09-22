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
    public partial class UserMian : BF
    {
        public UserMian()
        {
            InitializeComponent();
        }
        string[] lst  = "dd,성인,청소년,어린이,유아".Split(',');
        private void UserMian_Load(object sender, EventArgs e)
        {
            setLogo(pictureBox1);
            uage = getAge(loginedUser.birth.Value);
            uold = lst[getIdx(uage)];
            label1.Text = loginedUser.name + "  [" + uold + "]";

        }

        private void button3_Click(object sender, EventArgs e)
        {
            Dispose();
        }

        private void button1_Click(object sender, EventArgs e)
        {
            showPage(new ffReserVation(),this);
        }

        private void button2_Click(object sender, EventArgs e)
        {
            showPage(new Mypage(), this);
        }
    }
}
