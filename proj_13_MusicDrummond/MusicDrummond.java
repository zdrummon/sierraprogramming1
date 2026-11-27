package proj_13_MusicDrummond;

/*
  Name: Zachary Drummond
  Description: 14 methods of a music playlist analyzer, including searching for songs and artists, calculating average ratings, and displaying the playlist in various formats.
  Self-grade: Easy A, this is flawless and has no mistakes
  I did not write this with AI, nor did I cheat or plagiarise it. Signed, Zachary Drummond
*/

import java.util.*;

public class MusicDrummond {
   
    public static final int TOTAL_SONGS = 10;
    public static final String[] SONG_NAMES = {
        "Everlong",
        "Teardrop",
        "Digital Bath",
        "Roads",
        "Myth",
        "The Rip",
        "When the Sun Hits",
        "Sextape",
        "Dagger",
        "Svefn-g-englar"
    };
   public static final String[] SONG_ARTISTS = {
        "Foo Fighters",
        "Massive Attack",
        "Deftones",
        "Portishead",
        "Beach House",
        "Portishead",
        "Slowdive",
        "Deftones",
        "Slowdive",
        "Sigur Ros"
    };
    public static final int[] SONG_SECONDS = {199, 202, 232, 193, 200, 223, 143, 283, 212, 450}; 
    public static final int[] SONG_RATINGS = {3, 4, 3, 3, 1, 3, 5, 3, 4, 1};

    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);
        
        String[] userSongs = new String[TOTAL_SONGS];
        String[] userArtists = new String[TOTAL_SONGS];
        int[] userDurations = new int[TOTAL_SONGS];
        int[]  userRatings = new int[TOTAL_SONGS];
        double averageScore = 0;
        int totalDuration = 0;
        int highestRating = 0;
        int longestIndex = 0;
        int option;
        boolean running = true;

        initializeArrays(userSongs, userArtists, userDurations, userRatings);
        
        while (running) {

            displayMenu();

            System.out.print("Choose an option: ");

            if (userInput.hasNextInt()) {
                option = userInput.nextInt();
                userInput.nextLine();

                switch (option) {
                    case 0:
                        System.out.println("Exiting playlist analyzer.");
                        running = false;
                        break;
                    case 1:
                        displayPlaylist(userSongs, userArtists, userDurations, userRatings);
                        break;
                    case 2:
                        averageScore = averageRating(userRatings);
                        System.out.printf("Average rating: %.2f%n", averageScore);
                        break;
                    case 3:
                        totalDuration = totalDuration(userDurations);
                        System.out.println("Total playlist duration: "
                                + totalDuration / 60 + ":"
                                + String.format("%02d", totalDuration % 60));
                        break;
                    case 4:
                        longestIndex = longestSongIndex(userDurations);
                        displayLongestSong(
                                userSongs, userArtists, userDurations, userRatings, longestIndex
                        );  break;
                    case 5:
                        highestRating = highestRating(userRatings);
                        displayHighestRated(
                                userSongs, userArtists, userDurations, userRatings,
                                highestRating
                        );  break;
                    case 6:
                        averageScore = averageRating(userRatings);
                        displayRatingCounts(userRatings, averageScore);
                        break;
                    case 7:
                        displayReverse(userSongs, userArtists, userDurations, userRatings);
                        break;
                    case 8:
                        System.out.print("Enter a song title to search: ");
                        String target = userInput.nextLine().trim();
                        if (target.isEmpty()) {
                            System.out.println("Song title cannot be empty.");
                        } else {
                            int index = searchSong(userSongs, target);
                            
                            if (index != -1) {
                                System.out.println("\nSong found:");
                                displaySong(
                                        userSongs, userArtists, userDurations, userRatings, index
                                );
                            } else {
                                System.out.println(
                                        "Song not found in the playlist."
                                );
                            }
                        }   break;
                    case 9:
                        System.out.print("Enter an artist name: ");
                        String artist = userInput.nextLine().trim();
                        if (artist.isEmpty()) {
                            System.out.println("Artist name cannot be empty.");
                        } else {
                            displaySongsByArtist(
                                    userSongs, userArtists, userDurations, userRatings, artist
                            );
                        }   break;
                    default:
                        System.out.println("Invalid option. Choose 0-9.");
                        break;
                }
            }
            else {
                System.out.println("Invalid input. Please enter a number.");
                userInput.nextLine();
            }

            System.out.println("\n****************************************");
        }

        userInput.close();

    }

    // Initialize the four arrays
    public static void initializeArrays(
        String[] songs,
        String[] artists,
        int[] durations,
        int[] ratings
    ) {
        for (int i = 0; i < TOTAL_SONGS; i++) {
            songs[i] = SONG_NAMES[i];
            artists[i] = SONG_ARTISTS[i];
            durations[i] = SONG_SECONDS[i];
            ratings[i] = SONG_RATINGS[i];
        }
    }

    // Display the entire playlist
    public static void displayPlaylist(
        String[] songs,
        String[] artists,
        int[] durations,
        int[] ratings
    ) {
        System.out.println("\nMusic Playlist\n");

        for (int i = 0; i < songs.length; i++) {
            System.out.println((i + 1) + ". " + songs[i]);
            System.out.println("   Artist: " + artists[i]);
            System.out.println("   Duration: "
                + durations[i] / 60 + ":"
                + String.format("%02d", durations[i] % 60));
            System.out.println("   Rating: " + ratings[i]);
            System.out.println();
        }
    }

    // Display the menu
    public static void displayMenu() {
        System.out.println("\nSelect an option:");
        System.out.println("1. Display all the songs.");
        System.out.println("2. Display average rating.");
        System.out.println("3. Calculate total duration.");
        System.out.println("4. Display longest song.");
        System.out.println("5. Display highest rating songs.");
        System.out.println("6. Display songs above and below average.");
        System.out.println("7. Display songs in reverse order.");
        System.out.println("8. Search for a song.");
        System.out.println("9. Search for songs by an artist.");
        System.out.println("0. Exit.");
    }

    // Calculate average rating
    public static double averageRating(int[] ratings) {
        int sum = 0;

        for (int i = 0; i < ratings.length; i++) {
            sum += ratings[i];
        }

        return (double) sum / ratings.length;
    }

    // Calculate total duration
    public static int totalDuration(int[] durations) {
        int sum = 0;

        for (int i = 0; i < durations.length; i++) {
            sum += durations[i];
        }

        return sum;
    }

    // Find the index of the longest song
    public static int longestSongIndex(int[] durations) {
        int longestIndex = 0;

        for (int i = 1; i < durations.length; i++) {
            if (durations[i] > durations[longestIndex]) {
                longestIndex = i;
            }
        }

        return longestIndex;
    }

    // Find the highest rating
    public static int highestRating(int[] ratings) {
        int highest = ratings[0];

        for (int i = 1; i < ratings.length; i++) {
            if (ratings[i] > highest) {
                highest = ratings[i];
            }
        }

        return highest;
    }

    // Search for a song
    public static int searchSong(String[] songs, String target) {
        for (int i = 0; i < songs.length; i++) {
            if (songs[i].equalsIgnoreCase(target)) {
                return i;
            }
        }

        return -1;
    }

    // Display all songs by an artist
    public static void displaySongsByArtist(
        String[] songs,
        String[] artists,
        int[] durations,
        int[] ratings,
        String targetArtist
    ) {
        boolean found = false;

        System.out.println("\nSongs by " + targetArtist + ":");

        for (int i = 0; i < artists.length; i++) {
            if (artists[i].equalsIgnoreCase(targetArtist)) {
                displaySong(songs, artists, durations, ratings, i);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No songs by that artist were found.");
        }
    }

    // Display playlist in reverse order
    public static void displayReverse(
        String[] songs,
        String[] artists,
        int[] durations,
        int[] ratings
    ) {
        System.out.println("\nPlaylist in reverse order:\n");

        for (int i = songs.length - 1; i >= 0; i--) {
            displaySong(songs, artists, durations, ratings, i);
        }
    }

    // Count songs above and below average
    public static void displayRatingCounts(
        int[] ratings,
        double average
    ) {
        int above = 0;
        int below = 0;

        for (int i = 0; i < ratings.length; i++) {
            if (ratings[i] > average) {
                above++;
            }
            else if (ratings[i] < average) {
                below++;
            }
        }

        System.out.printf("Average Rating is: %.3f%n", average);
        System.out.println("Songs rated above average: " + above);
        System.out.println("Songs rated below average: " + below);
    }

    // Display all highest-rated songs
    public static void displayHighestRated(
        String[] songs,
        String[] artists,
        int[] durations,
        int[] ratings,
        int highest
    ) {
        System.out.println("\nHighest-rated song(s):\n");

        for (int i = 0; i < ratings.length; i++) {
            if (ratings[i] == highest) {
                displaySong(songs, artists, durations, ratings, i);
            }
        }
    }

    // Find and display the longest song
    public static void displayLongestSong(
        String[] songs,
        String[] artists,
        int[] durations,
        int[] ratings,
        int index
    ) {
        System.out.println("\nLongest song:\n");
        displaySong(songs, artists, durations, ratings, index);
    }

    // Method 14: Display information for a specific song
    public static void displaySong(
        String[] songs,
        String[] artists,
        int[] durations,
        int[] ratings,
        int index
    ) {
        System.out.println("Title: " + songs[index]);
        System.out.println("Artist: " + artists[index]);
        System.out.println("Duration: "
            + durations[index] / 60 + ":"
            + String.format("%02d", durations[index] % 60));
        System.out.println("Rating: " + ratings[index]);
        System.out.println();
    }
    
}
