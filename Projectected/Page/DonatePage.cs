using Projectected.Controls;
using Projectected.Model;
using Projectected.View;
using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.IO;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Windows.Forms;

namespace Projectected.Page
{
    public partial class DonatePage : UserControl
    {
        public DonatePage()
        {
            InitializeComponent();
        }

        private void DonatePage_Load(object sender, EventArgs e)
        {
            using(var db = new global_goalsEntities())
            {
                var everyRank = db.donate.GroupBy(x => x.goals).Select(g => new { amount = g.Sum(x=>x.Totalamount), goal = g.Key }).OrderByDescending(g=>g.amount).Take(3).ToList();
                int no = 1;
                foreach (var g in everyRank)
                {
                    Label lbl = new Label() { Text = $"{no++}. {g.goal.Kor}", AutoSize = true};
                    tableLayoutPanel1.Controls.Add(lbl);
                }

                var monthRank = db.donate.Where(x => x.Date.Month == DateTime.Now.Month && x.Date.Year == DateTime.Now.Year).GroupBy(x => x.User_no).Select(g => new { amount = g.Sum(x => x.Totalamount), user = g.Select(x => x.user).FirstOrDefault() }).OrderByDescending(g => g.amount).Take(4).ToList();
                foreach (var rankUser in monthRank)
                {
                    user u = rankUser.user;
                    Image image = new[] { "png", "jpg" }.Select(ext => $@".\datafiles\프로필\{u.No}.{ext}").FirstOrDefault(File.Exists) is string path ? Data.GetImage($@"프로필\{Path.GetFileName(path)}") : null;
                    RankPanel rp = new RankPanel() { Img = image, Name = u.Name, Amount = rankUser.amount.ToString("C0")};
                    if(Data.LoginedUser != null && Data.LoginedUser.No == u.No)
                        rp.BackColor = Color.LightBlue;
                    tableLayoutPanel3.Controls.Add(rp);
                }
                lblMonth.Text = DateTime.Now.Month + "월의 기부 순위";
                if(Data.LoginedUser != null)
                {
                    var cnt = db.donate.Where(x => x.User_no == Data.LoginedUser.No).GroupBy(x => x.goals).Count();
                    var tot = db.donate.Where(x => x.User_no == Data.LoginedUser.No).Sum(x => x.Totalamount).ToString("C0");

                    lblPoint.Text = Data.LoginedUser.Point.ToString("C0");
                    lblCnt.Text = cnt.ToString();
                    lblTotal.Text = tot;

                    var myRank = db.donate.Where(x => x.User_no == Data.LoginedUser.No).GroupBy(x => x.goals).Select(g => new { amount = g.Sum(x => x.Totalamount), goal = g.Key }).OrderByDescending(g => g.amount).Take(3).ToList();
                    no = 1;
                    foreach(var item in myRank)
                    {
                        Label lbl = new Label() { Text = $@"{no++}. {item.goal.Kor}", AutoSize = true};
                        tableLayoutPanel2.Controls.Add(lbl);
                    }
                }
                else
                {
                    tableLayoutPanel2.Controls.Add(new Label());
                    Label lbl = new Label() { Text = "로그인 후 확인 가능합니다.", AutoSize = false, Width = 300, TextAlign = ContentAlignment.MiddleCenter };
                    tableLayoutPanel2.Controls.Add(lbl);
                }
            }

            pictureBox1.Image = Data.GetImage($@"설정.png");
            pictureBox1.BackgroundImage = Data.GetImage($@"설정1.png");
        }

        private void button1_Click(object sender, EventArgs e)
        {
            if(Data.LoginedUser != null)
            {
                Data.MyGoal = null;
                Data.Show(new Donation(), FindForm());
            }
            else
            {
                Data.MsgErr("기부는 로그인 후에 가능합니다.");
                Data.Show(new Login(), FindForm());
            }
        }

        private void button2_Click(object sender, EventArgs e)
        {
            Data.Show(new Chart(), FindForm());
        }
    }
}
