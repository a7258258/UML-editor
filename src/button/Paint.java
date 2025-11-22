package button;
import java.awt.event.*;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.*;
import javax.swing.JPanel;
import java.awt.Point;
import java.util.ArrayList;
import java.awt.AlphaComposite;
import java.awt.Rectangle;

public class Paint extends JPanel{
	
	// Point st_mousePt;
	private String button_mode="";
	ArrayList<base_shape> shapes; 
	ArrayList<base_line> lines;
	ArrayList<group> groups;
	ArrayList<base_shape> select_shapes = new ArrayList<base_shape>();
	
	private Point st_mousePt = new Point();
	private Point ed_mousePt = new Point();
	boolean is_shape_select = false;
	boolean is_mouseReleased = false;
	boolean is_group_select = false;
	private int originalx ;
	private int originaly ;

	public Paint(){
		shapes = new ArrayList<base_shape>();
		lines  = new ArrayList<base_line>();	
		groups = new ArrayList<group>();
		
		this.addMouseListener(new MouseAdapter(){ 		
			@Override
			public void mousePressed(MouseEvent e) {
				st_mousePt = e.getPoint(); 
				is_mouseReleased=false;
				originalx = st_mousePt.x;
				originaly = st_mousePt.y;
				int start_x = st_mousePt.x;
				int start_y = st_mousePt.y;			
				switch(button_mode){					
					case "select":
					boolean selected = false;
					base_shape object = getObject(start_x,start_y);
					
					//�S���
					if(object==null) {										
						object_null();
						break;
					}
					
					
					//���
					is_shape_select = true;
					object.set_isSelected(true);
					for(base_shape S1: select_shapes) {//���w�g��L��
						if(S1 == object) {
							selected = true;
						}
					}
					
					if(selected == false) {//���S��L��
						for(base_shape S1: select_shapes) {
							S1.set_isSelected(false);
						}
						select_shapes.clear();
						select_shapes.add(object);
					}

			    	repaint();		    						  
					break;
					case "class":
						add_Rectangle(st_mousePt);
						break;
					case "use case":	
						add_Circle(st_mousePt);
						break;
					default:
						System.out.print("button_mode");
					}				
			}
			
			public void mouseReleased(MouseEvent e) {  
				Point end_mousePt = e.getPoint();
				is_mouseReleased = true;
				int start_x = st_mousePt.x;
				int start_y = st_mousePt.y;
				int end_x = end_mousePt.x;
				int end_y = end_mousePt.y;
				base_shape object_click = getObject(start_x, start_y);
				base_shape object_Released = getObject(end_x, end_y);
				System.out.println(start_x+" "+start_y+" "+end_x+" "+end_y);
				
				
				if(button_mode == "select") {
					if(object_Released == null) {
						range_select(start_x,start_y,end_x,end_y);
					}
				}

	            if(button_mode=="association" || button_mode=="generalization" || button_mode=="composition") {
	            	if(object_click!=null && object_Released!=null && (object_click!=object_Released)) {
	            		if(object_click instanceof group == false && object_Released instanceof group == false) {
	            			connection_port src_port,dest_port;
		            		src_port  = select_port(object_click, st_mousePt);
		            		dest_port = select_port(object_Released, end_mousePt);	            
		            		add_line(src_port,dest_port);
	            		}            		
	            	}
	            }
	            repaint();
	        }  			
		});		
		
		this.addMouseMotionListener(new MouseMotionAdapter() {    
	        @Override    
	        public void mouseDragged(MouseEvent e) {  
	        	Point mousePt = e.getPoint();
	        	ed_mousePt = e.getPoint();
	        	int start_x = st_mousePt.x;
				int start_y = st_mousePt.y; 
	        	int end_x = mousePt.x;
				int end_y = mousePt.y;	
				int dx,dy;
				dx = end_x - originalx;
				dy = end_y - originaly;
				originalx = mousePt.x;
				originaly = mousePt.y;
				base_shape object = getObject(start_x,start_y);
				
	        	if (button_mode == "select") {        		
	        		if(object==null) { //�e�u��	        			
	        			repaint();
	        		}
	        		
	        		for (base_shape S: select_shapes) {	
		                S.move(dx, dy);
		                System.out.println("select : "+S.isSelected);
		            }	  
	        		
		        }
	        	repaint();
	        }
		});   
	}

	public void add_Rectangle(Point mousePt) {
		shapes.add(new shape_Rectangle(mousePt,shapes.size()+1));
		repaint();
	}	
	
	public void add_Circle(Point mousePt) {
		shapes.add(new shape_circle(mousePt,shapes.size()+1));
		repaint();
	}
	
	public void add_line(connection_port src_port, connection_port dest_port) {
		
		if(button_mode=="association") {
			lines.add(new association_line(src_port, dest_port));
			repaint();
		}else if (button_mode=="generalization") {
			lines.add(new generalization_line(src_port, dest_port));
			repaint();
		}else if (button_mode=="composition") {
			lines.add(new composition_line(src_port, dest_port));
			repaint();
		}
		
	}
	
	public void add_group(base_shape object) {
		shapes.add(object);
	}
	
	public void set_Menu_mode(String mode) {
		System.out.println(mode);
		System.out.println(this.button_mode);
		int min_x = Integer.MAX_VALUE;
		int min_y = Integer.MAX_VALUE;
		int max_x = Integer.MIN_VALUE;
		int max_y = Integer.MIN_VALUE;
		
		if(mode == "Group") {
			
			int count = 0;	
			for(base_shape S: select_shapes) {
				count++;
				min_x = Math.min(min_x, S.x);
				min_y = Math.min(min_y, S.y);		
				max_x = Math.max(max_x, S.port_e.x);
				max_y = Math.max(max_y, S.port_s.y);
			}
			if(count>1) {
				base_shape gr = new group(min_x, min_y, max_x, max_y);
				for(base_shape S: select_shapes) {
					add_object_to_group(S, (group)gr);
					remove_object_from_shapes(S);
				}				
				add_group(gr);
			}
			repaint();
			
		}else if (mode == "unGroup") {
			
			if(select_shapes.size()==1) {
				base_shape object_click = getObject(st_mousePt.x, st_mousePt.y);
				if(object_click instanceof group) {
					ungroup((group)object_click);
				}
			}
			repaint();
			
		}else if (mode == "rename"){			
			if(select_shapes.size()==1) {
				base_shape object_click = getObject(st_mousePt.x, st_mousePt.y);
				JFrame jFrame = new JFrame();
		        String getMessage = JOptionPane.showInputDialog(jFrame, "Enter your message");
		        if (getMessage != null) {
			        JOptionPane.showMessageDialog(jFrame, "Your message: "+getMessage);
			        if(object_click instanceof group == false) {
				        object_click.set_name(getMessage);		
			        }    
		        }

			}		
		}
		repaint();
	}
	
	public void add_object_to_group(base_shape object, group group) {
		group.object_list.add(object);
	}
	
	public void ungroup(group group) {
		for(base_shape S: group.object_list) {
			shapes.add(S);
		}
		group.object_list.clear();
		shapes.remove(group);
	}
	
	public void remove_object_from_shapes(base_shape object) {
		for(base_shape S: select_shapes) {
			shapes.remove(S);
		}
		
	}
		
	public void select_mode(String mode) {
		button_mode=mode;
		System.out.println(button_mode);
	}
	
	@Override
    public void paintComponent(Graphics g) {
		super.paintComponent(g);
	
		int start_x = st_mousePt.x;
		int start_y = st_mousePt.y;
		int width = ed_mousePt.x-st_mousePt.x;
		int height = ed_mousePt.y-st_mousePt.y;
		Graphics2D g2 = (Graphics2D)g.create();
    	g2.setColor(Color.BLUE);
    	g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_ATOP, 0.3f));
    	
    	if(button_mode=="select" && is_shape_select == false && is_mouseReleased == false) {
    		System.out.println(is_object_null(start_x, start_y));
    		g2.fillRect(start_x, start_y, width, height);
    	}	
				
		for(base_shape S : shapes) {
			S.paint(g);
		}
		for(base_line L : lines) {
			L.paint(g);
		}		
					
    }
	
	public boolean is_object_null(int click_x, int click_y) {
		boolean result = false;
		if(getObject(click_x,click_y)==null) {
			result = true;
		}
		return result;
	}	
       
    public void object_null() {
    	for(base_shape S: shapes) {
    		S.isSelected = false;
    	}
    	select_shapes.clear();
    	is_shape_select = false;
    }
    
    public void range_select(int start_x, int start_y, int end_x, int end_y) {
    	for(base_shape S: shapes) {
    		S.range_selection(start_x, start_y, end_x, end_y);
    		if(S.isSelected()) {
    			select_shapes.add(S);
    		}
    	}
    }
    
    public base_shape getObject(int click_x, int click_y) {
    	for (int index=shapes.size()-1; index>=0; index--) {
    		if(shapes.get(index).object(click_x,click_y)!=null) {
    			return shapes.get(index);
    		}
    	}   	 
    	return null;
    }
    
    public connection_port select_port(base_shape object, Point mousePt){
    	int port_n_x = object.port_n.x;
    	int port_n_y = object.port_n.y;
		int port_n_total_Subtract=Math.abs(mousePt.x-port_n_x)+Math.abs(mousePt.y-port_n_y);
		
		int port_w_x = object.port_w.x;
		int port_w_y = object.port_w.y;
		int port_w_total_Subtract=Math.abs(mousePt.x-port_w_x)+Math.abs(mousePt.y-port_w_y);	
		
		int port_e_x =  object.port_e.x;
		int port_e_y =  object.port_e.y;
		int port_e_total_Subtract=Math.abs(mousePt.x-port_e_x)+Math.abs(mousePt.y-port_e_y);	
		
		int port_s_x =  object.port_s.x;
		int port_s_y =  object.port_s.y;
		int port_s_total_Subtract=Math.abs(mousePt.x-port_s_x)+Math.abs(mousePt.y-port_s_y);
		
		connection_port port =new connection_port(0,0);
		
		int min=port_n_total_Subtract;	
		port=object.port_n;
		
		if(port_w_total_Subtract < min) {
			min=port_w_total_Subtract;			
			port=object.port_w;
		}
		if(port_e_total_Subtract < min) {
			min=port_e_total_Subtract;
			port=object.port_e;
		}
		if(port_s_total_Subtract < min) {
			min=port_s_total_Subtract;
			port=object.port_s;
		}
		
		return port;
    }
 

}
