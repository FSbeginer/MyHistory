using Project.Contorls;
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
    public partial class SeatList : BF
    {
        public SeatList()
        {
            InitializeComponent();
        }

        PanelSeatList[] pp = new PanelSeatList[5];
        private void SeatList_Load(object sender, EventArgs e)
        {
            setLogo(pictureBox1);
            for (int i = 0; i < 5; i++)
            {
                pp[i] = new PanelSeatList {carno = i+1};
                pp[i].Location = new Point(panel2.Width * i,0);
                panel2.Controls.Add(pp[i]);
            }
            pp[0].left = false;
            pp[4].right = false;
        }
        int idx = 1, dir = 0;
        private void label2_Click(object sender, EventArgs e)
        {
            dir = 1;
            threading();
        }

        private void label3_Click(object sender, EventArgs e)
        {
            dir = -1;
            threading();
        }

        bool run = false;
        private async void threading()
        {
            if (run) return;

            run = true;

            int i = panel2.Width;
            while (i-- > 0)
            {
                foreach (var item in pp)
                {
                    item.Left += dir;
                }
                if (i % 3 == 0) await Task.Delay(1);
            }

            idx -= dir;
            label1.Text = idx + "호차";
            label2.Text = (idx - 1) + "";
            label3.Text = (idx + 1) + "";
            label2.Visible = idx != 1;
            label3.Visible = idx != 5;
            run = false;
        }
    }
}
