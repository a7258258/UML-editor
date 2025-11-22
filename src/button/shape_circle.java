package button;
import java.awt.Color;
import java.awt.geom.Ellipse2D;
import java.awt.Graphics;
import java.awt.Point;
import java.awt.Graphics2D;


public class shape_circle extends base_shape {
	//private static Point mousePt;
	protected Ellipse2D.Double e2; //= new Ellipse2D.Double();
	
	shape_circle(Point mousePt,int depth){	
		this.x=mousePt.x;
		this.y=mousePt.y;
		this.width=200;
		this.height=150;
		this.depth=depth;
	    this.port_n.x = (x+(x+width))/2-5;
	    this.port_n.y = y-11; 
	    
	    this.port_s.x = (x+(x+width))/2-5;
	    this.port_s.y = y+height;

	    this.port_w.x = x-11;
	    this.port_w.y = (y+y+height)/2-9;

	    this.port_e.x = x+width;
	    this.port_e.y = (y+y+height)/2-9;
		e2 = new Ellipse2D.Double(x,y,width,height);
		

		
	}
	
	@Override
	public void paint(Graphics g) {  
		super.paint(g);
		update_port();
	    Graphics2D g2 = (Graphics2D)g.create();
	    g2.setColor(Color.BLUE);
	    g2.fillOval(x, y, width, height);
	    g2.setColor(Color.BLACK);
	    g2.drawOval(x, y, width, height);  
	    g2.setFont (myFont);
	    g2.drawString (name, x+1, y+(height/3*1)+30);
	    	    
	    if( isSelected ) {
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
	
	@Override
	public void select(int x, int y){
		if(e2.contains(x,y)) {
			 isSelected=true; 
		}else {
			this.isSelected();
		}
	}  
	
	@Override
	public void move(int x, int y) {  
	    if(isSelected) {  
	        this.x += x;  
	        this.y += y;    
	        this.e2.x=this.x;
	        this.e2.y=this.y;        	        
	    }  
	}  	

}
