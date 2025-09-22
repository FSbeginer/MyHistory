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
    public partial class GoalSelect : BaseForm
    {
        public GoalSelect()
        {
            InitializeComponent();
            IsInfo =  true;
        }

        private void GoalSelect_Load(object sender, EventArgs e)
        {
            using(var db = new global_goalsEntities())
            {
                foreach (var goal in db.goals)
                {
                    var bar = new SelectBar(goal);
                    flowLayoutPanel1.Controls.Add(bar);
                }
            }
        }
    }
}
