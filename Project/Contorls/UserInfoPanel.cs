using Project.Model;
using Project.View;
using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Windows.Forms;

namespace Project.Contorls
{
    public partial class UserInfoPanel : UserControl
    {
        public user user { get; set; }
        public UserInfoPanel()
        {
            InitializeComponent();
        }

        string[] s ="dd,성인,청소년,어린이,유아".Split(',');
        Color[] c = { Color.Red, Color.Orange, Color.Red, Color.SteelBlue, Color.Yellow };
        private void UserInfoPanel_Load(object sender, EventArgs e)
        {
            int idx = BF.getIdx(BF.getAge(user.birth.Value));
            label1.Text = s[idx];
            label1.BackColor = c[idx];
            label2.Text = user.name;
            label3.Text = user.id;
            label4.Text = user.birth.Value.ToShortDateString()+"";
            label5.Text = user.phone;
            label6.Text = user.email;
        }

        private void label4_DoubleClick(object sender, EventArgs e)
        {
            if (MessageBox.Show("회원을 삭제하시겠습니까?", "경고", MessageBoxButtons.YesNo, MessageBoxIcon.Error) == DialogResult.Yes)
            {
                using(var db = new DatarailEntities())
                {
                    db.user.Attach(user);
                    db.reservation.RemoveRange(db.reservation.Where(x=>x.uno==user.uno));
                    db.user.Remove(user);
                    db.SaveChanges();
                    (FindForm() as UserInfo).loa();
                }
            }
        }

        private void label6_Click(object sender, EventArgs e)
        {

        }

        private void label1_Click(object sender, EventArgs e)
        {

        }

        private void label5_Click(object sender, EventArgs e)
        {

        }

        private void label3_Click(object sender, EventArgs e)
        {

        }

        private void label4_Click(object sender, EventArgs e)
        {

        }
    }
}
