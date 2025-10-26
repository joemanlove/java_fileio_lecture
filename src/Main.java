import java.io.*;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        System.out.println("File IO!");

        // generate a random book
        String book = generateRandomBook();

        // write our random book to a file
        writeBook(book);

        // read our file and print the contents in the console
        readBook();

        System.out.println("Program end.");

    }

    /**
     * Reads the contents of a text file called "book.txt" and prints it into the console
     */
    public static void readBook(){
        // read from a file using a bufferedReader and a try-with-resources
        try (BufferedReader reader = new BufferedReader(new FileReader("book.txt"))){
            String line = reader.readLine();
            while (line != null){
                System.out.println(line);
                line = reader.readLine();
            }
        } catch (IOException exception){
            // something more serious ought to happen with this
            exception.printStackTrace();
            // stops success message from printing in the case of an exception
            return;
        }
        System.out.println("Success! The book was read from a file!");
    }


    /**
     * Writes a string to a text file called "book.txt"
     *
     * @param contents the content to be written into the text file
     */
    public static void writeBook(String contents){
        // write to a file using a bufferedWriter and a try-with-resources
        // WARNING THIS WILL OVERWRITE A FILE WITHOUT ASKING
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("book.txt"))){
            writer.write(contents);
        } catch (IOException exception){
            // something more serious ought to happen with this
            exception.printStackTrace();
            // stops success message from printing in the case of an exception
            return;
        }
        System.out.println("Success! The book was written to a file!");
    }

    /**
     * Generate a random book like the Library of Babel using the 26 letters of the alphabet, comma, period, and space.
     * The traditional arguments are 80 characters per line and 16400 lines.
     *
     * @param charactersPerLine the number of characters in a line
     * @param linesPerBook the number of lines in a book
     * @return a sting of the book with line breaks
     * @throws IllegalArgumentException if either argument isn't strictly positive
     */
    public static String generateRandomBook(int charactersPerLine, int linesPerBook){
        if (charactersPerLine <= 0){
            throw new IllegalArgumentException("Number of characters per line must be strictly positive.");
        }
        if (linesPerBook <= 0){
            throw new IllegalArgumentException("Number of lines in the book must be strictly positive.");
        }

        Random random = new Random();
        String possibleCharacters = "abcdefghijklmnopqrstuvwxyz,. ";

        // uses a StringBuilder instead of a String for vastly improved speed with large amounts of text
        int estimatedSize = (charactersPerLine + 1) * linesPerBook;
        StringBuilder book = new StringBuilder(estimatedSize);

        // for the number of lines in the book
        for (int lineNumber = 0; lineNumber < linesPerBook; lineNumber++){
            // for each character on the line
            for (int characterNumber = 0; characterNumber < charactersPerLine; characterNumber++){
                // pick a random number
                int randomIndex = random.nextInt(possibleCharacters.length());
                // get the character associated to that number in the possible characters and add it to the stringbuilder
                book.append(possibleCharacters.charAt(randomIndex));
            }
            // add a return to the end of the line
            book.append("\n");
        }

        // turn the StringBuilder into a String and return it
        return book.toString();
    }

    /**
     * Generates a random book of 16400 lines with 80 characters per line
     * @return a String of the book
     */
    public static String generateRandomBook(){
        int charactersPerLine = 80;
        int linesPerBook = 16400;
        return generateRandomBook( charactersPerLine, linesPerBook);
    }


}