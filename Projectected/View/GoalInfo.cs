using Projectected.Model;
using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Drawing.Drawing2D;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Windows.Forms;

namespace Projectected.View
{
    public partial class GoalInfo : BaseForm
    {
        public goals goal { get; set; }

        public GoalInfo()
        {
            InitializeComponent();
        }

        private void panel1_Paint(object sender, PaintEventArgs e)
        {
            using (var brush = new LinearGradientBrush(panel1.ClientRectangle, Color.Transparent, Color.Black, LinearGradientMode.ForwardDiagonal))
            {
                e.Graphics.FillRectangle(brush, panel1.ClientRectangle);
            }
        }

        private void GoalInfo_Load(object sender, EventArgs e)
        {
            no.Text = goal.No+"";
            KOR.Text = goal.Kor;
            ENG.Text = goal.Eng;
            label1.Text = goal.Keycontent;
            label2.Text = goal.Content;
            pictureBox1.Image = Data.GetImage($@"목표\{goal.No}.png");
            Icon = Data.GetIcon($@"목표\{goal.No}.png");
            panel1.BackgroundImage = Data.GetImage($@"목표\{goal.No}.jpg");
            Text = goal.Kor;
        }

        private void button1_Click(object sender, EventArgs e)
        {
            if(Data.LoginedUser is null)
            {
                Data.MsgErr("로그인을 하지 않았습니다.");
                Data.Show(new Login(), this);
            }
            else
            {
                Data.MyGoal = goal;
                Data.Show(new Donation(), this);
            }
        }
    }
}
