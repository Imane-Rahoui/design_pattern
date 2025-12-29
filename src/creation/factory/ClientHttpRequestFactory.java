package creation.factory;

public abstract class ClientHttpRequestFactory {
    //the factory
    public abstract ClientHttpRequest createRequest(String url, String method);
}
