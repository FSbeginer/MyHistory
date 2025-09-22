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
    public partial class PanelSeatList : UserControl
    {
        public bool left { set=>label1.Visible = value; }
        public bool right { set=>label2.Visible = value; }
        public PanelSeatList()
        {
            InitializeComponent();
        }

        public int carno { get; set; }
        private void PanelSeatList_Load(object sender, EventArgs e)
        {
            for (int i = 0; i < 50; i++)
            {
                int row = i /10, col = i %10;
                string seat = (char)('A' + row) + $"{col+1:D2}";
                Label lbl = new Label { Text = seat, TextAlign = ContentAlignment.MiddleCenter, BackColor = Color.White, BorderStyle = BorderStyle.FixedSingle, Dock =DockStyle.Fill, Margin = new Padding(2,3,2,3)};
                lbl.Click += ec;
                if (row > 2)
                    row++;
                using(var db = new DatarailEntities())
                {
                    var flag = db.reservation.Any(x=>x.sno == ffReserVation.sche.sno && x.carno == carno && x.seat == seat);
                    if (flag)
                    {
                        lbl.BackColor = Color.Gray;
                    }
                }
                tableLayoutPanel1.Controls.Add(lbl, col, row);
            }
        }

        private void ec(object sender, EventArgs e)
        {
            Label lbl = (Label)sender;
            if (lbl.BackColor == Color.Gray) return;
            ffReserVation.seat = lbl.Text;
            ffReserVation.carno = carno;
            FindForm().Dispose();
        }
    }
}
