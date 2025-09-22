using Project.Model;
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
    public partial class LoginForm : BF
    {
        public LoginForm()
        {
            InitializeComponent();
        }

        private void LoginForm_Load(object sender, EventArgs e)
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

            using(var db = new DatarailEntities())
            {
                try
                {
                    user u = db.user.FirstOrDefault(x => x.pw == pw);
                    if (u == null || u.pw != pw) { throw new Exception(); }
                    if(radioButton1.Checked && u.id != id) throw new Exception();
                    if (radioButton2.Checked && u.email != id) throw new Exception();
                    if(radioButton3.Checked && u.phone!= id)throw new Exception();
                    loginedUser = u;
                    msgInfo(u.name+"회원님 환영합니다.");
                    Dispose();
                    showPage(new UserMian(), this);
                }
                catch (Exception)
                {
                    msgErr("일치하는 회원 정보가 없습니다.");
                }
            }
        }

        private void radioButton1_CheckedChanged(object sender, EventArgs e)
        {
            label1.Text = "ID";
        }

        private void radioButton2_CheckedChanged(object sender, EventArgs e)
        {
            label1.Text = "Email";
        }

        private void radioButton3_CheckedChanged(object sender, EventArgs e)
        {
            label1.Text = "휴대폰";
        }
    }
}
