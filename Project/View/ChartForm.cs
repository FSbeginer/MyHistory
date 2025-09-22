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
    public partial class ChartForm : BF
    {
        public ChartForm()
        {
            InitializeComponent();
        }
        Size ori;
        private void ChartForm_Load(object sender, EventArgs e)
        {
            ori = Size;
            comboBox1.SelectedIndex = 0;
            setpie();
        }

        private void setpie()
        {
            using (var db =new DatarailEntities())
            {
                int[] cnt = { 0, 0, 0, 0, 0 };
                foreach (var item in db.reservation.Join(db.schedule, r=>r.sno, s=>s.sno, (r,s) => new { r,s}))
                {
                    cnt[getIdx(getAge(db.user.Find(item.r.uno).birth.Value))]++;
                }
                foreach (var item in cnt)
                {
                    chart2.Series[0].Points.AddY(item);
                }
            }
        }

        private void comboBox1_SelectedIndexChanged(object sender, EventArgs e)
        {
            if(comboBox1.SelectedIndex == 0) { Size = ori; }
            else
            {
                Size = new Size(ori.Width, ori.Height/2);
            }

            foreach (var item in chart1.Series)
            {
                item.IsVisibleInLegend = false;
                item.Points.Clear();
            }
            using (var db = new DatarailEntities())
            {
                foreach (var item in db.location)
                {
                    int[] cnt = { 0, 0, 0, 0, 0 };
                    var list = db.reservation.Join(db.schedule, r => r.sno, s => s.sno, (r, s) => new { r, s }).Where(x => x.s.destination == item.lno);
                    cnt[0] = list.Count();
                    foreach (var item1 in list)
                    {
                        cnt[getIdx(getAge(db.user.Find(item1.r.uno).birth.Value))]++;
                    }
                    if(comboBox1.SelectedIndex == 0)
                    {
                        for (global::System.Int32 i = 0; i < 5; i++)
                        {
                            chart1.Series[i].Points.AddXY(item.lname, cnt[i]);
                            chart1.Series[i].IsVisibleInLegend = true;
                        }
                    }
                    else
                    {
                        int i = comboBox1.SelectedIndex;
                        chart1.Series[i].Points.AddXY(item.lname, cnt[i]);
                        chart1.Series[i].IsVisibleInLegend = true;
                    }
                }
            }
        }
    }
}
