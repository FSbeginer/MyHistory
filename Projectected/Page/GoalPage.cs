using Projectected.Controls;
using Projectected.Model;
using Projectected.View;
using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Windows.Forms;

namespace Projectected.Page
{
    public partial class GoalPage : UserControl
    {
        private Timer time;
        int i = 1;

        public GoalPage()
        {
            InitializeComponent();
        }

        private void GoalPage_Load(object sender, EventArgs e)
        {
            using (var db = new global_goalsEntities())
            {
                foreach (var goal in db.goals)
                {
                    PictureBox pic = new PictureBox()
                    {
                        Image = Data.GetImage($@"목표\{goal.No}.png"),
                        SizeMode = PictureBoxSizeMode.StretchImage,
                        Size = new Size(130, 130),
                        Margin = new Padding(10),
                        Tag = goal
                    };
                    pic.Click += GoalInfo;
                    tableLayoutPanel1.Controls.Add(pic);
                }
            }

            pictureBox1.Image = Data.GetImage($@"메인.png");
            pictureBox1.BackgroundImage = Data.GetImage($@"메인{i}.png");

            time = new Timer();
            time.Tick += (s, e2) =>
            {
                i = i % 3 + 1;
                pictureBox1.BackgroundImage = Data.GetImage($@"메인{i}.png");

            };

            time.Interval = 1000;
            time.Start();
        }

        private void GoalInfo(object sender, EventArgs e)
        {
            var pic = sender as PictureBox;
            Data.Show(new GoalInfo() { goal = pic.Tag as goals }, FindForm());
        }
    }
}
