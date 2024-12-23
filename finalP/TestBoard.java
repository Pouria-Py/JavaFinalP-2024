package finalP;

import javax.swing.JOptionPane;

public class TestBoard {
    public static void main(String[] args) {

        /*JOptionPane.INFORMATION_MESSAGE (info icon, usually "i" in a circle).
        JOptionPane.ERROR_MESSAGE (error icon, typically a red cross).
        JOptionPane.QUESTION_MESSAGE (question mark icon).
        JOptionPane.PLAIN_MESSAGE (no icon, just the message).
         */
        
         JOptionPane.showMessageDialog(null, "Wlcome to my app", "board", JOptionPane.PLAIN_MESSAGE);

        
        Board b = new Board(7, 5);
        String[] colors = {"yellow", "blue", "cyan", "dark green", "pink", "white", "red", "orange"};

        int colorIndex = 0;

        while (true) {
            Coordinate a = b.getClick();

            String c = colors[colorIndex];

            b.putPeg(c, a.getRow(), a.getCol());

            b.displayMessage("You clicked at: (" + a.getRow() + "," + a.getCol() + ") " +"color is: "+c);
            
        
            colorIndex++;
            if (colorIndex == colors.length) {
                colorIndex = 0;
            }
        }
    }
}