package creation.factory;

public class RestTemplate {
    private ClientHttpRequestFactory requestFactory;

    public RestTemplate(ClientHttpRequestFactory factory) {
        this.requestFactory = factory;
    }

    public RestTemplate() {
        this.requestFactory = createDefaultRequestFactory();
    }

    protected ClientHttpRequestFactory createDefaultRequestFactory() {
        return new SimpleClientHttpRequestFactory();
    }

    public void get(String url) {
        ClientHttpRequest request = requestFactory.createRequest(url, "GET");
        request.execute();
    }

    public void post(String url) {
        ClientHttpRequest request = requestFactory.createRequest(url, "POST");
        request.execute();
    }
}
