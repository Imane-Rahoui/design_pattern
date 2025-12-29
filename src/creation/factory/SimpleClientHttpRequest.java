package creation.factory;

public class SimpleClientHttpRequest implements ClientHttpRequest {
    @Override
    public void execute() {
        System.out.println("Envoi via HttpURLConnection");
    }
}
