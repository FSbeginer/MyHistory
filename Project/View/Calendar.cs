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
    public partial class Calendar : BF
    {
        public Calendar()
        {
            InitializeComponent();
        }

        private void Calendar_Load(object sender, EventArgs e)
        {

        }

        private void monthCalendar1_DateChanged(object sender, DateRangeEventArgs e)
        {

        }

        private void monthCalendar1_DateSelected(object sender, DateRangeEventArgs e)
        {
            var date = monthCalendar1.SelectionStart;
            if(date.Date < DateTime.Now.Date)
            {
                msgErr("이전 날짜는 선택할 수 없습니다.");
                return;
            }
            var t = new ScheduleList { selDate = date };
            t.FormClosed += ss;
            showPage(t, this);
        }

        private void ss(object sender, FormClosedEventArgs e)
        {
            if(ffReserVation.sche != null)
            {
                Dispose();
            }
        }
    }
}
