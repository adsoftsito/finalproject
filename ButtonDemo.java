import java.awt.*;

import javax.swing.*;

import java.awt.event.*;

public class ButtonDemo extends JApplet implements ActionListener

{

JButton b1,b2;
Label label;

public void init()

{

Container c=getContentPane();

c.setLayout(new FlowLayout(FlowLayout.CENTER));

b1=new JButton("yes");

b2=new JButton("no");
label = new Label("");

c.add(b1);

c.add(b2);
c.add(label);

b1.addActionListener(this);

b2.addActionListener(this);

}

public void actionPerformed(ActionEvent e)

{
        label.setText("Button clicked!"); // Update the label text when the button is clicked

showStatus(e.getActionCommand());

}

}


