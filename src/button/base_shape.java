package button;
import java.awt.Graphics;
import java.awt.Point;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.Font;



public class base_shape extends Rectangle {
	protected Point mousePt;
	protected boolean isSelected = false;
	protected String name = new String() ;

	protected int depth;

	connection_port port_s = new connection_port(0,0);
	connection_port port_e = new connection_port(0,0);
	connection_port port_w = new connection_port(0,0);
	connection_port port_n = new connection_port(0,0);
	Font myFont = new Font ("Courier New", 1, 20);
	
	base_shape(){
	}
	
	public void paint(Graphics g) {  
	    Graphics2D g2 = (Graphics2D)g.create();	  
	}  
	
	public boolean isSelected() {
		return this.isSelected;
	}
	
	public void set_isSelected(boolean mode) {
		this.isSelected = mode ;
	}
	
	public void unisSelected(){  
		this.isSelected = false;  
	}

	public void range_selection(int select_start_x, int select_start_y, int select_end_x, int select_end_y) {
		if(select_start_x <= this.x && (this.x+width) <= select_end_x) {
			if(select_start_y <= this.y && (this.y+height)  <= select_end_y) {
				this.isSelected = true;		
			}
		}
		if(select_end_x <= this.x && (this.x+width) <= select_start_x) {
			if(select_end_y <= this.y && (this.y+height)  <= select_start_y) {
				this.isSelected = true;
			}
		}
		if(select_end_x <= this.x && (this.x+width) <= select_start_x) {
			if(select_start_y <= this.y && (this.y+height)  <= select_end_y) {
				this.isSelected = true;
			}
		}
		if(select_start_x <= this.x && (this.x+width) <= select_end_x) {
			if(select_end_y <= this.y && (this.y+height)  <= select_start_y) {
				this.isSelected = true;
			}
		}		
	}

	public void select(int x, int y){
		if(this.contains(x,y)) {
			isSelected = true; 
		}else {
			this.unisSelected();			
		}
	}
	
	public base_shape object(int x, int y){
		if(this.contains(x,y)) {
			return this;
		}
		return null;
	}
	
	public void move(int x, int y) {  
	    if(isSelected) { 
	        this.x += x;  
	        this.y += y;  	  	        
	    }  
	}  
	
	public void set_name(String name) {
		this.name=name;
	}
	
	
}
