package creation.factory;


public class HttpComponentsClientHttpRequestFactory extends ClientHttpRequestFactory {
    @Override
    public ClientHttpRequest createRequest(String url, String method) {
        return new HttpComponentsClientHttpRequest();
    }
}
