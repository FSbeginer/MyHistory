using Projectected.Model;
using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Data.Entity;
using System.Drawing;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Windows.Forms;

namespace Projectected.Controls
{
    public partial class SelectBar : UserControl
    {
        goals goal;

        public SelectBar(goals goal)
        {
            InitializeComponent();
            this.goal = goal;
        }

        private void SelectBar_Load(object sender, EventArgs e)
        {
            pictureBox1.SizeMode = PictureBoxSizeMode.StretchImage;
            pictureBox1.Image = Data.GetImage($@"목표\{goal.No}.png");
            using (var bi = new Bitmap(pictureBox1.Image))
            {
                Color c = bi.GetPixel(0, 0);
                pictureBox1.BackColor = c;
                button1.BackColor = c;
                button2.BackColor = c;
            }
            button1.Text = goal.Kor;
            int maxWidth = button1.MaximumSize.Width;
            using (var db = new global_goalsEntities())
            {
                int best = (int) db.donate.Where(x => x.User_no == Data.LoginedUser.No).GroupBy(x => x.Goal_no).Select(g => g.Select(x=> x.Totalamount).Sum()).OrderByDescending(x=>x).FirstOrDefault();
                int tinyRiot = db.donate.Where(x => x.Goal_no == goal.No && x.User_no == Data.LoginedUser.No).Sum(x => (int?)x.Totalamount) ?? 0;
                int value = best / maxWidth;
                button1.Width = tinyRiot / value;
            }
        }

        private void button1_Click(object sender, EventArgs e)
        {
            button1.FlatAppearance.BorderSize = 5;
        }

        private void button1_Leave(object sender, EventArgs e)
        {
            button1.FlatAppearance.BorderSize = 0;
        }

        private void button2_Click(object sender, EventArgs e)
        {
            Data.MyGoal = goal;
            FindForm().Close();
        }
    }
}
