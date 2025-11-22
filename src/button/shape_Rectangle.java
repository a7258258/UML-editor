package button;
import java.awt.Graphics;
import javax.swing.*;
import java.awt.Point;
import java.awt.Graphics2D;
import java.awt.Color;

public class shape_Rectangle extends base_shape {

	shape_Rectangle(Point mousePt,int depth){	    
		this.x=mousePt.x;
		this.y=mousePt.y;
		this.width=150;
		this.height=200;
		this.depth=depth;
	    this.port_n.x = (x+(x+width))/2-5;
	    this.port_n.y = y-11; 
	    
	    this.port_s.x = (x+(x+width))/2-5;
	    this.port_s.y = y+height;

	    this.port_w.x = x-11;
	    this.port_w.y = (y+y+height)/2-9;

	    this.port_e.x = x+width;
	    this.port_e.y = (y+y+height)/2-9;
	}
	
	@Override
	public void paint(Graphics g) {  
		super.paint(g);
		update_port();
	    Graphics2D g2 = (Graphics2D)g.create();
	    g2.setColor(Color.RED);
	    g2.fillRect(x, y, width, height);
	    g2.setColor(Color.BLACK);
	    g2.drawRect(x, y, width, height);
	    g2.drawLine(x, y+(height/3*2), x+width, y+(height/3*2));
	    g2.drawLine(x, y+(height/3*1), x+width, y+(height/3*1));
	    g2.setFont (myFont);
	    g2.drawString (name, x+3, y+(height/3*1)-25);

	    if(isSelected) {
		    port_n.paint(g2);
		    port_s.paint(g2);
		    port_w.paint(g2);
		    port_e.paint(g2);
	    }	
	}  
	
	public void update_port() {
		this.port_n.x = (x+(x+width))/2-5;
	    this.port_n.y = y-11; 
	    
	    this.port_s.x = (x+(x+width))/2-5;
	    this.port_s.y = y+height;

	    this.port_w.x = x-11;
	    this.port_w.y = (y+y+height)/2-9;

	    this.port_e.x = x+width;
	    this.port_e.y = (y+y+height)/2-9;
	}
	
}
