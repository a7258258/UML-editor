package button;
import java.awt.Graphics;
import java.awt.Point;
import java.awt.Graphics2D;
import java.awt.Color;
import java.awt.Rectangle;
import java.util.ArrayList;

public class group extends base_shape {
	protected ArrayList<base_shape> object_list = new ArrayList<base_shape>();
	
	group(int min_x, int min_y, int max_x, int max_y){
		this.x = min_x;
		this.y = min_y;
		this.width = max_x-min_x;
		this.height = max_y-min_y;		
	}

	@Override
	public void paint(Graphics g) {  
		super.paint(g);
		update_port();
		paint_object_list(g);
	    Graphics2D g2 = (Graphics2D)g.create();
	    g2.setColor(Color.BLACK);
	    g2.drawRect(x, y, width, height); 
	}  	
	
	public void update_port() {
	    this.port_s.x = (x+(x+width))/2-5;
	    this.port_s.y = y+height;
	    
	    this.port_e.x = x+width;
	    this.port_e.y = (y+y+height)/2-9;
	}
	
	public void paint_object_list(Graphics g) {
		for(base_shape S: object_list) {
			S.isSelected=false;
			S.paint(g);
		}
	}
	
	@Override
	public void move(int x, int y) {  
	    if(isSelected) { 
	        this.x += x;
	        this.y += y;
	        update_object_list(x,y);
	    }  
	}
	
	public void update_object_list(int x, int y) {
		for(base_shape S: object_list) {
			S.isSelected = true;
			S.move(x,y);
			S.isSelected = false;
		}		
	}
	
}
