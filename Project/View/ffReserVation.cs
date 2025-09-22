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
    public partial class ffReserVation : BF
    {
        public ffReserVation()
        {
            InitializeComponent();
        }
        public static location start, end;
        public static int? carno;
        public static string seat;
        public static schedule sche;

        private void ffReserVation_Load(object sender, EventArgs e)
        {
            setLogo(pictureBox1);
            start = null;
            end = null;
            carno = null;
            seat = null;
            sche = null;
        }

        private void label7_Click(object sender, EventArgs e)
        {

        }

        private void ffReserVation_Activated(object sender, EventArgs e)
        {
            lblStart.Text = start?.lname ?? "출발지 선택>";
            lblEnd.Text = end?.lname ?? "도착지 선택>";
            textBox1.Text = sche?.date.Value.ToShortDateString() ?? "";
            textBox2.Text = sche?.time + "" ?? "";
            textBox3.Text = sche is null ? "" : getArrived(sche.time.Value, sche.starting.Value, sche.destination.Value)+"";
            if(seat is null)
            {
                textBox4.Clear();
                textBox5.Clear();
                textBox6.Clear();
                textBox7.Clear();
            }
            else
            {
                int price = getPrice(start.lno, end.lno);
                int dis = -getDiscount(price);
                textBox4.Text = carno + "";
                textBox5.Text = seat;
                textBox6.Text = dis+ "";
                textBox7.Text = (price+dis) + "";
            }
            
        }

        private void pictureBox2_Click(object sender, EventArgs e)
        {
            if(end is null)
            {
                msgErr("먼저 출발지와 도착지를 모두 선택해주세요.");
                return;
            }
            showPage(new Calendar(), this);
        }

        private void lblStart_Click(object sender, EventArgs e)
        {
            showPage(new SelectLocation { isStart = true}, this);
        }

        private void pictureBox3_Click(object sender, EventArgs e)
        {
            if (end is null)
            {
                msgErr("먼저 출발지와 도착지를 모두 선택해주세요.");
                return;
            }
            if(sche is null)
            {
                msgErr("먼저 운행스케줄을 조회해주세요.");
                return;
            }
            showPage(new SeatList(), this);
        }

        private void button1_Click(object sender, EventArgs e)
        {
            if(seat is null)
            {
                msgErr("선택하지 않은 항목이 있습니다.");
                return;
            }
            using(var db = new DatarailEntities())
            {
                reservation r = new reservation();
                r.uno = loginedUser.uno;
                r.sno = sche.sno;
                r.carno = carno;
                r.seat = seat;  
                db.reservation.Add(r);
                db.SaveChanges();
                msgInfo("예매가 완료되었습니다.");
                Dispose();
            }
        }

        private void lblEnd_Click(object sender, EventArgs e)
        {
            if(start is null)
            {
                msgErr("먼저 출발지를 선택해주세요.");
                return;
            }
            showPage(new SelectLocation { isStart = false}, this);
        }
    }
}
