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

namespace Project
{
    public partial class MainForm : BF
    {
        public MainForm()
        {
            InitializeComponent();
        }

        private void MainForm_Load(object sender, EventArgs e)
        {
            setLogo(pictureBox1);
            using (var db = new DatarailEntities())
            {
                var list = db.reservation.Join(db.schedule, r=>r.sno, s=>s.sno, (r, s) =>new {r,s }).Count();
                int i = 0;
                int max = list;
                var list2 = db.reservation.Join(db.schedule, r => r.sno, s => s.sno, (r, s) => new { r, s }).GroupBy(x => x.s.destination).OrderByDescending(x => x.Count()).ThenBy(x => x.Key).Take(5).ToList();
                foreach (var item in list2)
                {
                    lbl[i] = new Label { Text = ""+(i+1), TextAlign = ContentAlignment.MiddleCenter, BorderStyle = BorderStyle.FixedSingle, Dock = DockStyle.Fill  };
                    lbl[i].Tag = db.location.Find(item.Key).lname + "\n" + item.Count() + "건/총" + max + "건";
                    pics[i] = new PictureBox { SizeMode = PictureBoxSizeMode.StretchImage, Size = panel1.Size, Location = new Point(-panel1.Width * i, 0) };
                    pics[i].Image = GetImage("지역/" + item.Key + ".jpg");
                    tableLayoutPanel1.Controls.Add(lbl[i]);
                    panel1.Controls.Add(pics[i]);
                    i++;
                }

                settext();
                threading();
            }
        }

        private async void threading()
        {
            while (true)
            {
                await Task.Delay(3000);
                int i = panel1.Width;
                while (i-- > 0)
                {
                    foreach (var item in pics)
                    {
                        item.Left += 1;
                    }
                    if (i % 3 == 0) await Task.Delay(1);
                }
                foreach (var item in pics)
                {
                    if (item.Left == panel1.Width) item.Left = -panel1.Width *4;

                }
                idx = (idx + 1) % 5;
                settext();
            }
            
        }

        private void settext()
        {
            foreach (var item in lbl)
            {
                item.ForeColor = Color.Black;
            }
            lbl[idx].ForeColor = Color.Red;
            label1.Text = lbl[idx].Tag.ToString();
        }

        int idx = 0;
        PictureBox[] pics = new PictureBox[5];
        Label[] lbl = new Label[5];
        private void button3_Click(object sender, EventArgs e)
        {
            Dispose();
        }

        private void button1_Click(object sender, EventArgs e)
        {
            if(loginedUser is null)
            {
                showPage(new LoginForm(),this);
            }
            else
            {
                showPage(new UserMian(), this);
            }
        }

        private void button2_Click(object sender, EventArgs e)
        {
            if(loginedUser is null)
            {
                showPage(new AdminLogin(), this);
            }
            else
            {
                loginedUser = null;
                Hide();
                Show();
            }
        }

        private void MainForm_Activated(object sender, EventArgs e)
        {
            button1.Text = loginedUser is null ? "로그인" : "회원 메뉴";
            button2.Text = loginedUser is null ? "관리자" : "로그아웃";
            using (var db = new DatarailEntities())
            {
                var list = db.reservation.Join(db.schedule, r => r.sno, s => s.sno, (r, s) => new { r, s }).Count();
                int i = 0;
                int max = list;
                var list2 = db.reservation.Join(db.schedule, r => r.sno, s => s.sno, (r, s) => new { r, s }).GroupBy(x => x.s.destination).OrderByDescending(x => x.Count()).ThenBy(x => x.Key).Take(5).ToList();
                foreach (var item in list2)
                {
                    lbl[i].Tag = db.location.Find(item.Key).lname + "\n" + item.Count() + "건/총" + max + "건";
                    pics[i].Image = GetImage("지역/" + item.Key + ".jpg");
                    i++;
                }

                settext();
            }
        }
    }
}
