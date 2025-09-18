// Import libraries needed for playing audio files and reading user input
import javax.sound.sampled.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        // Set the path to the music file we want to play
        String FilePath = "src/unpacked.co.za - acapella One Direction - Night Changes بدون موسيقى (64 KBps).wav";
        File file = new File(FilePath);

        // Try to open the audio file and create a scanner for user input
        try (Scanner scanner = new Scanner(System.in);
             AudioInputStream audioStream = AudioSystem.getAudioInputStream(file)){

            // Create a clip object to control the music playback
            Clip clip = AudioSystem.getClip();
            // Load the audio file into the clip
            clip.open(audioStream);

            // Keep asking user for commands until they choose to quit
            String response = "";
            while(!response.equals("Q")){
                // Show the user what options they have
                System.out.println("P = Play");
                System.out.println("S = Stop");
                System.out.println("R = Reset");
                System.out.println("Q = Quit");
                System.out.print("Enter your choice : ");

                // Read what the user typed and convert to uppercase
                response = scanner.next().toUpperCase();

                // Do different things based on what the user chose
                switch (response){
                    case "P" -> clip.start();  // Start playing the music
                    case "S" -> clip.stop();   // Stop the music
                    case "R" -> clip.setMicrosecondPosition(0);  // Go back to the beginning
                    case "Q" ->clip.close();   // Close the music player

                    default -> System.out.println("Invalid choice !");  // Tell user they made a mistake
                }
            }

        }
        // Handle different types of errors that might happen
        catch (FileNotFoundException e){
            System.out.println("could't locate file");  // File doesn't exist
        }
        catch (UnsupportedAudioFileException e){
            System.out.println("Audio file not supported");  // File format not supported
        }
        catch (LineUnavailableException e){
            System.out.println("Unable to access audio ressource");  // Can't use audio system
        }
        catch (IOException e){
            System.out.println("Something went wrong");  // Other file reading problems
        }
        finally {
            System.out.println("Bye!");  // Always say goodbye when program ends
        }
    }
}
