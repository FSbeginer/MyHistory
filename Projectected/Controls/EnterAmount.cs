using Projectected.View;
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
    public partial class EnterAmount : BaseForm
    {
        bool direct; 

        public EnterAmount(bool isDirect)
        {
            InitializeComponent();
            IsInfo = true;
            direct = isDirect;
        }

        private void button2_Click(object sender, EventArgs e)
        {
            this.Close();
        }

        private void EnterAmount_Load(object sender, EventArgs e)
        {
            pictureBox1.Image = Data.GetImage($@"logo\donate1.png");
            Text = direct ? "기부금" : "적립금";

        }

        private void button1_Click(object sender, EventArgs e)
        {
            var txt = textBox1.Text.Trim();
             int amount = txt==""? 0 : Int32.Parse(txt);
            if (direct)
            {
                if (amount > 1_000_000)
                {
                    Data.MsgErr("1,000,000(백만원)을 초과할 수 없습니다.");
                    textBox1.Text = "";
                    return;
                }
                Donation.Direct = amount;
            }
            else
            {
                if(amount > Data.LoginedUser.Point)
                {
                    Data.MsgErr("소유하고 계신 적립금보다 많습니다.");
                    textBox1.Text = "";
                    return;
                }
                Donation.Indirect = amount;
            }
            Close();
        }

        private void textBox1_KeyPress(object sender, KeyPressEventArgs e)
        {
            if (!Char.IsControl(e.KeyChar) && !char.IsDigit(e.KeyChar))
            {
                e.Handled = true;
            }
        }
    }
}
