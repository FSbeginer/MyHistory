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
    public partial class SelectLocation : BF
    {
        public SelectLocation()
        {
            InitializeComponent();
        }
        public bool isStart { get; set; }
        private void SelectLocation_Load(object sender, EventArgs e)
        {
            Text = isStart ? "출발지 선택" : "도착지 선택";
            Color c = isStart ? Color.Blue : Color.Red;
            using(var db = new DatarailEntities())
            {
                foreach (var item in db.location)
                {
                    Label lbl = new Label { AutoSize = true, ForeColor = Color.White, BackColor = c, Location = new Point(item.lx.Value, item.ly.Value) ,Text= item.lname};
                    panel1.Controls.Add(lbl);
                    lbl.Tag = item;
                    lbl.Click += eee;
                }
            }
        }

        private void eee(object sender, EventArgs e)
        {
            Label lbl = (Label)sender;
            location l = lbl.Tag as location;
            if(isStart)
            {
                ffReserVation.start = l;
                ffReserVation.end = null;
                ffReserVation.carno = null;
                ffReserVation.sche = null;
                ffReserVation.seat = null;
            }
            else
            {
                if(ffReserVation.start.lno == l.lno)
                {
                    msgErr("도착지는 출발지와 같은 지역을 선택할 수 없습니다.");
                    return;
                }
                ffReserVation.end = l;
                ffReserVation.carno = null;
                ffReserVation.sche = null;
                ffReserVation.seat = null;
            }
            Dispose();
        }
    }
}
