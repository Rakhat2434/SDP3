public class Main {
    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        MusicApp app = new MusicApp();

        System.out.println("Choose a device to play music:");
        System.out.println("1 — Modern MP3 player");
        System.out.println("2 — Old cassette player");

        int choice = scanner.nextInt();
        scanner.nextLine();

        ModernPlayer player;

        if (choice == 1) {
            player = () -> System.out.println("Playing music in MP3 format...");
        } else if (choice == 2) {
            System.out.println("Enter cassette name:");
            String cassetteName = scanner.nextLine();
            CassettePlayer oldPlayer = new OldCassettePlayer();
            player = new CassetteToMp3Adapter(oldPlayer, cassetteName);
        } else {
            System.out.println("Invalid choice. Using default MP3 player.");
            player = () -> System.out.println("Playing music in MP3 format...");
        }

        app.play(player);
        scanner.close();
        demonstrateAdapter();
    }

    private static void demonstrateAdapter() {
        System.out.println("\n Demonstration ");
        MusicApp app = new MusicApp();


        ModernPlayer mp3Player = () -> System.out.println("Playing music in MP3 format...");
        app.play(mp3Player);

        CassettePlayer oldPlayer = new OldCassettePlayer();
        ModernPlayer adapter = new CassetteToMp3Adapter(oldPlayer, "Classic Rock Collection");
        app.play(adapter);
    }
}