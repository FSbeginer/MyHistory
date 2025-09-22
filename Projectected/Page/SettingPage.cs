using Projectected.Controls;
using Projectected.Model;
using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Diagnostics.PerformanceData;
using System.Drawing;
using System.Drawing.Drawing2D;
using System.IO;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Windows.Forms;

namespace Projectected.Page
{
    public partial class SettingPage : UserControl
    {
        public SettingPage()
        {
            InitializeComponent();
        }

        private void button1_Click(object sender, EventArgs e)
        {
            button1.ForeColor = Color.White;
            button1.BackColor = Color.DodgerBlue;
            button2.ForeColor = Color.DodgerBlue;
            button2.BackColor = Color.White;
            addReceipt(true);
        }

        private void button2_Click(object sender, EventArgs e)
        {
            button2.ForeColor = Color.White;
            button2.BackColor = Color.DodgerBlue;
            button1.ForeColor = Color.DodgerBlue;
            button1.BackColor = Color.White;
            addReceipt(false);
        }

        private void SettingPage_Load(object sender, EventArgs e)
        {
            if (Data.LoginedUser is null)
            {
                Controls.Remove(panel1);
                setLocate();
            }
            else
            {
                button1_Click(button1, e);
                setData();
            }

            circleImg();
        }

        private void setData()
        {
            lblName.Text = Data.LoginedUser.Name + "";
            lblPoint.Text = Data.LoginedUser.Point.ToString("C0");

            getUserImage();
            using (var db = new global_goalsEntities())
            {
                var thisMonth = db.donate.Where(x => x.Date.Month == DateTime.Now.Month && x.Date.Year == DateTime.Now.Year && x.User_no == Data.LoginedUser.No).Sum(x => (int)x.Totalamount);
                lblTot.Text = thisMonth.ToString("C0");
                var direct = db.donate.Where(x => x.User_no == Data.LoginedUser.No).Sum(x => x.Directamount).ToString("C0");
                lblDirect.Text = direct;
                var totalAmount = db.donate.Where(x => x.User_no == Data.LoginedUser.No).Sum(x => x.Totalamount).ToString("C0");
                lblTotal.Text = totalAmount;
            }
        }

        private void getUserImage()
        {
            string path = new[] { ".png", ".jpg" }.Select(ext => $@".\datafiles\프로필\{Data.LoginedUser.No}{ext}").FirstOrDefault(File.Exists);
            if (path != null)
            {
                byte[] img = File.ReadAllBytes(path);
                using (var ms = new MemoryStream(img))
                    pictureBox1.Image = Image.FromStream(ms);
            }
        }

        private void circleImg()
        {
            GraphicsPath path = new GraphicsPath();
            path.AddEllipse(pictureBox1.ClientRectangle);
            pictureBox1.Region = new Region(path);
        }

        private void setLocate()
        {
            pictureBox1.Location = new Point((Width - pictureBox1.Width) / 2, pictureBox1.Location.Y);
            lblName.Visible = false;
            panel3.Location = new Point((Width - panel3.Width) / 2, panel3.Location.Y);
            label2.Location = new Point((Width - label2.Width) / 2, label2.Location.Y);
            lblTot.Location = new Point((Width - lblTot.Width) / 2, lblTot.Location.Y);
        }

        private void addReceipt(bool month)
        {
            flowLayoutPanel1.Controls.Clear();
            using (var db = new global_goalsEntities())
            {
                if (month)
                {
                    var done = db.donate.Where(x => x.Date.Month == DateTime.Now.Month && x.Date.Year == DateTime.Now.Year && x.User_no == Data.LoginedUser.No)
                        .ToList();
                    foreach (var d in done)
                    {
                        SettingPic pic = new SettingPic() { Done = d };
                        flowLayoutPanel1.Controls.Add(pic);
                    }
                }
                else
                {
                    var done = db.donate.Where(x => x.User_no == Data.LoginedUser.No)
                        .ToList();
                    foreach (var d in done)
                    {
                        SettingPic pic = new SettingPic() { Done = d };
                        flowLayoutPanel1.Controls.Add(pic);
                    }
                }
            }
        }

        private void pictureBox1_DoubleClick(object sender, EventArgs e)
        {
            if (Data.LoginedUser is null)
                return;
            OpenFileDialog dialog = new OpenFileDialog();
            dialog.Multiselect = false;
            dialog.Filter = "PNG File|*.png";
            if (dialog.ShowDialog() == DialogResult.OK)
            {
                pictureBox1.Image?.Dispose();
                pictureBox1.Image = null;
                string path = dialog.FileName;
                string destination = Path.Combine($@".\datafiles\프로필\", $"{Data.LoginedUser.No}.png");

                if (File.Exists($@".\datafiles\프로필\{Data.LoginedUser.No}.jpg"))
                    File.Delete($@".\datafiles\프로필\{Data.LoginedUser.No}.jpg");

                File.Copy(path, destination, true);

                getUserImage();
            }

        }
    }
}
