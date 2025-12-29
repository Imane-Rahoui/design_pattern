package creation.factory;

public class Main {
    public static void main(String[] args) {

        RestTemplate rest1 = new RestTemplate();

        rest1.get("http://example.com"); // Envoi via HttpURLConnection

        RestTemplate rest2 = new RestTemplate(new SimpleClientHttpRequestFactory());
        rest2.get("http://example.com"); // Envoi via HttpURLConnection

        RestTemplate rest3 = new RestTemplate(new HttpComponentsClientHttpRequestFactory());
        rest3.get("http://example.com"); // Envoi via Apache HttpClient
    }
}
