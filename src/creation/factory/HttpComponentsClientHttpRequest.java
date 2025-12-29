package creation.factory;

public class HttpComponentsClientHttpRequest implements ClientHttpRequest {
    @Override
    public void execute() {
        System.out.println("Envoi via Apache HttpClient");
    }
}

