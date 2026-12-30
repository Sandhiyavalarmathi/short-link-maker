import java.util.Scanner;

public class Main {
    private static class UrlShortener implements Shortner {
        private final UrlStorage storage = new UrlStorage();
        private final Tracker generatedCount = new Tracker();
        private final Tracker totalAccessCount = new Tracker();

        @Override
        public String shorten(String url) {
            if (url == null || url.trim().isEmpty()) {
                throw new IllegalArgumentException("URL cannot be empty.");
            }

            generatedCount.increment();
            String code = "url" + generatedCount.getCount();
            storage.save(code, new Url(url.trim()));
            return code;
        }

        @Override
        public String getOriginalUrl(String code) throws Exception {
            if (code == null || code.trim().isEmpty()) {
                throw new Exception("Short code cannot be empty.");
            }

            Url url = storage.find(code.trim());
            if (url == null) {
                throw new Exception("No URL found for code: " + code);
            }

            storage.track(code.trim());
            totalAccessCount.increment();
            return url.getOriginalUrl();
        }

        public int getTotalAccessCount() {
            return totalAccessCount.getCount();
        }

        public int getAccessCount(String code) {
            return storage.getCount(code.trim());
        }
    }

    public static void main(String[] args) {
        UrlShortener shortener = new UrlShortener();

        try (Scanner sc = new Scanner(System.in)) {
            while (true) {
                System.out.println("\n1. Enter Long URL");
                System.out.println("2. Enter Short URL");
                System.out.println("3. Exit");
                System.out.print("Enter choice: ");

                if (!sc.hasNextInt()) {
                    System.out.println("Invalid choice. Enter 1, 2, or 3.");
                    sc.nextLine();
                    continue;
                }

                int choice = sc.nextInt();
                sc.nextLine();
                if (choice == 3) {
                    System.out.println("Goodbye!");
                    break;
                }

                try {
                    switch (choice) {
                        case 1:
                            System.out.print("Enter long URL: ");
                            String url = sc.nextLine();
                            String code = shortener.shorten(url);
                            System.out.println("Short Code: " + code);
                            break;
                        case 2:
                            System.out.print("Enter short code: ");
                            String shortCode = sc.nextLine();
                            System.out.println("Original URL: " +
                                    shortener.getOriginalUrl(shortCode));
                            System.out.println("Access Count for " +
                                    shortCode.trim() + ": " +
                                    shortener.getAccessCount(shortCode));
                            break;
                        default:
                            System.out.println("Invalid choice");
                    }
                } catch (Exception e) {
                    System.out.println("Error: " + e.getMessage());
                }

               
                System.out.println("Access Count: " +
                        shortener.getTotalAccessCount());
            }
        } catch (Exception e) {
            System.out.println("Input error: " + e.getMessage());
        }
    }
}

