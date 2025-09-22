using Projectected.Model;
using Projectected.View;
using System;
using System.Collections.Generic;
using System.Collections.ObjectModel;
using System.Drawing;
using System.IO;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Windows.Forms;

namespace Projectected
{
    internal class Data
    {
        public static user LoginedUser;

        public static goals MyGoal;
        
        public static Image GetImage(string path) => Image.FromFile($@".\datafiles\{path}");

        public static void MsgInfo(string msg) => MessageBox.Show(msg, "정보", MessageBoxButtons.OK, MessageBoxIcon.Information);

        public static void MsgErr(string msg) => MessageBox.Show(msg, "경고", MessageBoxButtons.OK, MessageBoxIcon.Error);

        public static void Show(Form form, Form prev)
        {
            prev.Hide();

            form.ShowDialog();
            
            form.Dispose();
            
            prev.Show();
        }

        public static void GoMain()
        {
            foreach (Form form in Application.OpenForms)
            {
                if(form is MainForm) {
                    (form as MainForm).ChagePage(1);
                }
                else
                {
                    form.Hide();
                    form.Close();
                }
            }

        }

        public static Icon GetIcon(string path)
        {
            using(Bitmap bi = new Bitmap(GetImage(path)))
            {
                IntPtr intPtr = bi.GetHicon();
                return Icon.FromHandle(intPtr);
            }
        } 

        public static void SetButton(Control.ControlCollection controls)
        {
            foreach (Control control in controls)
            {
                if(control is Button button)
                {
                    button.BackColor = Color.DodgerBlue;
                    button.ForeColor = Color.White;
                }
                if (control.HasChildren)
                {
                    SetButton(control.Controls);
                }
            }
        }
    }
}
