package o;

import android.os.Handler;
import android.os.HandlerThread;
import com.snaptube.util.ProductionEnv;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes3.dex */
public class xu {
    public Handler b;
    public HandlerThread c;
    public final Map a = new ConcurrentHashMap();
    public volatile int d = 0;

    /* loaded from: classes3.dex */
    public class a implements Runnable {
        public final /* synthetic */ b a;

        public a(b bVar) {
            this.a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            long currentTimeMillis = System.currentTimeMillis();
            this.a.a(xu.this.a);
            if (ProductionEnv.isLoggable()) {
                long currentTimeMillis2 = System.currentTimeMillis();
                ProductionEnv.d("AsyncResourceLoader", "load resource: " + this.a + ", duration: " + (currentTimeMillis2 - currentTimeMillis));
            }
        }
    }

    /* loaded from: classes3.dex */
    public interface b {
        void a(Map map);
    }

    /* loaded from: classes3.dex */
    public interface c {
        Object get();
    }

    public void b(b bVar) {
        if (bVar == null) {
            return;
        }
        if (this.d == 0) {
            e();
        }
        if (this.d == 1) {
            this.b.post(new a(bVar));
        }
        if (this.d == 2) {
            ProductionEnv.d("AsyncResourceLoader", "load failed: loader is stopped!!");
        }
    }

    public Object c(Object obj, c cVar) {
        return d(obj, cVar, false);
    }

    public Object d(Object obj, c cVar, boolean z) {
        Object obj2;
        if (z) {
            obj2 = this.a.remove(obj);
        } else {
            obj2 = this.a.get(obj);
        }
        if (obj2 == null) {
            if (cVar != null) {
                ProductionEnv.d("AsyncResourceLoader", "getPreloadResource failed, turn loader, key = " + obj);
                obj2 = cVar.get();
            }
            j16.a().e(obj.toString());
        } else {
            ProductionEnv.d("AsyncResourceLoader", "getPreloadResource success: " + obj2);
        }
        return obj2;
    }

    public final void e() {
        synchronized (this) {
            try {
                if (this.d == 0) {
                    HandlerThread handlerThread = new HandlerThread("AsyncResourceLoader");
                    this.c = handlerThread;
                    handlerThread.start();
                    this.b = new Handler(this.c.getLooper());
                    this.d = 1;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void f() {
        int i = this.d;
        this.d = 2;
        this.a.clear();
        if (i == 1) {
            this.c.quitSafely();
            ProductionEnv.d("AsyncResourceLoader", "release");
        }
    }
}
