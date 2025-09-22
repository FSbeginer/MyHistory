using Projectected.Controls;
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

namespace Projectected.View
{
    public partial class Donation : BaseForm
    {
        static public int Indirect { get; set; }
        static public int Direct { get; set; }

        public Donation() 
        {
            InitializeComponent();
            IsInfo = true;
        }

        private void Donation_Load(object sender, EventArgs e)
        {
            Indirect = 0;
            Direct = 0;
        }

        private void button3_Click(object sender, EventArgs e)
        {
            this.Close();
        }

        private void Donation_Activated(object sender, EventArgs e)
        {
            lblDirect.Text = Direct.ToString("C0");
            lblIndirect.Text = Indirect.ToString("C0");
            lblTotal.Text = (Direct + Indirect).ToString("C0");
            button4.Text = Data.MyGoal is null ? "목표 선택" : "기부하기";
        }

        private void button4_Click(object sender, EventArgs e)
        {
            if (Data.MyGoal == null)
            {
                var selectForm = new GoalSelect() { Location = new Point(this.Location.X + this.Width + 10, this.Location.Y), StartPosition = FormStartPosition.Manual};
                selectForm.ShowDialog();   
            }
            else
            {
                if (Direct == 0 && Indirect == 0)
                {
                    Data.MsgErr("기부할 금액을 입력해주세요.");
                    return;
                }
                new Payment().ShowDialog();
            }
        }

        private void btnIndirect_Click(object sender, EventArgs e)
        {
            new EnterAmount(false).ShowDialog();
        }

        private void btnDirect_Click(object sender, EventArgs e)
        {
            new EnterAmount(true).ShowDialog();
        }
    }
}
