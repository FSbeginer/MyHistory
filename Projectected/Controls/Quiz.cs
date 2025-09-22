using System;
using System.Collections;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Linq;
using System.Text;
using System.Threading;
using System.Threading.Tasks;
using System.Windows.Forms;

namespace Projectected.Controls
{
    public partial class Quiz : BaseForm
    {
        public Quiz()
        {
            InitializeComponent();

        }

        int len;
        int[] cuts;
        ArrayList answerList;
        int[,] dp, cutOrder;
        int[] pos;
        private Point org;

        private void Quiz_Load(object sender, EventArgs e)
        {
            Icon = Data.GetIcon($@"logo\logo.png");
            picBackGround.Image = Data.GetImage($@"퀴즈.png");
            picCar.Image = Data.GetImage("자동차.png");

            picCar.Parent = picBackGround;

            fillDp();
            txtLength.Text = len + "";
            txtCutpos.Text = string.Join(",", cuts);
        }

        private void fillDp()
        {
            Random r = new Random();
            len = r.Next(1, 50);
            int N = r.Next(1, 10);
            cuts = new int[N];
            for (int i = 0; i < N;)
            {
                int rno = r.Next(1, len);
                if (!cuts.Contains(rno))
                {
                    cuts[i] = rno;
                    i++;
                }
            }

            Array.Sort(cuts);
            dp = new int[N + 2, N + 2];
            pos = new int[N + 2];
            pos[0] = 0;
            pos[N + 1] = len;
            Array.Copy(cuts, 0, pos, 1, N);
            cutOrder = new int[N + 2, N + 2];

            for (int i = 0; i < N + 2; i++)
            {
                for (int j = 0; j < N + 2; j++)
                {
                    dp[i, j] = i + 1 == j ? 0 : int.MaxValue;
                }
            }

            for (int length = 2; length < N + 2; length++)
            {
                for (int i = 0; i + length < N + 2; i++)
                {
                    int j = i + length;
                    for (int k = i + 1; k < j; k++)
                    {
                        int cost = dp[i, k] + dp[k, j] + (pos[j] - pos[i]);
                        if (dp[i, j] > cost)
                        {
                            cutOrder[i, j] = k;
                            dp[i, j] = cost;
                        }
                    }
                }
            }

            answerList = new ArrayList();
            findAnswer(0, N + 1);

        }

        private void button1_Click(object sender, EventArgs e)
        {
            string answer = string.Join(",", answerList.Cast<string>());
            if (answer != txtAnswer.Text)
            {
                Data.MsgErr("최소 비용이 아닙니다.");
                return;
            }
            go();
            if (Data.LoginedUser is null)
            {
                Data.MsgErr("로그인을 하지 않아 적립금을 받을 수 없습니다.");
                reset();
                return;
            }
            new Coin() { Point = 25 }.ShowDialog();
            reset();
        }

        private void reset()
        {
            picCar.Location = org;
            txtAnswer.Text = "";
            fillDp();
            txtLength.Text = len + "";
            txtCutpos.Text = string.Join(",", cuts);
        }

        private async void go()
        {
            org = picCar.Location;
            while (picCar.Right != picBackGround.Width)
            {
                picCar.Left += 1;
                await Task.Delay(1);
            }
        }

        private void findAnswer(int i, int j)
        {
            if (i + 1 >= j) return;

            int k = cutOrder[i, j];
            answerList.Add(pos[k] + "");
            findAnswer(i, k);
            findAnswer(k, j);
        }
    }
}
