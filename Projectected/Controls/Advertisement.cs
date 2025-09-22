using Projectected.Model;
using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Windows.Forms;

namespace Projectected.Controls
{
    public partial class Advertisement : BaseForm
    {
        public new updates Update { get; set; }

        public Advertisement()
        {
            InitializeComponent();
            IsInfo = true;
        }

        int sec = 5;
        private Timer timer;

        private void Advertisement_Load(object sender, EventArgs e)
        {
            pictureBox1.Image = Data.GetImage($@"탐색\{Update.No}(로고).png");
            pictureBox2.Image = Data.GetImage($@"탐색\{Update.No}(이미지).gif");
            label1.Text = Update.Title;
            label2.Text = Update.Division;
            label3.Text = sec + "";

            timer = new Timer();
            timer.Tick += (s, e2) =>
            {
                sec--;
                label3.Text = sec + "";
                if(sec == 0)
                {
                    timer.Stop();
                    Random r = new Random();
                    if (Data.LoginedUser is null)
                    {
                        Data.MsgErr("로그인을 하지 않아 적립금을 받을 수 없습니다.");
                        Dispose();
                        return;
                    }
                    new Coin() { Point = r.Next(1, 20) }.ShowDialog();
                    Dispose();
                }
            };
            timer.Interval = 1000;
            timer.Start();
        }

        private void Advertisement_FormClosed(object sender, FormClosedEventArgs e)
        {
            if (timer.Enabled) timer.Stop();
        }
    }
}
