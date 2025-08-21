package o;

import android.os.Handler;
import android.os.Looper;
import com.google.firebase.perf.network.FirebasePerfHttpClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.apache.http.HttpHost;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.conn.params.ConnRouteParams;
/* loaded from: classes4.dex */
public class kc1 {
    public static final Handler f = new Handler(Looper.getMainLooper());
    public HttpClient a;
    public final ExecutorService b;
    public final ReentrantReadWriteLock c;
    public boolean d;
    public HttpHost e;

    /* loaded from: classes4.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            kc1.this.c.readLock().lock();
            if (kc1.this.a != null) {
                try {
                    kc1.this.a.getConnectionManager().shutdown();
                } catch (Exception unused) {
                }
                kc1.this.c.readLock().unlock();
                kc1.this.c.writeLock().lock();
                kc1.this.a = null;
                kc1.this.c.writeLock().unlock();
                return;
            }
            kc1.this.c.readLock().unlock();
        }
    }

    public kc1() {
        this(q18.f);
    }

    public Object d(dk dkVar) {
        if (this.d) {
            HttpUriRequest a2 = dkVar.a();
            if (a2 != null) {
                try {
                    return dkVar.b(e(a2));
                } catch (Exception e) {
                    throw new ExecutionException(e);
                }
            }
            throw new ExecutionException(new IllegalStateException("Request cannot be null, some error happens."));
        }
        throw new ExecutionException(new IllegalStateException("The client has been shut down."));
    }

    public HttpResponse e(HttpUriRequest httpUriRequest) {
        this.c.readLock().lock();
        if (this.a == null) {
            this.c.readLock().unlock();
            this.c.writeLock().lock();
            if (this.a == null) {
                ap5 ap5Var = new ap5();
                this.a = ap5Var;
                ConnRouteParams.setDefaultProxy(ap5Var.getParams(), this.e);
            }
            this.c.readLock().lock();
            this.c.writeLock().unlock();
        }
        try {
            try {
                HttpResponse execute = FirebasePerfHttpClient.execute(this.a, httpUriRequest);
                this.c.readLock().unlock();
                return execute;
            }
        } catch (IOException e) {
            httpUriRequest.abort();
            throw new ExecutionException(e);
        } catch (Throwable th) {
            httpUriRequest.abort();
            throw new ExecutionException(th);
        }
    }

    public void f(HttpHost httpHost) {
        this.e = httpHost;
        this.c.readLock().lock();
        HttpClient httpClient = this.a;
        if (httpClient != null) {
            ConnRouteParams.setDefaultProxy(httpClient.getParams(), this.e);
        }
        this.c.readLock().unlock();
    }

    public void g() {
        this.d = false;
        this.b.execute(new a());
    }

    public void h() {
        this.d = true;
    }

    public kc1(ExecutorService executorService) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.c = reentrantReadWriteLock;
        this.d = true;
        this.e = null;
        this.b = executorService;
        reentrantReadWriteLock.writeLock().lock();
        ap5 ap5Var = new ap5();
        this.a = ap5Var;
        ConnRouteParams.setDefaultProxy(ap5Var.getParams(), this.e);
        reentrantReadWriteLock.writeLock().unlock();
    }
}
