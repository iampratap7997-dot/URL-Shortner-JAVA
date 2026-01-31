package urlShortening;
import java.util.HashMap;
import java.util.Scanner;

public class hashMapUrlShortening {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the URL : ");
        String longUrl = sc.nextLine();

        String shortCode = "randomurl" ;
        HashMap<String, String> urlMap = new HashMap<>();
        urlMap.put(shortCode,longUrl);

        System.out.println("Short URL Created! ");
        System.out.println(shortCode+" -> "+urlMap.get(shortCode));

        sc.close();
    }
}
