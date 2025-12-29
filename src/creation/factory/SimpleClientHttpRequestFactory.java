package creation.factory;

public class SimpleClientHttpRequestFactory extends ClientHttpRequestFactory {
    @Override
    public ClientHttpRequest createRequest(String url, String method) {
        return new SimpleClientHttpRequest();
    }
}
