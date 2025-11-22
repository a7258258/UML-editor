package button;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;


public class generalization_line extends base_line {
	
	generalization_line(connection_port src_port, connection_port dest_port){
		super(src_port, dest_port);
	}
	
	@Override
	public void paint(Graphics g) {
		super.paint(g);
		
		int x1, y1, x2, y2;

        x1 = this.src_port.x;
        y1 = this.src_port.y;
        x2 = this.dest_port.x;
        y2 = this.dest_port.y;
        int dx = x2 - x1, dy = y2 - y1;
        int d = 20, h = 10;
        double D = Math.sqrt(dx*dx + dy*dy);
        double xm = D - d, xn = xm, ym = h, yn = -h, x;
        double sin = dy / D, cos = dx / D;

        x = xm*cos - ym*sin + x1;
        ym = xm*sin + ym*cos + y1;
        xm = x;

        x = xn*cos - yn*sin + x1;
        yn = xn*sin + yn*cos + y1;
        xn = x;

        int[] xpoints = {x2, (int) xm, (int) xn};
        int[] ypoints = {y2, (int) ym, (int) yn};
       
		Graphics2D g2 = (Graphics2D)g.create();
		g2.setColor(Color.BLACK);
        g2.drawLine(x1, y1, x2, y2);
        g2.fillPolygon(xpoints, ypoints, 3);
        g.drawPolygon(xpoints, ypoints, 3);
	}
}