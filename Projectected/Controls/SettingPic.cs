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
    public partial class SettingPic : UserControl
    {
        public donate Done { get; set; }

        Image img, grayImg;

        public SettingPic()
        {
            InitializeComponent();
        }

        private void SettingPic_Load(object sender, EventArgs e)
        {
            img = Data.GetImage($@"목표\{Done.Goal_no}.png");
            button1.BackgroundImage = img;
            grayImg = getGrayImg(img);
        }

        private Image getGrayImg(Image img)
        {
            Bitmap bi = new Bitmap(img);
            for (int i = 0; i < bi.Width; i++)
            {
                for (int j = 0; j < bi.Height; j++)
                {
                    Color c = bi.GetPixel(i, j);
                    int gray = (c.R + c.G + c.B)/3;
                    bi.SetPixel(i, j, Color.FromArgb(255, gray, gray, gray));
                }
            }

            return bi;
        }

        private void SettingPic_MouseEnter(object sender, EventArgs e)
        {
            this.BorderStyle = BorderStyle.FixedSingle;
            Padding = new Padding(5);
            button1.BackgroundImage = grayImg;
            string recipt = $"{Done.Date:yyyy-MM-dd}\n{Done.Totalamount:C0}";
            button1.Text = recipt;
        }

        private void SettingPic_MouseLeave(object sender, EventArgs e)
        {
            this.BorderStyle = BorderStyle.None;
            Padding = new Padding(0);
            button1.BackgroundImage = img;
            button1.Text = "";
        }
    }
}
