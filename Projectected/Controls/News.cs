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
    public partial class News : BaseForm
    {
        public new updates Update { get; set; }

        bool first = true;

        public News()
        {
            InitializeComponent();
            IsInfo = true;
        }

        private void News_Load(object sender, EventArgs e)
        {
            Text = Update.Title;
            label1.Text = Update.Title;
            label2.Text = Update.Division;
            pictureBox1.Image = Data.GetImage($@"탐색\{Update.No}.png");
            panel1.Scroll += scrollEvent;
            panel1.MouseWheel += wheelEvent;
        }

        private void wheelEvent(object sender, MouseEventArgs e)
        {
            isBottom();
        }

        private void isBottom()
        {
            if(!first) return;

            if (panel1.VerticalScroll.Value + panel1.ClientSize.Height >= panel1.VerticalScroll.Maximum)
            {
                first = false;

                if (Data.LoginedUser is null)
                {
                    Data.MsgErr("로그인을 하지 않아 적립금을 받을 수 없습니다.");
                    return;
                }
                Random r = new Random();
                new Coin() { Point = r.Next(10) + 1 }.ShowDialog();
            }
        }

        private void scrollEvent(object sender, ScrollEventArgs e)
        {
            isBottom();
        }
    }
}
