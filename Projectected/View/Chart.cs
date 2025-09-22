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
    public partial class Chart : BaseForm
    {
        public Chart()
        {
            InitializeComponent();
        }

        private void Chart_Load(object sender, EventArgs e)
        {
            Icon = Data.GetIcon("logo/logo.png");
            button1_Click(button1, e);
        }

        private void addEvery()
        {
            removeItems();
            using (var db = new global_goalsEntities())
            {
                foreach (goals g in db.goals)
                {
                    flowLayoutPanel1.Controls.Add(new ChartBar { Personal = false, Goal = g });
                }
            }
        }

        private void button2_Click(object sender, EventArgs e)
        {
            button1.ForeColor = Color.DodgerBlue;
            button1.BackColor = Color.White;
            button2.ForeColor = Color.White;
            button2.BackColor = Color.DodgerBlue;
            addMy();
        }

        private void addMy()
        {
            removeItems();
            if (Data.LoginedUser is null)
            {
                flowLayoutPanel1.Controls.Add(new Label { Text = "     로그인 후 확인 가능합니다.", TextAlign = ContentAlignment.MiddleCenter, Size = new Size(439, 245) });
            }
            else
            {
                using (var db = new global_goalsEntities())
                {
                    foreach (var item in MdiChildren)
                    {
                        foreach (goals g in db.goals)
                        {
                            flowLayoutPanel1.Controls.Add(new ChartBar { Personal = true, Goal = g });
                        }
                    }
                }
            }
        }

        private void button1_Click(object sender, EventArgs e)
        {
            button2.ForeColor = Color.DodgerBlue;
            button2.BackColor = Color.White;
            button1.ForeColor = Color.White;
            button1.BackColor = Color.DodgerBlue;
            addEvery();
        }

        private void removeItems()
        {
            var list = flowLayoutPanel1.Controls.Cast<Control>().Where(x => !(x is Button || x == label1)).ToList();

            foreach (var bar in list)
            {
                flowLayoutPanel1.Controls.Remove(bar);
            }
        }
    }
}
