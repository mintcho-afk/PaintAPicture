/*
 * Filename: Painting.java
 *
 * Lead Author(s): 
 * Jackson Ramos
 *
 * Other contributors:
 * Tasha Frankie
 * 
 * References:
 * Guzdial, M. J., & Ericson, B. (2007). Introduction to computing and
 * programming with Java: A multimedia approach. New York: Prentice Hall.
 * 
 * Date: 9/14/2023
 *
 * Responsibilities of class:
 * 
 * Time spent (write the number of hours/minutes you worked on writing this
 * code): 
 */

public class Painting
{
    //The line below is magic, you don't have to understand it (yet)
    public static void main(String[] args)
    {
        // Picture p = new Picture(100, 100);
        // p.explore();
        // p.createSolid(224,255,255);
        // p.explore();
        Picture p = new Picture(FileChooser.pickAFile());
        p.explore();
        p.createPattern(152,251,152);
        p.explore();
        //Put all your commands to open two pictures using FileChooser
        //and call each method and show each result of calling the methods.
        //Then REMOVE THIS COMMENT.
    }
}
