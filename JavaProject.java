
    import javax.swing.*;
    import java.awt.event.*;
    import java.awt.*;
    import java.io.File;
    import javax.swing.filechooser.FileNameExtensionFilter;
    import java.util.*;

     class LoginFrame extends JFrame
     {
         JButton b1 , b2;
         JLabel l1;
         Vector v;
    
         public LoginFrame(Vector v)
         {
             super("LOGIN PAGE");
             setSize(800 , 550);
             setResizable(false);
             setLocation(200 , 50); 
             setLayout(null);
             setDefaultCloseOperation(EXIT_ON_CLOSE);
               
               this.v = v;
             b1 = new JButton("COLLEGE LOGIN");
             b1.setBounds(200, 400 , 190 , 50);
             add(b1);                            

             b2 = new JButton("STUDENT LOGIN");
             b2.setBounds(410, 400 , 190 , 50);
             add(b2);                            

             l1 = new JLabel();
             l1.setBounds(80, 70 , 700 , 300);    
             ImageIcon rawIcon = new ImageIcon("15.jpg");
              Image scaledImg = rawIcon.getImage().getScaledInstance(700, 300, Image.SCALE_SMOOTH);
              l1.setIcon(new ImageIcon(scaledImg));
             add(l1);            

             b1.addActionListener( new ActionListener()
             {
                   public void actionPerformed(ActionEvent e)
                   {      
                              LoginFrame.this.setVisible(false);
                               new Frame2(LoginFrame.this.v , LoginFrame.this);            
                   }
             });
 
             b2.addActionListener( new ActionListener()
             {
                   public void actionPerformed(ActionEvent e)
                   {      
                                  LoginFrame.this.setVisible(false);
                                  new Frame3(LoginFrame.this.v, LoginFrame.this);            
                   }
             });

              setVisible(true); 
         }
   }

   class Student
   {
         String fname, lname, ename , edate;
         ImageIcon image;
         int eid;

         public Student()
         {} 
         public Student(String fname , String lname , String ename , String edate , ImageIcon image, int eid)
         {
                this.fname = fname;
                this.lname = lname;
                this.image = image;
                this.eid = eid;
                this.ename = ename;
                this.edate = edate;   
         }

         public boolean equals(Object o)
         {
                 if(o instanceof Student)
                 {
                      Student obj = (Student)o;

                       if(eid == obj.eid)
                       {
                             return  true;
                       }
                       else
                       {
                              return false;
                       }
                 }  
                 else
                 {
                      return false;
                 }   
        }          
 
        public int hashCode()
        {
              return eid;
        }              

         public String toString()
         {
              return fname+" "+lname+" "+eid;
         }
   }

   class Frame2 extends JFrame
   {
         Vector v;
          LoginFrame lf;  
         JLabel l1,l2,l3,l4,l5,l6,l7;
         JTextField t1,t2,t3,t4;
         ButtonGroup bg1;
         JRadioButton rb1 , rb2;
         JButton b1, b2, b3;
   
         public Frame2(Vector v , LoginFrame lf)
         {
             super("COLLEGE");
             setSize(700 , 500);
             setResizable(false);
             setLocation(200 , 50); 
             setLayout(null);
             setDefaultCloseOperation(EXIT_ON_CLOSE);

                   this.v = v;
                   this.lf = lf;

         v.add(new Student("AAA" ,"AAA","Event1", "25 Oct 2017",new ImageIcon("2.jpeg"),1234));
         v.add(new Student("BBB","BBB","Event2","26 Oct 2017",new ImageIcon("2.jpeg") ,2456));
         v.add(new Student("CCC","CCC","Event3","27 Oct 2017",new ImageIcon("2.jpeg"),3423));

              l1 = new JLabel("Enter First Name : ");
              l1.setBounds(80 , 50 , 150 , 30);
              add(l1); 

              t1 = new JTextField();
              t1.setBounds(230 , 50 , 200 , 30);
              add(t1); 

              l2 = new JLabel("Enter Last Name : ");
              l2.setBounds(80 , 100 , 150 , 30);
              add(l2); 

              t2 = new JTextField();
              t2.setBounds(230 , 100 , 200 , 30);
              add(t2); 

             rb1 = new JRadioButton("MALE",true);
             rb2 = new JRadioButton("FEMALE");

             bg1 = new ButtonGroup();
             bg1.add(rb1);
             bg1.add(rb2);
              
             l3 = new JLabel("Select Gender : ");
             l3.setBounds(80,150,150,30);
             add(l3); 

             rb1.setBounds(230 , 150 , 80 , 30);
             rb2.setBounds(330 , 150 , 80 , 30);

             add(rb1);
             add(rb2);

              l4 = new JLabel("Event Name : ");
              l4.setBounds(80 , 190 , 150 , 30);
              add(l4); 

              t3 = new JTextField();
              t3.setBounds(230 , 190 , 200 , 30);
              add(t3); 

              l5 = new JLabel("Event Date : ");
              l5.setBounds(80 , 230 , 150 , 30);
              add(l5); 

              l7 = new JLabel("Unique Participant No :  ");
              l7.setBounds(80 , 280 , 250 , 30);
              add(l7); 

              b2 = new JButton("SUBMIT DETAILS");
              b2.setBounds(100 , 330 , 150, 30);
              add(b2);

              b3 = new JButton("BACK");
              b3.setBounds(270 , 330 , 150, 30);
              add(b3);

              t4 = new JTextField();
              t4.setBounds(230 , 230 , 200 , 30);
              add(t4); 

              l6 = new JLabel(); 
              l6.setBounds(450 , 30 , 180, 180);
              add(l6); 

              b1 = new JButton("UPLOAD PHOTO");
              b1.setBounds(470 , 230 , 150, 30);
              add(b1);
                
       b3.addActionListener(new ActionListener()
       {
             public void actionPerformed(ActionEvent ae)
             {
                    Frame2.this.setVisible(false);
                    Frame2.this.lf.setVisible(true);
             }
     });

       b2.addActionListener(new ActionListener()
       {
             public void actionPerformed(ActionEvent ae)
             {
                     if(t1.getText().equals("") || t2.getText().equals("") || t3.getText().equals("") || t4.getText().equals(""))   
                     {
        JOptionPane.showMessageDialog(Frame2.this,"Please Enter Details","MESSAGE",JOptionPane.PLAIN_MESSAGE); 
                             return;
                     } 

                          boolean flag;
                    do
                    {
                             flag = false;
                             Random r = new Random();
                             int n = r.nextInt(9999);

                                Student s;
 s=new Student(t1.getText(),t2.getText(),t3.getText(),t4.getText(),((ImageIcon)l6.getIcon()),n);                                
                              if(Frame2.this.v.contains(s))
                              {
                                   flag = true;
                              }
                              else
                              {
                                             Frame2.this.v.add(s);
                                    l7.setText(" Unique Participant No :  "+n);
                             }
                   }while(flag);   
             }
       });  

     b1.addActionListener(new ActionListener()
     {
        public void actionPerformed(ActionEvent e)
        {
          JFileChooser file = new JFileChooser();
          file.setCurrentDirectory(new File(System.getProperty("user.home")));
         
     FileNameExtensionFilter filter = new FileNameExtensionFilter("*.Images", "jpg","gif","png","jpg");
    
          file.addChoosableFileFilter(filter);
          int result = file.showSaveDialog(null);
    
      if(result == JFileChooser.APPROVE_OPTION)
      {
              File selectedFile = file.getSelectedFile();
              String path = selectedFile.getAbsolutePath();
              l6.setIcon(ResizeImage(path));
      }
      else if(result == JFileChooser.CANCEL_OPTION)
      {
              System.out.println("No File Select");
      }
        }
    });
                setVisible(true);
         } 

    public ImageIcon ResizeImage(String ImagePath)
    {
        ImageIcon MyImage = new ImageIcon(ImagePath);
        Image img = MyImage.getImage();
        Image newImg = img.getScaledInstance(l6.getWidth(), l6.getHeight(), Image.SCALE_SMOOTH);
        ImageIcon image = new ImageIcon(newImg);
        return image;
    }
   }

   class Frame3 extends JFrame 
   {
           LoginFrame lf; 
          JLabel l1 , l2, l3;
          JTextField t1;
          JButton b1 , b2;
          Vector v;     
         public Frame3(Vector v, LoginFrame lf)
         {
             super("STUDENT");
             setSize(600 , 500);
             setResizable(false);
             setLocation(200 , 70); 
             setLayout(null);
             setDefaultCloseOperation(EXIT_ON_CLOSE);

                  this.v = v;
                  this.lf = lf;
            l1 = new JLabel("Enter Unique Participant ID : ");
            l1.setBounds(30 , 20 , 180 , 30);
             add(l1);

            t1 = new JTextField();
            t1.setBounds(230 , 20 , 150 , 30);
             add(t1);

             b1 = new JButton("CHECK");
             b1.setBounds(150 , 350 , 100, 30);
             add(b1);
 
             b2 = new JButton("BACK");
             b2.setBounds(270 , 350 , 100, 30);
             add(b2);

            l2 = new JLabel();
            l2.setBounds(130 , 30 , 300 , 300);
            add(l2);

            l3 = new JLabel();
            l3.setBounds(110, 300 , 200 , 30);
            add(l3);  

       b2.addActionListener(new ActionListener()
       {
             public void actionPerformed(ActionEvent ae)
             {
                     Frame3.this.setVisible(false);  
                     Frame3.this.lf.setVisible(true);
             }
      });
             
       b1.addActionListener(new ActionListener()
       {
             public void actionPerformed(ActionEvent ae)
             {
                     if(t1.getText().equals(""))   
                     {
        JOptionPane.showMessageDialog(Frame3.this,"Please Enter ID","MESSAGE",JOptionPane.PLAIN_MESSAGE); 
                             return;
                     } 
                 
                      int n = Integer.parseInt(t1.getText());
                      Student s = new Student(null, null ,null, null, null , n);          
        
                       if(Frame3.this.v.contains(s))
                       {
                           Enumeration e = Frame3.this.v.elements();

                              while(e.hasMoreElements())
                              {
                                     Object o = e.nextElement();
                                      Student s2 = (Student)o;
                                     if(o.equals(s))
                                     {
                                            l2.setIcon(s2.image);
                                            l3.setText(o.toString());                                           
                                     }
                              }            
                       }
                      else
                      {
        JOptionPane.showMessageDialog(Frame3.this,"RECORD NOT FOUND","MESSAGE",JOptionPane.PLAIN_MESSAGE);
                      } 
             }
     });  
                     setVisible(true); 
         }
   }
     
   public class JavaProject
   {
       public static void main(String [] args)
       {
             Vector v = new Vector();
              new LoginFrame(v);
       }
   }  

