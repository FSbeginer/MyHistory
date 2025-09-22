using Projectected.Model;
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
    public partial class Payment : BaseForm
    {
        UserControl userControl;

        public Payment()
        {
            InitializeComponent();
            IsInfo = true;
        }

        private void Payment_Load(object sender, EventArgs e)
        {
            if(Data.LoginedUser.Card !=  null)
            {
                CardText card = new CardText() { Dock = DockStyle.Fill};
                userControl = card;
                panel1.Controls.Add(card);
            }
            else
            {
                PhoneText phone = new PhoneText() {  Dock = DockStyle.Fill };
                userControl = phone;
                panel1.Controls.Add(phone);
            }
        }

        private void panel1_Enter(object sender, EventArgs e)
        {
        }

        private void button1_Click(object sender, EventArgs e)
        {
            if (Data.LoginedUser.Card != null)
            {
                var card = userControl as CardText;
                if (Data.LoginedUser.Card != card.Card)
                {
                    Data.MsgErr("회원정보가 일치하지 않아 처음 화면으로 돌아갑니다.");
                    Data.GoMain();
                    return;
                }
                pay();
            }
            else
            {
                var phone = userControl as PhoneText;
                if (Data.LoginedUser.Telephone != phone.Phone)
                {
                    Data.MsgErr("회원정보가 일치하지 않아 처음 화면으로 돌아갑니다.");
                    Data.GoMain();
                    return;
                }
                pay();
            }
            Data.GoMain();
        }

        private void pay()
        {
            using(var db = new global_goalsEntities())
            {
                db.user.Attach(Data.LoginedUser);
                Data.LoginedUser.Point -= Donation.Indirect;

                donate done = new donate();
                done.User_no = Data.LoginedUser.No;
                done.Goal_no = Data.MyGoal.No;
                done.Totalamount = Donation.Direct + Donation.Indirect;
                done.Directamount = Donation.Direct;
                done.Indirectamount = Donation.Indirect;
                done.Date = DateTime.Now;
                done.Time = DateTime.Now.TimeOfDay;
                
                db.donate.Add(done);

                db.SaveChanges();
            }
            Data.MyGoal = null;
        }

        private void button2_Click(object sender, EventArgs e)
        {
            this.Close();
        }
    }
}
