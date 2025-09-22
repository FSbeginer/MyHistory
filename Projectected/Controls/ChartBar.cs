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
    public partial class ChartBar : UserControl
    {
        public goals Goal { get; set; }

        public bool Personal { get; set; }

        public ChartBar()
        {
            InitializeComponent();
        }

        private void ChartBar_Load(object sender, EventArgs e)
        {
            Image img = Data.GetImage($@"목표\{Goal.No}.png");
            pictureBox1.Image = img;
            using (var bi = new Bitmap(img))
            {
                lblBar.BackColor = bi.GetPixel(0, 0);
            }
            using (var db = new global_goalsEntities())
            {

                if (Personal)
                {
                    var max = (int)db.donate.Where(x => x.User_no == Data.LoginedUser.No).GroupBy(x => x.goals).Select(g => new { amount = g.Select(x => x.Totalamount).Sum() }).Max(x=>x.amount);
                    var its = db.donate.Where(x => x.Goal_no == Goal.No && x.User_no == Data.LoginedUser.No).Sum(x => (int?)x.Totalamount) ?? 0;
                    lblBar.Width = (its * lblBar.MaximumSize.Width) / max;
                }
                else
                {
                    var max = (int)db.donate.GroupBy(x => x.goals).Select(g => new { amount = g.Select(x => x.Totalamount).Sum() }).Max(x=>x.amount);
                    var its = db.donate.Where(x => x.Goal_no == Goal.No).Sum(x => (int?)x.Totalamount) ?? 0;
                    lblBar.Width = (its * lblBar.MaximumSize.Width) / max;
                }
            }
        }
    }
}
