using Projectected.Model;
using System;
using System.Collections.Generic;
using System.Collections.ObjectModel;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Windows.Forms;

namespace Projectected.View
{
    public partial class Login : BaseForm
    {
        public Login()
        {
            InitializeComponent();
        }

        private void Login_Load(object sender, EventArgs e)
        {
            Icon = Data.GetIcon("logo/logo.png");
            Data.SetButton(this.Controls);
        }

        private void Reset()
        {
            label2.ForeColor = Color.Gray;
            label3.ForeColor = Color.Gray;
            panel1.BackColor = Color.Gray;
            panel2.BackColor = Color.Gray;
        }

        private void textBox1_Enter(object sender, EventArgs e)
        {
            Reset();
            label2.ForeColor= Color.DodgerBlue;
            panel1.BackColor= Color.DodgerBlue;
        }

        private void textBox2_Enter(object sender, EventArgs e)
        {
            Reset();
            label3.ForeColor= Color.DodgerBlue;
            panel2.BackColor= Color.DodgerBlue;
        }

        private void button1_Click(object sender, EventArgs e)
        {
            using (var db = new global_goalsEntities())
            {
                var id = textBox1.Text;
                var pw = textBox2.Text;
                
                try
                {
                    user u = db.user.Single(x => x.Id == id);
                    if(u.Id != id)
                    {
                        Data.MsgErr("존재하지 않는 회원입니다.");
                        return;
                    }
                    if (u.Pw != pw)
                    {
                        Data.MsgErr("비밀번호가 일치하지 않습니다.");
                        return;
                    }
                    Data.LoginedUser = u;
                    Data.MsgInfo($@"{u.Id}님 환영합니다.");
                    this.Dispose();
                }
                catch (Exception)
                {
                    Data.MsgErr("존재하지 않는 회원입니다.");
                }
            }
        }

        private void Login_FormClosed(object sender, FormClosedEventArgs e)
        {
            Data.GoMain();
        }
    }
}
