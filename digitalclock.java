import java.awt.Color;
import java.awt.Font;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import javax.swing.*;

public class digitalclock extends JFrame {

    JLabel l1,l2;
    SimpleDateFormat d2,d3;
    digitalclock(String s1) {
        super(s1);
        
    }
    digitalclock(){        
    }
    
    void setcomponents(){
        l1 = new JLabel();
        l2= new JLabel();
        Font f1 = new Font("Verdana" , Font.BOLD,40);
        l1.setFont(f1);

        Color c1 = Color.RED;
        Color c2 = c1.brighter();
        l1.setBackground(Color.BLACK);
        l1.setForeground(c2);
        l1.setOpaque(true);

       l2.setFont(new Font("Verdana",Font.BOLD,40));
       l2.setBackground(Color.BLACK);
       l2.setForeground(c2);
       l2.setOpaque(true);

        l1.setBounds(50, 50, 300, 150);
        l2.setBounds(50, 300, 300, 100);
        add(l1);
       add(l2);

         d2 = new SimpleDateFormat("hh:mm:ss a");
         d3 = new SimpleDateFormat("EEEE");
        String time = d2.format(Calendar.getInstance().getTime());
        l1.setText(time);

        String day = d3.format(Calendar.getInstance().getTime());
        l2.setText(day);

        while (true) {

            time = d2.format(Calendar.getInstance().getTime());
            l1.setText(time);

            day = d3.format(Calendar.getInstance().getTime());
            l2.setText(day);

            try {
                Thread.sleep(1000);
            } catch (Exception e) {

            }
        }

    }
    
    //  public void  settime(){
        // String time;
        // while (true) {
            
        
        //   time = d2.format(Calendar.getInstance().getTime());
        //   l1.setText(time);
        //   try{
        //     Thread.sleep(1000);
        //   }
        //   catch(Exception e){

        //   }
        // }
    //  }
    
    public static void main(String[] args) {
        digitalclock d1 = new digitalclock("Digital Clock");
        d1.setVisible(true);
        d1.setSize(400,400);
        d1.setLayout(null);
        d1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

       
        d1.setcomponents();
        
      

    }
}
