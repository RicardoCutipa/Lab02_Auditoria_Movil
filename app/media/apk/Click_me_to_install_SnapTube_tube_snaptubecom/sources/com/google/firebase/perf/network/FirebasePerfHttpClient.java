package com.google.firebase.perf.network;

import androidx.annotation.Keep;
import com.google.firebase.perf.util.Timer;
import java.io.IOException;
import o.b98;
import o.gp3;
import o.q35;
import o.r35;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.ResponseHandler;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.protocol.HttpContext;
/* loaded from: classes2.dex */
public class FirebasePerfHttpClient {
    public static Object a(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, ResponseHandler responseHandler, Timer timer, b98 b98Var) {
        q35 c = q35.c(b98Var);
        try {
            c.F(httpHost.toURI() + httpRequest.getRequestLine().getUri()).n(httpRequest.getRequestLine().getMethod());
            Long a = r35.a(httpRequest);
            if (a != null) {
                c.s(a.longValue());
            }
            timer.i();
            c.z(timer.f());
            return httpClient.execute(httpHost, httpRequest, new gp3(responseHandler, timer, c));
        } catch (IOException e) {
            c.D(timer.c());
            r35.d(c);
            throw e;
        }
    }

    public static Object b(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, ResponseHandler responseHandler, HttpContext httpContext, Timer timer, b98 b98Var) {
        q35 c = q35.c(b98Var);
        try {
            c.F(httpHost.toURI() + httpRequest.getRequestLine().getUri()).n(httpRequest.getRequestLine().getMethod());
            Long a = r35.a(httpRequest);
            if (a != null) {
                c.s(a.longValue());
            }
            timer.i();
            c.z(timer.f());
            return httpClient.execute(httpHost, httpRequest, new gp3(responseHandler, timer, c), httpContext);
        } catch (IOException e) {
            c.D(timer.c());
            r35.d(c);
            throw e;
        }
    }

    public static Object c(HttpClient httpClient, HttpUriRequest httpUriRequest, ResponseHandler responseHandler, Timer timer, b98 b98Var) {
        q35 c = q35.c(b98Var);
        try {
            c.F(httpUriRequest.getURI().toString()).n(httpUriRequest.getMethod());
            Long a = r35.a(httpUriRequest);
            if (a != null) {
                c.s(a.longValue());
            }
            timer.i();
            c.z(timer.f());
            return httpClient.execute(httpUriRequest, new gp3(responseHandler, timer, c));
        } catch (IOException e) {
            c.D(timer.c());
            r35.d(c);
            throw e;
        }
    }

    public static Object d(HttpClient httpClient, HttpUriRequest httpUriRequest, ResponseHandler responseHandler, HttpContext httpContext, Timer timer, b98 b98Var) {
        q35 c = q35.c(b98Var);
        try {
            c.F(httpUriRequest.getURI().toString()).n(httpUriRequest.getMethod());
            Long a = r35.a(httpUriRequest);
            if (a != null) {
                c.s(a.longValue());
            }
            timer.i();
            c.z(timer.f());
            return httpClient.execute(httpUriRequest, new gp3(responseHandler, timer, c), httpContext);
        } catch (IOException e) {
            c.D(timer.c());
            r35.d(c);
            throw e;
        }
    }

    public static HttpResponse e(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, Timer timer, b98 b98Var) {
        q35 c = q35.c(b98Var);
        try {
            c.F(httpHost.toURI() + httpRequest.getRequestLine().getUri()).n(httpRequest.getRequestLine().getMethod());
            Long a = r35.a(httpRequest);
            if (a != null) {
                c.s(a.longValue());
            }
            timer.i();
            c.z(timer.f());
            HttpResponse execute = httpClient.execute(httpHost, httpRequest);
            c.D(timer.c());
            c.p(execute.getStatusLine().getStatusCode());
            Long a2 = r35.a(execute);
            if (a2 != null) {
                c.B(a2.longValue());
            }
            String b = r35.b(execute);
            if (b != null) {
                c.A(b);
            }
            c.b();
            return execute;
        } catch (IOException e) {
            c.D(timer.c());
            r35.d(c);
            throw e;
        }
    }

    @Keep
    public static HttpResponse execute(HttpClient httpClient, HttpUriRequest httpUriRequest) throws IOException {
        return g(httpClient, httpUriRequest, new Timer(), b98.k());
    }

    public static HttpResponse f(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, HttpContext httpContext, Timer timer, b98 b98Var) {
        q35 c = q35.c(b98Var);
        try {
            c.F(httpHost.toURI() + httpRequest.getRequestLine().getUri()).n(httpRequest.getRequestLine().getMethod());
            Long a = r35.a(httpRequest);
            if (a != null) {
                c.s(a.longValue());
            }
            timer.i();
            c.z(timer.f());
            HttpResponse execute = httpClient.execute(httpHost, httpRequest, httpContext);
            c.D(timer.c());
            c.p(execute.getStatusLine().getStatusCode());
            Long a2 = r35.a(execute);
            if (a2 != null) {
                c.B(a2.longValue());
            }
            String b = r35.b(execute);
            if (b != null) {
                c.A(b);
            }
            c.b();
            return execute;
        } catch (IOException e) {
            c.D(timer.c());
            r35.d(c);
            throw e;
        }
    }

    public static HttpResponse g(HttpClient httpClient, HttpUriRequest httpUriRequest, Timer timer, b98 b98Var) {
        q35 c = q35.c(b98Var);
        try {
            c.F(httpUriRequest.getURI().toString()).n(httpUriRequest.getMethod());
            Long a = r35.a(httpUriRequest);
            if (a != null) {
                c.s(a.longValue());
            }
            timer.i();
            c.z(timer.f());
            HttpResponse execute = httpClient.execute(httpUriRequest);
            c.D(timer.c());
            c.p(execute.getStatusLine().getStatusCode());
            Long a2 = r35.a(execute);
            if (a2 != null) {
                c.B(a2.longValue());
            }
            String b = r35.b(execute);
            if (b != null) {
                c.A(b);
            }
            c.b();
            return execute;
        } catch (IOException e) {
            c.D(timer.c());
            r35.d(c);
            throw e;
        }
    }

    public static HttpResponse h(HttpClient httpClient, HttpUriRequest httpUriRequest, HttpContext httpContext, Timer timer, b98 b98Var) {
        q35 c = q35.c(b98Var);
        try {
            c.F(httpUriRequest.getURI().toString()).n(httpUriRequest.getMethod());
            Long a = r35.a(httpUriRequest);
            if (a != null) {
                c.s(a.longValue());
            }
            timer.i();
            c.z(timer.f());
            HttpResponse execute = httpClient.execute(httpUriRequest, httpContext);
            c.D(timer.c());
            c.p(execute.getStatusLine().getStatusCode());
            Long a2 = r35.a(execute);
            if (a2 != null) {
                c.B(a2.longValue());
            }
            String b = r35.b(execute);
            if (b != null) {
                c.A(b);
            }
            c.b();
            return execute;
        } catch (IOException e) {
            c.D(timer.c());
            r35.d(c);
            throw e;
        }
    }

    @Keep
    public static HttpResponse execute(HttpClient httpClient, HttpUriRequest httpUriRequest, HttpContext httpContext) throws IOException {
        return h(httpClient, httpUriRequest, httpContext, new Timer(), b98.k());
    }

    @Keep
    public static <T> T execute(HttpClient httpClient, HttpUriRequest httpUriRequest, ResponseHandler<T> responseHandler) throws IOException {
        return (T) c(httpClient, httpUriRequest, responseHandler, new Timer(), b98.k());
    }

    @Keep
    public static <T> T execute(HttpClient httpClient, HttpUriRequest httpUriRequest, ResponseHandler<T> responseHandler, HttpContext httpContext) throws IOException {
        return (T) d(httpClient, httpUriRequest, responseHandler, httpContext, new Timer(), b98.k());
    }

    @Keep
    public static HttpResponse execute(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest) throws IOException {
        return e(httpClient, httpHost, httpRequest, new Timer(), b98.k());
    }

    @Keep
    public static HttpResponse execute(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, HttpContext httpContext) throws IOException {
        return f(httpClient, httpHost, httpRequest, httpContext, new Timer(), b98.k());
    }

    @Keep
    public static <T> T execute(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, ResponseHandler<? extends T> responseHandler) throws IOException {
        return (T) a(httpClient, httpHost, httpRequest, responseHandler, new Timer(), b98.k());
    }

    @Keep
    public static <T> T execute(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, ResponseHandler<? extends T> responseHandler, HttpContext httpContext) throws IOException {
        return (T) b(httpClient, httpHost, httpRequest, responseHandler, httpContext, new Timer(), b98.k());
    }
}
