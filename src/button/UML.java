package button;
import javax.swing.*;
import java.awt.*;

public class UML {
   public static void main(String[] args) {
      createWindow();
   
   }

   private static void createWindow() {    
      JFrame frame = new JFrame("UML");
      GridBagLayout gridBagLayout = new GridBagLayout();	//宣告 GridBagLayout
      frame.setLayout(gridBagLayout);	//設定佈局方式為 GridBagLayout	
      frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      frame.setSize(1200, 750);           
      new addComponentsToPane(frame);
      frame.setVisible(true);
   }

  
  
}