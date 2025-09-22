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

namespace Projectected.Controls
{
    public partial class Coin : BaseForm
    {
        public int Point { get; set; }

        public Coin()
        {
            InitializeComponent();
        }

        private void button1_Click(object sender, EventArgs e)
        {
            this.Dispose();
        }

        private void Coin_Load(object sender, EventArgs e)
        {
            this.pictureBox1.Image = Data.GetImage($@"Coin.gif");
            using (var db = new global_goalsEntities())
            {
                db.user.Attach(Data.LoginedUser);
                Data.LoginedUser.Point += Point;
                db.SaveChanges();

                label1.Text = $"{Point}원이\n적립됩니다.";
            }
        }
    }
}
