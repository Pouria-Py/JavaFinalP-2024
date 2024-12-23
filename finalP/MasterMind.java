package finalP;

import java.util.Random;
import javax.swing.*;

public class MasterMind {

    static Board b = new Board(9, 5); //board size
    static int[][] grid = new int[9][5]; //grid array for save color numbers(index)
    static Coordinate c;	// C FOR CLICK
    static int colorIndex = 1;  // color numbers(index) start at number one  (used in changeColor) method
    static String[] colors = {"empty","yellow", "blue", "cyan", "green", "pink", "white", "red", "orange"}; //use empty to start from 1 
    //---------------------------------- 1 ------ 2 ----- 3 ------ 4 ------ 5 ----- 6 ------ 7 ----- 8 -------------
    static int[] randomColor = new int[4];	//random array to find random color index


    //////////////////////////////////////////////// MAIN METHOD ///////////////////////////////////////////////////
    public static void main(String[] args) {
    	
    	String tutorialMessage = 
                "<html>" +
                "<h2 style='color: #4CAF50;'>What is Mastermind?</h2>" +
                "<p style='font-size: 16px;'>Mastermind is a classic puzzle game where your goal is to guess a secret sequence of colors.</p>" +
                "<p style='font-size: 16px;'>The secret sequence consists of 4 colors, and you will have 9 attempts to guess it correctly.</p>" +
                
                "<h3 style='color: #FF5722;'>How to Play:</h3>" +
                "<p style='font-size: 14px;'>1. You will be given a board with 9 rows and 4 columns. Each row represents one guess.</p>" +
                "<p style='font-size: 14px;'>2. The first 4 columns in each row are for your color guesses. The last column is for the 'Submit' button.</p>" +
                "<p style='font-size: 14px;'>3. You can click on any of the 4 color slots in the row to choose a color. The color will change as you click.</p>" +
                "<p style='font-size: 14px;'>4. Once you have selected the 4 colors for your guess, click the 'Submit' button to submit your guess.</p>" +
                
                "<h3 style='color: #FF5722;'>Feedback after submitting a guess:</h3>" +
                "<p style='font-size: 14px;'>1. After each guess, you will receive feedback in two parts:</p>" +
                "<ul style='font-size: 14px;'>" +
                "<li>The first number tells you how many colors are in the correct position (right color, right spot).</li>" +
                "<li>The second number tells you how many colors are correct, but in the wrong position (right color, wrong spot).</li>" +
                "</ul>" +
                
                "<h3 style='color: #FF5722;'>For example:</h3>" +
                "<p style='font-size: 14px;'>If your guess is: <span style='color: red;'>Red</span>, <span style='color: green;'>Green</span>, <span style='color: blue;'>Blue</span>, <span style='color: #a8a427;'>Yellow</span>, and the secret code is: <span style='color: red;'>Red</span>, <span style='color: blue;'>Blue</span>, <span style='color: green;'>Green</span>, <span style='color: #a8a427;'>Yellow</span>,</p>" +
                "<p style='font-size: 14px;'>you may receive feedback like: '2 correct in place, 2 correct color but wrong position'.</p>" +
                
                "<h3 style='color: #4CAF50;'>Good luck!</h3>" +
                "<p style='font-size: 14px;'>Use the feedback to improve your guesses!<br>Press OK to start the game.</p>" +
                "</html>";
            
            // Show the combined tutorial message in one JOptionPane dialog box with HTML formatting
            JOptionPane.showMessageDialog(null, tutorialMessage, "Mastermind Game - Tutorial", JOptionPane.INFORMATION_MESSAGE);
        randomColor();

        for(int i = 0 ; i<grid.length;i++){		//place black peg for submit buttons (temporary)
            b.putPeg("Black", i,4);
        }

        for (int currentRow = 0; currentRow < 9; currentRow++) {

            while (true) {
                c = b.getClick();

                if (c.getRow() == currentRow && c.getCol() < 4) {
                    changeColor();
                }
                //checking if row is full or not
                if((c.getCol()==4 && c.getRow()== currentRow )&&(grid[currentRow][0] < 1 || grid[currentRow][1] < 1 || grid[currentRow][2] < 1 || grid[currentRow][3] < 1)){
                    b.displayMessage("Your row must be full");

                    JOptionPane.showMessageDialog(null, "Your row must be full", "Warning", JOptionPane.WARNING_MESSAGE);
                    continue;
                }
                if((c.getCol()==4 && c.getRow()!= currentRow )&&(grid[currentRow][0] >=0 || grid[currentRow][1] >=0 || grid[currentRow][2] >=0 || grid[currentRow][3] >=0)){
                	b.displayMessage("You can't submit another row your currect row is: "+(currentRow+1));
                    String messageCantSubmit = "You can't submit another row your currect row is: "+(currentRow+1);
                    JOptionPane.showMessageDialog(null, messageCantSubmit, "Warning", JOptionPane.WARNING_MESSAGE);
                    continue;
                }

                //checking if row is full or not
                if ((c.getCol()==4 && c.getRow()== currentRow )&& grid[currentRow][0] > 0 && grid[currentRow][1] > 0 && grid[currentRow][2] > 0 && grid[currentRow][3] > 0) {
                    // Check the number of correct colors in the correct place and wrong place
                    int correctInPlace = checkRow(currentRow);
                    int correctButWrong = correctButWrong(currentRow);

                    b.displayMessage("You got " + correctInPlace + " correct in the correct place and " + correctButWrong + " correct but in the wrong place.");

                    // You Won message
                    if (correctInPlace == 4) {
                        b.displayMessage("You Won!");
                        JOptionPane.showMessageDialog(null, "You Won!", "Congratulations", JOptionPane.INFORMATION_MESSAGE);
                        System.exit(0); // Exit game if all colors are correct
                 
                    }
                    if(currentRow!=8){
                        resultTable(correctInPlace,correctButWrong);
                    }
                    
                    break; // Move to the next row
                }
            }
        }

        // You Lost message
        String message = "<html><div style='font-size: 36px;'><b>You Lost!</b><br>The secret colors were: " + getColorString(randomColor) + "</div></html>";
        JOptionPane.showMessageDialog(null, message, "Game Over", JOptionPane.WARNING_MESSAGE);
        System.exit(0);
    }

    /////////////////////////////////////////// SHOW ANSWER WHEN LOOSING GAME ////////////////////////////////////////////
    public static String getColorString(int[] colorsArray) {
        String colorString = "";
        for (int i = 0; i < colorsArray.length; i++) {
            colorString += colors[colorsArray[i]] + " ";
        }
        return colorString.trim();
    }
    /////////////////////////////////////////// COLOR CHANGE METHOD ///////////////////////////////////////////////////
    public static void changeColor() {

        String color = colors[colorIndex];

        b.putPeg(color, c.getRow(), c.getCol());

        grid[c.getRow()][c.getCol()] = colorIndex;	//save the color number in grid array

        for (int i = 0; i < 9; i++) {				//print debug grid in console
            for (int j = 0; j < 5; j++) {
                System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();

        b.displayMessage("You clicked at: (" + (c.getRow()+1) + "," + (c.getCol()+1) + ") " + "Color is: " + color);

        colorIndex++;
        if (colorIndex == colors.length) {
            colorIndex = 1;     // Reset to the first color
        }
    }

    ////////////////////////////////////////////RANDOM COLOR METHOD //////////////////////////////////////////////
    public static void randomColor(){

        Random random = new Random();

        for (int i = 0; i < 4; i++) {
            randomColor[i] = random.nextInt(8) + 1; // Generates a number between 1 and 8 (inclusive)
        }

        for (int i = 0; i < randomColor.length; i++) {
            System.out.print(randomColor[i]+" ");        // (temporary) print number colors for debug
        }

        System.out.println();
        System.out.println("Random colors are: ");

        for(int j = 0 ; j<randomColor.length ; j++){    // (temporary) print name of the colors for debug
            int randomIndex = randomColor[j];

            System.out.print(colors[randomIndex]+" ");
        }
        System.out.println();

    }
    ////////////////////////////////////////////// CHECKING MATCH WITH ROW ///////////////////////////////////////////////////
	
	public static int checkRow(int row){
		int count=0;
		for(int col = 0 ; col<4 ; col++){
			if(randomColor[col]==grid[row][col]){
				count++;
			}
			
		}
		return count;
		

	}
	/////////////////////////////////////////////////CHECKING CORRECT COLOR BUT WRONG PLACE//////////////////////////////////////////////////
	
	public static int correctButWrong(int row){
		
	    int count = 0;
	    boolean[] usedInGuess = new boolean[4];  // Tracks if a color in the guess has already been matched to a color in the correct position
	    boolean[] usedInRandom = new boolean[4]; // tracks if a color in the random sequence has already been matched
	    
	    //cheack for correct colour in the correct position
	    for (int i = 0; i < 4; i++) {
	        if (randomColor[i] == grid[row][i]) {
	            usedInGuess[i] = true;   // mark this the guess is used
	            usedInRandom[i] = true;  // mark this the random is used
	        }
	    }

	    //cheack for correct color but in the wrong position
	    for (int i = 0; i < 4; i++) {
	        if (!usedInGuess[i]) { // only consider positions that weren't already matched
	            for (int j = 0; j < 4; j++) {
	                if (!usedInRandom[j] && grid[row][i] == randomColor[j]) {
	                    count++;
	                    usedInRandom[j] = true;  // mark this random color as used
	                    break; 
	                }
	            }
	        }
	    }

	    return count;
	}
    /////////////////////////////////////////////SHOW TABLE//////////////////////////////////////////////////////
	public static void resultTable(int checkRow, int correctButWrong) {
        //---------------show the table here-----------------//
        String tableMessage = 
            "<html>" +
            "<table border='1' style='border-collapse: collapse; width: 100%; text-align: center; font-size: 20px; padding: 15px;'>" +
            "<tr>" +
            "<th>Correct Color & Position</th>" +
            "<th>Correct Color (Wrong Position)</th>" +
            "</tr>";
    
        for (int i = 0; i < 9; i++) {
            tableMessage += "<tr>" +
                "<td>" + checkRow(i) + "</td>" +
                "<td>" + correctButWrong(i) + "</td>" +
                "</tr>";
        }
    
        tableMessage += "</table>" +
            "</html>";
    
        JOptionPane.showMessageDialog(null, tableMessage, "Feedback Table", JOptionPane.INFORMATION_MESSAGE);
    }
}