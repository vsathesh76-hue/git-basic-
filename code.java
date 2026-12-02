import java.awt.*;
public class sample extends Frame {
    sample()
    {
        Button b = new Button("clik me");
        Button b1 = new Button("clik me");
        Label m = new Label();
        add(b);
        add(b1);
        setLayout(new FlowLayout());
        setSize(300,300);
        setVisible(true);
        setTitle("simple app");
        Component add = add(m);
    }
public static void main(String[] arg)
{
           new sample();
}
}
