package finalP;

import java.util.Random;

//import javax.swing.*;

public class alaki {
    
    static Board b = new Board(9, 5); //board size
    static int[][] grid = new int[9][5]; //grid array for save color numbers(index)
    static Coordinate c;	// C FOR CLICK
    static int colorIndex = 1;  // color numbers(index) start at number one  (used in changeColor) method
    static String[] colors = {"empty","yellow", "blue", "cyan", "green", "pink", "white", "red", "orange"}; //use empty to start from 1 
    //                                    1        2       3        4        5      6        7      8
    static int[] randomColor = new int[4];	//random array to find random color index

    public static void main(String[] args) {
    	randomColor();
        	

        for(int i = 0 ; i<grid.length;i++){		//place black peg for submit buttons (temporary)
            b.putPeg("Black", i,4);
        }

        boolean gameWon = false;

        for (int currentRow = 0; currentRow < 9; currentRow++) {
            
        	while (true) {
        		c = b.getClick();
                
        		if (c.getRow() == currentRow && c.getCol() < 4) {
        			changeColor();
        		}

                // Check if row is full
                if(c.getCol() == 4 && (grid[currentRow][0] < 1 || grid[currentRow][1] < 1 || grid[currentRow][2] < 1 || grid[currentRow][3] < 1)) {
                	b.displayMessage("Your row must be full");
                	continue;
                }

                // Check if submit button is clicked
                if (c.getCol() == 4 && grid[currentRow][0] > 0 && grid[currentRow][1] > 0 && grid[currentRow][2] > 0 && grid[currentRow][3] > 0) {
                	
                    int correctPosition = 0;
                    int correctColorWrongPosition = 0;
                    boolean[] colorUsedInRandom = new boolean[4];
                    boolean[] colorUsedInRow = new boolean[4];
                    
                    // Check for correct positions
                    for (int i = 0; i < 4; i++) {
                        if (grid[currentRow][i] == randomColor[i]) {
                            correctPosition++;
                            colorUsedInRandom[i] = true;
                            colorUsedInRow[i] = true;
                        }
                    }
                    
                    // Check for correct colors in the wrong positions
                    for (int i = 0; i < 4; i++) {
                        if (!colorUsedInRow[i]) {     // To don't show correct positions as wrong positions 
                            for (int j = 0; j < 4; j++) {
                                if (!colorUsedInRandom[j] && grid[currentRow][i] == randomColor[j]) {
                                    correctColorWrongPosition++;
                                    colorUsedInRandom[j] = true; // Mark color as used in the random array
                                    break;
                                }
                            }
                        }
                    }

                    if (correctPosition == 4) {
                        b.displayMessage("You won!");
                        gameWon = true;
                        break;
                    } else {
                        b.displayMessage(correctPosition + " colors are correct and in the right position. " + 
                                         correctColorWrongPosition + " colors are correct but in the wrong position.");
                    }
                    
                    break;
                }
            }

            if (gameWon) {
                break;
            }
        }

        if (!gameWon) {
            StringBuilder colorsString = new StringBuilder("You lose! The correct colors were: ");
            for (int color : randomColor) {
                colorsString.append(colors[color]).append(", ");
            }
            b.displayMessage(colorsString.toString());
        }
    }

//-------------------------------------------------------------------------------------------------------------
    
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
        
        b.displayMessage("You clicked at: (" + c.getRow() + "," + c.getCol() + ") " + "Color is: " + color);
    
        colorIndex++;
        if (colorIndex == colors.length) {
            colorIndex = 1;     // Reset to the first color
        }
    }

    public static void randomColor() {
    	Random random = new Random();
    	
    	for (int i = 0; i < 4; i++) {               // Generates a number between 1 and 8 (inclusive)
            randomColor[i] = random.nextInt(8) + 1; // save into randomColor array
        }
        for (int i = 0; i < randomColor.length; i++) { //print array (temporary)
            System.out.print(randomColor[i] + " ");
        }
    }
}
