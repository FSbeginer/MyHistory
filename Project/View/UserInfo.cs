using Project.Contorls;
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
    public partial class UserInfo : BF
    {
        public UserInfo()
        {
            InitializeComponent();
        }

        private void UserInfo_Load(object sender, EventArgs e)
        {
            comboBox1.SelectedIndex = 0;
        }

        private void comboBox1_SelectedIndexChanged(object sender, EventArgs e)
        {
            loa();
        }

        List<(int,int)> list=  new List<(int, int)>() {(0,9999999), (19, 9999999) , (13, 19), (5, 13), (0, 5) };
        public void loa()
        {
            flowLayoutPanel1.Controls.Clear();
            using(var db = new DatarailEntities())
            {
                (int min, int max) = list[comboBox1.SelectedIndex];
                foreach (var item in db.user.AsEnumerable().Where(x=>getAge(x.birth.Value)>=min && getAge(x.birth.Value)<max))
                {
                    UserInfoPanel pp = new UserInfoPanel { user = item};
                    flowLayoutPanel1.Controls.Add(pp);
                }
            }
        }
    }
}
