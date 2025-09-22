using Projectected.Controls;
using Projectected.Page;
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
    public partial class MainForm : BaseForm
    {
        string[] txts = "탐색,목표,기부,설정".Split(',');
        string[] paths = "updates,the goals,donate,settings".Split(',');
        
        public MainForm()
        {
            InitializeComponent();
        }

        private void MainForm_Load(object sender, EventArgs e)
        {
            Icon = Data.GetIcon($@"logo\logo.png");

            AddMenu();

            ChagePage(1);

            notifyIcon1.Icon = this.Icon;

            notifyIcon1.ShowBalloonTip(2000, "환영합니다", "로그인하기", ToolTipIcon.Info);
        }

        public void ChagePage(int idx)
        {
            foreach (MenuIcon menu in tableLayoutPanel1.Controls)
            {
                bool isSelected = menu.idx == idx;
                menu.label1.ForeColor = isSelected ? Color.DodgerBlue: Color.Silver;
                menu.Image = isSelected ? Data.GetImage($@"logo\{paths[menu.idx]}1.png") : Data.GetImage($@"logo\{paths[menu.idx]}0.png");
            }
            
            Type[] types = { typeof(UpdatePage), typeof(GoalPage), typeof(DonatePage), typeof(SettingPage) };

            var page = Activator.CreateInstance(types[idx]) as UserControl;
            
            Text = txts[idx];

            page.Dock = DockStyle.Fill; 

            panel1.Controls.Clear();

            panel1.Controls.Add(page);
        }

        private void AddMenu()
        {

            for (int i = 0; i < 4; i++)
            {
                MenuIcon menu = new MenuIcon()
                {
                    idx = i,
                    txt = txts[i],
                    Image = Data.GetImage($@"logo\{paths[i]}0.png")
                };
                tableLayoutPanel1.Controls.Add(menu);
            }

        }

        private void notifyIcon1_Click(object sender, EventArgs e)
        {
            if(Data.LoginedUser != null)
            {
                Data.LoginedUser = null;
                Data.GoMain();
            }
            else
            {
                Data.Show(new Login(), this);
            }
        }
    }
}
