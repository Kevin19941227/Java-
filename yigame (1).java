package checker;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Frame;
import java.awt.Graphics;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class yigame {
	public static void main(String[] args) {
		new yigame().run();
	}

	void run() {
		System.out.println("run");
		Frame f = new Frame();
		f.setSize(1000, 1000);
		f.setVisible(true);
		f.add(new mycanvas());
		f.addWindowListener(new WindowAdapter() {
			@Override

			public void windowClosing(WindowEvent e) {
				System.exit(0);
			}
		});

	}
}

class myCircle {
	int x;
	int y;
	int r;

	public myCircle(int x, int y, int r) {
		super();
		this.x = x;
		this.y = y;
		this.r = r;
	}

	void draw(Graphics g) {
		g.fillOval(x - r, y - r, 2 * r, 2 * r);
		g.setColor(Color.black);
		g.drawOval(x - r, y - r, 2 * r, 2 * r);
	}

	public void set(int x, int y) {
		this.x = x;
		this.y = y;
	}
}

class myBoard {
	int X0;
	int Y0;
	int d = 30;
	int r = 10;
	List<myCircle> A = new ArrayList<>();

	public myBoard(int x0, int y0, int d, int r) {
		super();
		X0 = x0;
		Y0 = y0;
		this.d = d;
		this.r = r;
	}

	void init(int X0, int Y0, int d, int r) {
		this.X0 = X0;
		this.Y0 = Y0;
		this.d = d;
		this.r = r;
		int i;
		int j;
		int m;
		int s;
		int n;
		int x0;
		int y0;
		double theta = Math.PI / 3;
		int x;
		int y;
		for (i = 0; i < 9; i++) {
			m = i - 4;
			s = Math.abs(m);
			n = 9 - s;
			x0 = X0 - 2 * d + s * d / 2;
			y0 = (int) (Y0 + (4 * d * Math.sin(theta) - i * d * Math.sin(theta)));
			for (j = 0; j < n; j++) {
				x = x0 + j * d;
				y = y0;
				A.add(new myCircle(x, y, r));
			}
		}

		double wholetheta = Math.PI / 3;
		double thetaeight = Math.PI / 4;
		double thetatiny = Math.PI / 8;
		double thetatintiny = Math.PI / 4.75;

		// 5.9
		myCircle c = A.get(30);
		for (int q = 0; q < 6; q++) {
			A.add(new myCircle((int) (c.x + 5.9 * d * Math.sin(theta * q)), (int) (c.y + 5.9 * d * Math.cos(theta * q)),
					r));
			double shit = d * 0.415;
			System.out.println(shit);
			for (int z = 0; z < 8; z++) {

				A.add(new myCircle(
						(int) (c.x + 5.9 * d * Math.sin(theta * q)
								+ 3 * shit * Math.sin(thetaeight * z + wholetheta * q + thetatiny)),
						(int) (c.y + 5.9 * d * Math.cos(theta * q)
								+ 3 * shit * Math.cos(thetaeight * z + wholetheta * q + thetatiny)),
						r));
			}
			for (int z = 0; z < 8; z++) {
				if (z != 4)
					A.add(new myCircle(
							(int) (c.x + 5.9 * d * Math.sin(theta * q)
									+ 5.7 * shit * Math.sin(thetaeight * z + wholetheta * q)),
							(int) (c.y + 5.9 * d * Math.cos(theta * q)
									+ 5.7 * shit * Math.cos(thetaeight * z + wholetheta * q)),
							r));
			}
			for (int z = 0; z < 8; z++) {
				if (z != 4 && z != 3)
					A.add(new myCircle(
							(int) (c.x + 5.9 * d * Math.sin(theta * q)
									+ 6 * shit * Math.sin(thetaeight * z + thetatiny + wholetheta * q)),
							(int) (c.y + 5.9 * d * Math.cos(theta * q)
									+ 6 * shit * Math.cos(thetaeight * z + thetatiny + wholetheta * q)),
							r));
			}
		}

	}

	void myDrawLines(Graphics g) {
		int[][] yyy = { 
				{ 121, 122, 123, 55, 42, 124, 125, 126 }, 
				{ 100, 99, 104, 103, 102, 10, 25, 101 },
				{ 79, 78, 77, 82, 81, 80, 1, 3 }, 
				{ 5, 189, 188, 187, 192, 191, 190, 18 },
				{ 168, 50, 35, 167, 166, 165, 170, 169 }, 
				{ 147, 146, 59, 57, 145, 144, 143, 148 } };
		for (int i = 0; i < 6; i++) {
			int[] xp = new int[8];
			int[] yp = new int[8];
			for (int j = 0; j < yyy[i].length; j++) {
				xp[j] = A.get(yyy[i][j]).x;
				yp[j] = A.get(yyy[i][j]).y;
			}
			g.setColor(Color.getHSBColor((float)((i*0.35+0.2)%1.0), (float)0.8, (float)0.5));
			g.fillPolygon(xp, yp, 8);
		}
		int[][] coor = { { 75, 2 }, { 67, 2 }, { 67, 3 }, { 66, 3 }, { 66, 4 }, { 74, 4 }, { 97, 11 }, { 89, 11 },
				{ 89, 18 }, { 88, 18 }, { 88, 26 }, { 96, 26 }, { 119, 43 }, { 111, 43 }, { 111, 50 }, { 110, 50 },
				{ 110, 56 }, { 118, 56 }, { 141, 60 }, { 133, 60 }, { 133, 59 }, { 132, 59 }, { 132, 58 }, { 140, 58 },
				{ 163, 51 }, { 155, 51 }, { 155, 44 }, { 154, 44 }, { 154, 36 }, { 162, 36 }, { 185, 19 }, { 177, 19 },
				{ 177, 12 }, { 176, 12 }, { 176, 6 }, { 184, 6 } };

		for (int i = 0; i < 61; i++) {
			for (int j = 0; j < 61; j++) {
				myCircle c1 = A.get(i);
				myCircle c2 = A.get(j);
				if (Math.sqrt(Math.pow(c1.x - c2.x, 2) + Math.pow(c1.y - c2.y, 2)) <= (d * 1.5)) {
					g.setColor(Color.black);
					g.drawLine(c1.x, c1.y, c2.x, c2.y);
				}
			}
		}
		for (int a = 0; a < 6; a++) {
			for (int i = (61 + a * 22); i < (83 + a * 22); i++) {
				for (int j = (61 + a * 22); j < (83 + a * 22); j++) {
					myCircle c1 = A.get(i);
					myCircle c2 = A.get(j);
					if (Math.sqrt(Math.pow(c1.x - c2.x, 2) + Math.pow(c1.y - c2.y, 2)) <= (d * 1.5)) {
						g.setColor(Color.black);
						g.drawLine(c1.x, c1.y, c2.x, c2.y);
					}
				}
			}
		}

		for (int i = 0; i < coor.length; i++) {
			myCircle c1 = A.get(coor[i][0] - 1);
			myCircle c2 = A.get(coor[i][1] - 1);
			g.setColor(Color.black);
			g.drawLine(c1.x, c1.y, c2.x, c2.y);
		}

//		double theta = Math.PI / 3;
//		double thetaeight = Math.PI / 4;
//		double thetatiny = Math.PI / 8;
//		myCircle c = A.get(30);
//		g.drawLine(c.x, c.y, (int)(c.x+5*d*Math.sin(theta)), (int)(c.y+5*d*Math.cos(theta)));
//		g.drawLine(c.x, c.y, (int)(c.x+5*d*Math.sin(theta*2)), (int)(c.y+5*d*Math.cos(theta*2)));
//		g.drawLine(c.x, c.y, (int)(c.x+5*d*Math.sin(theta*3)), (int)(c.y+5*d*Math.cos(theta*3)));
//		g.drawLine(c.x, c.y, (int)(c.x+5*d*Math.sin(theta*4)), (int)(c.y+5*d*Math.cos(theta*4)));
//		g.drawLine(c.x, c.y, (int)(c.x+5*d*Math.sin(theta*5)), (int)(c.y+5*d*Math.cos(theta*5)));
//		g.drawLine(c.x, c.y, (int)(c.x+5*d*Math.sin(theta*6)), (int)(c.y+5*d*Math.cos(theta*6)));
//		

//		(int)(c.x+5*d*Math.sin(theta))
//		(int)(c.y+5*d*Math.cos(theta))

		//////////////////////////////////////// 平線
//		for (int i = 0; i < A.size(); i++) {
//			myCircle c1 = A.get(i);
//			if (i + 1 < A.size()) {
//				myCircle c2 = A.get(i + 1);
//				if (Math.sqrt(Math.pow(c1.x - c2.x, 2) + Math.pow(c1.y - c2.y, 2)) <= (3 * d)) {
//					g.setColor(Color.black);
//					g.drawLine(c1.x, c1.y, c2.x, c2.y);
//				}
//			}
//		}
//		///////////////////////////////////// 左斜
//		int m;
//		int s;
//		int n;
//		int num = 0;
//		for (int i = 0; i < 9; i++) {
//			m = i - 4;
//			s = Math.abs(m);
//			n = 9 - s;
//			for (int j = 0; j < n; j++) {
//				if (num + n + 1 > 61)
//					break;
//				int a=num+n+1;
//				if (num + n + 1 > 35)
//					a=num+n;
//					myCircle c1 = A.get(num);
//					myCircle c2 = A.get(a);
//					if (Math.sqrt(Math.pow(c1.x - c2.x, 2) + Math.pow(c1.y - c2.y, 2)) <= (3 * d)) {
//						g.setColor(Color.black);
//						g.drawLine(c1.x, c1.y, c2.x, c2.y);
//					}
//				num += 1;
//			}
//		}
//		////////////////////////// 右斜與下平
//		num = 0;
//		for (int i = 0; i < 9; i++) {
//			m = i - 4;
//			s = Math.abs(m);
//			n = 9 - s;
//			for (int j = 0; j < n; j++) {
//				if (num - n + 1 >= 0) {
//					int a = num - n + 1;
//					if (a >= 28) {
//						a = num - n;
//					}
//					myCircle c1 = A.get(num);
//					myCircle c2 = A.get(a);
//					g.setColor(Color.black);
//					g.drawLine(c1.x, c1.y, c2.x, c2.y);
//				}
//				num += 1;
//			}
//		}
//		///////////////////////////////
	}

	void draw(Graphics g, int curpoint, ArrayList<Integer> neipoint,ArrayList<Integer> zombiepoint) {
		myDrawLines(g);
		int number = 1;
		g.setColor(Color.white);

		g.setColor(Color.white);
		for (myCircle c : A) {
			for (int i = 0; i < neipoint.size(); i++) {
				if (number == neipoint.get(i)) {
					g.setColor(Color.red);
				}
			}

			for (int i = 0; i < zombiepoint.size(); i++) {
				if (number == zombiepoint.get(i)) {
					g.setColor(Color.yellow);
				}
			}
			if (curpoint != -1 && number == curpoint + 1) {
				g.setColor(Color.blue);
			}
			c.draw(g);
			g.drawString(String.valueOf(number), c.x - (r / 2) - 1, c.y + (r / 2));
			number++;
			g.setColor(Color.white);
		}
	}

	double pointdistance(myCircle a, int x, int y) {
		return Math.sqrt(Math.pow(a.x - x, 2) + Math.pow(a.y - y, 2));
	}

}

class mycanvas extends Canvas implements MouseListener, MouseMotionListener {
    int[][] special = {
        {11, 89, 97}, {18, 89, 88}, {26, 88, 96}, 
        {43, 119, 111}, {50, 110, 111}, {56, 110, 118}, 
        {60, 133, 141}, {59, 132, 133}, {58, 132, 140}, 
        {51, 155, 163}, {44, 155, 154}, {36, 154, 162}, 
        {19, 185, 177}, {12, 177, 176}, {6, 176, 184}, 
        {2, 75, 67}, {3, 67, 66}, {4, 66, 74},
    };

    ArrayList<Integer> zombiepoint   = new ArrayList<>(); 
    ArrayList<Integer> neipoint      = new ArrayList<>(); 
    ArrayList<Integer> jumpedZombies = new ArrayList<>(); 

    myBoard board = null;
    int currentpoint = 30; // 初始位置 (1-based => 第31顆)
    boolean gameOver = false;
    int roundNumber  = 1;  // 回合
    Random rand      = new Random();

    int mouseX;
    int mouseY;

    public mycanvas() {
        super();
        setSize(800, 800);
        int X0 = 400, Y0 = 400, d = 30, r = 10;
        board = new myBoard(X0, Y0, d, r);
        board.init(X0, Y0, d, r);

        addMouseListener(this);
        addMouseMotionListener(this);
        computeNeipoint(currentpoint);
    }

    @Override
    public void paint(Graphics g) {
        board.draw(g, currentpoint, neipoint, zombiepoint);
        if (gameOver) {
            g.setColor(Color.red);
            g.drawString("Game Over! 玩家無法再移動!", 50, 50);
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if (gameOver) {
            return;
        }
        mouseX = e.getX();
        mouseY = e.getY();

        int oldIndex = currentpoint;
        myCircle nearest = board.A.get(0);
        int newIndex = 0;
        for (int i = 0; i < board.A.size(); i++) {
            myCircle c = board.A.get(i);
            double distC   = board.pointdistance(c, mouseX, mouseY);
            double distMin = board.pointdistance(nearest, mouseX, mouseY);
            if (distC < distMin) {
                newIndex = i;
                nearest  = c;
            }
        }

        currentpoint = newIndex;

        if (zombiepoint.contains(currentpoint + 1)) {
            currentpoint = oldIndex;
            return;
        }
        if (!neipoint.contains(currentpoint + 1)) {
            currentpoint = oldIndex;
            return;
        }
        double dist = board.pointdistance(
            board.A.get(oldIndex),
            board.A.get(currentpoint).x,
            board.A.get(currentpoint).y
        );
        boolean isJump = (dist > 1.5 * board.d);
        computeNeipoint(currentpoint);
        endRound(isJump);

        repaint();
    }

    private void endRound(boolean isJump) {
        if (isJump) {
            for (Integer z : jumpedZombies) {
                zombiepoint.remove(z);
            }
            jumpedZombies.clear();
        } 
        else {
            generateZombies(roundNumber);
            roundNumber++;
        }

        moveAllZombiesCloser();

        computeNeipoint(currentpoint);
        if (neipoint.isEmpty()) {
            gameOver = true;
            System.out.println("Game Over! 玩家無法再移動!");
        }
    }

    private void generateZombies(int howMany) {
        int minIdx = 60;  // 61 - 1
        int maxIdx = 192; // 193 - 1
        int count = 0;
        int attempts = 0;

        while (count < howMany && attempts < 1000) {
            attempts++;
            int idx = rand.nextInt(maxIdx - minIdx + 1) + minIdx; // 60~192
            if (!zombiepoint.contains(idx + 1) && idx < board.A.size()) {
                zombiepoint.add(idx + 1);
                count++;
            }
        }
    }

    private void moveAllZombiesCloser() {
        if (zombiepoint.isEmpty()) return;

        myCircle pC = board.A.get(currentpoint);
        int px = pC.x, py = pC.y;

        ArrayList<Integer> newZlist = new ArrayList<>();

        for (Integer z : zombiepoint) {
            int zIdx = z - 1; 
            myCircle zC = board.A.get(zIdx);
            double minDistToPlayer = board.pointdistance(zC, px, py);
            int bestIdx = zIdx;

            for (int i = 0; i < board.A.size(); i++) {
                double d2 = board.pointdistance(board.A.get(i), zC.x, zC.y);

                if (d2 >= 0.85 * board.d && d2 <= 1.5 * board.d) {
                    double dp = board.pointdistance(board.A.get(i), px, py);
                    if (dp < minDistToPlayer) {
                        minDistToPlayer = dp;
                        bestIdx = i;
                    }
                }
            }

            newZlist.add(bestIdx + 1); // 轉回 1-based
        }
        zombiepoint.clear();
        zombiepoint.addAll(newZlist);
    }


    private void computeNeipoint(int cIndex) {
        neipoint.clear();
        jumpedZombies.clear(); 

        myCircle curC = board.A.get(cIndex);

        int eightside = -1;
        if (cIndex >= 61) {
            eightside = (cIndex - 61) / 22;
        }

        for (int i = 0; i < board.A.size(); i++) {
            double dist = board.pointdistance(board.A.get(i), curC.x, curC.y);
            if (dist >= 0.85 * board.d && dist <= 1.5 * board.d) {
                if (i >= 61) {
                    int side2 = (i - 61) / 22;
                    if (side2 != eightside) {
                        continue;
                    }
                }
                if (!zombiepoint.contains(i + 1)) {
                    neipoint.add(i + 1);
                }
            }
        }

        for (int i = 0; i < special.length; i++) {
            if (cIndex == (special[i][0] - 1)) {
                if (!zombiepoint.contains(special[i][1])) {
                    neipoint.add(special[i][1]);
                }
                if (!zombiepoint.contains(special[i][2])) {
                    neipoint.add(special[i][2]);
                }
            }
        }

        for (int i = 0; i < board.A.size(); i++) {
            double dist = board.pointdistance(board.A.get(i), curC.x, curC.y);
            if (dist >= 0.85 * board.d && dist <= 1.5 * board.d) {
                if (zombiepoint.contains(i + 1)) {
                    myCircle cZombie = board.A.get(i);
                    int dx = cZombie.x - curC.x;
                    int dy = cZombie.y - curC.y;
                    int tx = cZombie.x + dx;
                    int ty = cZombie.y + dy;
                    int candidateIndex = -1;
                    double minD2 = Double.MAX_VALUE;
                    for (int j = 0; j < board.A.size(); j++) {
                        double d2 = board.pointdistance(board.A.get(j), tx, ty);
                        if (d2 < minD2) {
                            minD2 = d2;
                            candidateIndex = j;
                        }
                    }
                    if (candidateIndex != -1 && minD2 < 0.8 * board.d &&
                        !zombiepoint.contains(candidateIndex + 1)) {
                        if (candidateIndex >= 61) {
                            int side2 = (candidateIndex - 61) / 22;
                            if (side2 != eightside) {
                                continue;
                            }
                        }
                        if (!neipoint.contains(candidateIndex + 1)) {
                            neipoint.add(candidateIndex + 1);
                            if (!jumpedZombies.contains(i + 1)) {
                                jumpedZombies.add(i + 1);
                            }
                        }
                    }
                }
            }
        }
    }
    @Override
    public void mousePressed(MouseEvent e) {
        // 需要至少有個空白區塊
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        // 同上
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        // 同上
    }

    @Override
    public void mouseExited(MouseEvent e) {
        // 這就是那個你漏掉的 method
    }

    // ==== MouseMotionListener ====
    @Override
    public void mouseDragged(MouseEvent e) {
        // 同上
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        // 同上
    }
}
