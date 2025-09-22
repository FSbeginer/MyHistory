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

namespace Projectected.Page
{
    public partial class UpdatePage : UserControl
    {
        bool isDragging = false;
        Point clickPoint;

        public UpdatePage()
        {
            InitializeComponent();
        }

        private void UpdatePage_Load(object sender, EventArgs e)
        {
            Random r = new Random();
            flowLayoutPanel1.MouseWheel += wheel;
            using (var db = new global_goalsEntities())
            {
                foreach (var update in db.updates.AsEnumerable().OrderBy(x=>r.Next()))
                {
                    UpdatePanel up = new UpdatePanel() { Update = update, Margin = new Padding(10) };
                    flowLayoutPanel1.Controls.Add(up);
                    addEvent((Control)up);
                    foreach (Control c in up.Controls)
                    {
                        addEvent(c);
                    }
                }
            }
            Data.SetButton(this.Controls);

        }

        private void addEvent(Control up)
        {
            up.MouseUp += flowLayoutPanel1_MouseUp;
            up.MouseMove += flowLayoutPanel1_MouseMove;
            up.MouseDown += flowLayoutPanel1_MouseDown;
            up.MouseWheel += wheel;
        }

        private void wheel(object sender, MouseEventArgs e)
        {
            if (isOK(e.Delta)) return;
            flowLayoutPanel1.Top += 20 * ((e.Delta>0)? 1 : -1);
        }

        private void flowLayoutPanel1_MouseDown(object sender, MouseEventArgs e)
        {
            if (e.Button == MouseButtons.Left)
            {
                isDragging = true;
                clickPoint = e.Location;
            }
        }

        private void flowLayoutPanel1_MouseMove(object sender, MouseEventArgs e)
        {
            if (isDragging)
            {
                int dy = e.Y - clickPoint.Y;
                if (isOK(dy)) return;
                 flowLayoutPanel1.Top += dy;
            }

        }

        private bool isOK(int dy)
        {
            return (flowLayoutPanel1.Top>=0&&dy>0)||(flowLayoutPanel1.Bottom<=Height&&dy<0);
        }

        private void flowLayoutPanel1_MouseUp(object sender, MouseEventArgs e)
        {
            isDragging = false;
        }

        private void button1_Click(object sender, EventArgs e)
        {
            Data.Show(new Quiz(), FindForm());
        }
    }
}
