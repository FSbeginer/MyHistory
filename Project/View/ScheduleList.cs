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
    public partial class ScheduleList : BF
    {
        public ScheduleList()
        {
            InitializeComponent();
        }

        public DateTime  selDate{ get; set; }
        List<schedule> schedules = new List<schedule>();
        private void ScheduleList_Load(object sender, EventArgs e)
        {
            setLogo(pictureBox1);
            dataGridView1.MultiSelect = false;
            using(var db = new DatarailEntities())
            {
                bool isToday = selDate.Date == DateTime.Now.Date;
                var list = db.schedule.AsEnumerable().Where(x => x.starting == ffReserVation.start.lno && x.destination == ffReserVation.end.lno && x.date == selDate.Date &&(!isToday || x.time >= DateTime.Now.TimeOfDay)).OrderByDescending(x=>x.time);
                foreach (var item in list)
                {
                    schedules.Add(item);
                    dataGridView1.Rows.Add(dataGridView1.RowCount+1, item.date.Value.ToShortDateString(), item.time, getArrived(item.time.Value, item.starting.Value, item.destination.Value));
                }
            }
            label1.Text = "출발지: " + ffReserVation.start.lname + "→ 도착지: " + ffReserVation.end.lname;
            label2.Text = "금액: " + getPrice(ffReserVation.start.lno, ffReserVation.end.lno).ToString("N0")+"원"; 
        }

        private void button1_Click(object sender, EventArgs e)
        {
            if(dataGridView1.SelectedRows.Count > 0) 
            {
                ffReserVation.sche = schedules[dataGridView1.CurrentRow.Index];
                ffReserVation.seat = null;
                ffReserVation.carno = null;

                Dispose();
            }
        }
    }
}
