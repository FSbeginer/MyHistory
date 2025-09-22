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
    public partial class Mypage : BF
    {
        public Mypage()
        {
            InitializeComponent();
        }

        DateTime date = DateTime.Now.Date;
        private void Mypage_Load(object sender, EventArgs e)
        {
            setLogo(pictureBox2);
            dataGridView1.RowTemplate.Height = 50;
            label2.Text = loginedUser.name + "  [" + uold + "]   ";
            load();
        }

        private void label3_Click(object sender, EventArgs e)
        {
            if (date.Month == 1) return;
            date = date.AddMonths(-1);
            load();
        }

        private void load()
        {
            Console.WriteLine(1);
            label5.Text = date.Month + "월";
            dataGridView1.Rows.Clear();
            using (var db = new DatarailEntities())
            {
                var list = db.reservation.Join(db.schedule, r=>r.sno, s => s.sno, (r, s) => new { r,s}).AsEnumerable().Where(x=>x.r.uno == loginedUser.uno && x.s.date.Value.Month==date.Month).OrderBy(x=>x.s.date).ThenBy(x=>x.s.time);
                int sum = 0;
                int i = 0;
                foreach (var item in list)
                {
                    int price = getPrice(item.s.starting.Value, item.s.destination.Value);
                    price -= getDiscount(price);
                    sum += price;
                    int sno = item.s.starting.Value;
                    int eno = item.s.destination.Value;
                    dataGridView1.Rows.Add(item.r.rno, item.s.date.Value.Day+"일", db.location.Find(sno).lname, db.location.Find(eno).lname, price.ToString("N0"),item.s.time.Value.ToString("hh\\:mm"), getArrived(item.s.time.Value, sno, eno).ToString("hh\\:mm"), item.r.carno, item.r.seat);
                    if(i%2!=0) dataGridView1.Rows[i].DefaultCellStyle.BackColor = Color.Silver;
                    i++;
                }
                lblcnt.Text = "총 예약 건수: " + dataGridView1.RowCount + "건";
                lblsum.Text = "총 합계: " + sum.ToString("N0");
            }
            dataGridView1.ClearSelection();
        }

        private void label4_Click(object sender, EventArgs e)
        {
            if (date.Month==12) return;
            date = date.AddMonths(1);
            load();
         }

        private void label1_Click(object sender, EventArgs e)
        {

        }
    }
}
