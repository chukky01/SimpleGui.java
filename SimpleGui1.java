//A simple GUI created in Java with just a button that doesn't do anything when clicked
//The button fills the entire window because no layout manager is specified
//The program runs until you close the window


import javax.swing.*;  // Imports all Swing components for building GUI (JFrame, JButton, etc.)

public class SimpleGui1 {  // Main class for the simple GUI application
    public static void main(String[] args) {  // Main method - program entry point
        
        // Create a new window frame (top-level container for the GUI)
        JFrame frame = new JFrame();
        
        // Create a new button component with the label "Click Me"
        JButton button = new JButton("Click Me");

        // Set the default close operation so program exits when window is closed
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Add the button to the frame's content pane (visible area)
        frame.getContentPane().add(button);

        // Set the frame size to 300x300 pixels (width x height)
        frame.setSize(300, 300);

        // Make the frame visible on screen (false by default)
        frame.setVisible(true);
    }  // End of main method
}  // End of SimpleGui1 class
