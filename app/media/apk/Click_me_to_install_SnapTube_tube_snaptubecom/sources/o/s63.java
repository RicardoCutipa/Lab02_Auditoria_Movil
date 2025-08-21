package o;

import com.google.firebase.perf.network.FirebasePerfHttpClient;
import java.net.URI;
import org.apache.http.Header;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.RedirectHandler;
import org.apache.http.client.ResponseHandler;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.conn.ClientConnectionManager;
import org.apache.http.impl.client.AbstractHttpClient;
import org.apache.http.params.HttpParams;
import org.apache.http.protocol.HttpContext;
/* loaded from: classes4.dex */
public abstract class s63 implements HttpClient {
    public HttpClient a;

    /* loaded from: classes4.dex */
    public class a implements RedirectHandler {
        public a() {
        }

        public URI getLocationURI(HttpResponse httpResponse, HttpContext httpContext) {
            Header[] headers;
            if (httpResponse.containsHeader("Location") && (headers = httpResponse.getHeaders("Location")) != null && headers.length > 0) {
                return URI.create(headers[0].getValue());
            }
            return null;
        }

        public boolean isRedirectRequested(HttpResponse httpResponse, HttpContext httpContext) {
            int statusCode = httpResponse.getStatusLine().getStatusCode();
            if (statusCode != 302 && statusCode != 301 && statusCode != 303) {
                return false;
            }
            return true;
        }
    }

    public s63(HttpClient httpClient) {
        b(httpClient);
    }

    public final HttpHost a(HttpUriRequest httpUriRequest) {
        URI uri = httpUriRequest.getURI();
        if (uri.isAbsolute()) {
            return new HttpHost(uri.getHost(), uri.getPort(), uri.getScheme());
        }
        return null;
    }

    public void b(HttpClient httpClient) {
        this.a = httpClient;
        if (httpClient instanceof AbstractHttpClient) {
            ((AbstractHttpClient) httpClient).setRedirectHandler(new a());
        }
    }

    public HttpResponse execute(HttpUriRequest httpUriRequest) {
        return FirebasePerfHttpClient.execute(this, httpUriRequest, (HttpContext) null);
    }

    public ClientConnectionManager getConnectionManager() {
        return this.a.getConnectionManager();
    }

    public HttpParams getParams() {
        return this.a.getParams();
    }

    public HttpResponse execute(HttpUriRequest httpUriRequest, HttpContext httpContext) {
        if (httpUriRequest != null) {
            return FirebasePerfHttpClient.execute((HttpClient) this, a(httpUriRequest), (HttpRequest) httpUriRequest, httpContext);
        }
        throw new IllegalArgumentException("Request must not be null.");
    }

    public HttpResponse execute(HttpHost httpHost, HttpRequest httpRequest) {
        return FirebasePerfHttpClient.execute(this, httpHost, httpRequest, (HttpContext) null);
    }

    public HttpResponse execute(HttpHost httpHost, HttpRequest httpRequest, HttpContext httpContext) {
        return FirebasePerfHttpClient.execute(this.a, httpHost, httpRequest, httpContext);
    }

    public Object execute(HttpUriRequest httpUriRequest, ResponseHandler responseHandler) {
        return FirebasePerfHttpClient.execute(this, httpUriRequest, responseHandler, (HttpContext) null);
    }

    public Object execute(HttpUriRequest httpUriRequest, ResponseHandler responseHandler, HttpContext httpContext) {
        return FirebasePerfHttpClient.execute(this, a(httpUriRequest), httpUriRequest, responseHandler, httpContext);
    }

    public Object execute(HttpHost httpHost, HttpRequest httpRequest, ResponseHandler responseHandler) {
        return FirebasePerfHttpClient.execute(this, httpHost, httpRequest, responseHandler, null);
    }

    public Object execute(HttpHost httpHost, HttpRequest httpRequest, ResponseHandler responseHandler, HttpContext httpContext) {
        return FirebasePerfHttpClient.execute(this.a, httpHost, httpRequest, responseHandler, httpContext);
    }
}
