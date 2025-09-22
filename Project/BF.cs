using Project.Contorls;
using Project.Model;
using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Diagnostics;
using System.Drawing;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Windows.Forms;

namespace Project
{
    public partial class BF : Form
    {
        public static Bitmap bi;
        public BF()
        {
            InitializeComponent();
        }

        private void BF_Load(object sender, EventArgs e)
        {
            MainLogo logo = new MainLogo();
            bi = new Bitmap(logo.Width, logo.Height);
            logo.DrawToBitmap(bi, logo.ClientRectangle);
        }
        public static void setLogo(PictureBox pic)
        {
            pic.SizeMode = PictureBoxSizeMode.StretchImage;
            pic.Image = bi;
        }
        public static void msgInfo(string msg)
        {
            MessageBox.Show(msg, "정보", MessageBoxButtons.OK, MessageBoxIcon.Information);
        }
        public static void msgErr(string msg)
        {
            MessageBox.Show(msg, "경고", MessageBoxButtons.OK, MessageBoxIcon.Error);
        }

        public static void showPage(Form next, Form prev)
        {
            prev.Hide();
            next.ShowDialog();
            try
            {
                next.Dispose();
                prev.Show();
            }
            catch (Exception)
            {
            }
        }

        public static int getIdx(int age)
        {
            if (age < 5)
            {
                return 4;
            }
            else if (age < 13)
            {
                return 3;

            }
            else if (age < 19)
            {
                return 2;
            }
            else
            {
                return 1;
            }
        }
        public static int uage;
        public static string uold;
        public static user loginedUser;
        public static int getAge(DateTime birth)
        {
            int age = DateTime.Now.Year - birth.Year;
            if(DateTime.Now.Month < birth.Month ||(DateTime.Now.Month == birth.Month && birth.Day > DateTime.Now.Day))
            {
                age--;
            }
            return age;
        }

        public static int getPrice(int sno, int eno)
        {
            return Math.Abs(sno - eno) * 1000 + 5000;
        }
        public static TimeSpan getArrived(TimeSpan time, int sno, int eno)
        {
            return time.Add(new TimeSpan(0, Math.Abs(sno - eno) * 10, 0));
        }
        public static Image GetImage(string path)
        {
            return Image.FromFile("./지급자료/"+path);
        }
        public static int getDiscount(int price)
        {
            int[] s = {0,0,20,40,100 };
            return (int)(price * (s[getIdx(uage)] / 100.0));
        }
    }
}
