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
    public partial class AdminLogin : BF
    { 
        public AdminLogin()
        {
            InitializeComponent();
        }

        private void AdminLogin_Load(object sender, EventArgs e)
        {
            setLogo(pictureBox1);
        }

        private void button1_Click(object sender, EventArgs e)
        {
            var id = textBox1.Text;
            var pw = textBox2.Text;
            if (id == "" || pw == "")
            {
                msgErr("빈칸이 있습니다.");
                return;
            }
            if (id == "admin" && pw == "1234")
            {
                msgInfo("관리자님 환영합니다.");
                Dispose();
                showPage(new AdminMian(), this);
            }
            else
            {
                msgErr("올바른 관리자 정보가 아닙니다.");   
            }
        }
    }
}
