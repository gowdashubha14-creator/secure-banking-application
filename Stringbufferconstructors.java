import javax.swing.JOptionPane;

public class Stringbufferconstructors {

    public static void main(String[] args) {

        StringBuffer buffer1 = new StringBuffer();
        StringBuffer buffer2 = new StringBuffer(10);
        StringBuffer buffer3 = new StringBuffer("Hello, World!");

        String output = "buffer1 = \"" + buffer1.toString() + "\"" +
                        "\nbuffer2 = \"" + buffer2.toString() + "\"" +
                        "\nbuffer3 = \"" + buffer3.toString() + "\"";

        JOptionPane.showMessageDialog(null, output,
                "StringBuffer Constructors",
                JOptionPane.INFORMATION_MESSAGE);

        System.exit(0);
    }
}
// end class