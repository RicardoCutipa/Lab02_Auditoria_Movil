package o;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.snaptube.util.ProductionEnv;
import java.util.concurrent.ArrayBlockingQueue;
/* loaded from: classes3.dex */
public final class su {
    public LayoutInflater a;
    public Handler.Callback d = new a();
    public Handler b = new Handler(this.d);
    public d c = d.c();

    /* loaded from: classes3.dex */
    public class a implements Handler.Callback {
        public a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            c cVar = (c) message.obj;
            if (cVar.d == null) {
                long currentTimeMillis = System.currentTimeMillis();
                boolean z = false;
                try {
                    cVar.d = su.this.a.inflate(cVar.c, cVar.b, false);
                } catch (Throwable th) {
                    ProductionEnv.printStacktrace(th);
                }
                StringBuilder sb = new StringBuilder();
                sb.append("reinflate in UI thread：");
                sb.append(d.d(cVar));
                sb.append(", result: ");
                if (cVar.d != null) {
                    z = true;
                }
                sb.append(z);
                sb.append(", duration: ");
                sb.append(System.currentTimeMillis() - currentTimeMillis);
                ProductionEnv.d("AsyncLayoutInflater", sb.toString());
            }
            cVar.e.a(cVar.d, cVar.c, cVar.b);
            su.this.c.f(cVar);
            return true;
        }
    }

    /* loaded from: classes3.dex */
    public static class b extends LayoutInflater {
        public static final String[] a = {"android.widget.", "android.webkit.", "android.app."};

        public b(Context context) {
            super(context);
        }

        @Override // android.view.LayoutInflater
        public LayoutInflater cloneInContext(Context context) {
            return new b(context);
        }

        @Override // android.view.LayoutInflater
        public View onCreateView(String str, AttributeSet attributeSet) {
            View createView;
            for (String str2 : a) {
                try {
                    createView = createView(str, str2, attributeSet);
                } catch (ClassNotFoundException unused) {
                }
                if (createView != null) {
                    return createView;
                }
            }
            return super.onCreateView(str, attributeSet);
        }
    }

    /* loaded from: classes3.dex */
    public static class c {
        public su a;
        public ViewGroup b;
        public int c;
        public View d;
        public tu e;
    }

    /* loaded from: classes3.dex */
    public static class d extends Thread {
        public static final d c;
        public ArrayBlockingQueue a = new ArrayBlockingQueue(10);
        public k06 b = new k06(10);

        static {
            d dVar = new d();
            c = dVar;
            dVar.start();
        }

        public static d c() {
            return c;
        }

        public static String d(c cVar) {
            View view = cVar.d;
            if (view != null) {
                return bk6.c(view.getContext(), cVar.c);
            }
            return String.valueOf(cVar.c);
        }

        public void b(c cVar) {
            try {
                this.a.put(cVar);
            } catch (InterruptedException e) {
                throw new RuntimeException("Failed to enqueue async inflate request", e);
            }
        }

        public c e() {
            c cVar = (c) this.b.a();
            if (cVar == null) {
                return new c();
            }
            return cVar;
        }

        public void f(c cVar) {
            cVar.e = null;
            cVar.a = null;
            cVar.b = null;
            cVar.c = 0;
            cVar.d = null;
            this.b.b(cVar);
        }

        public void g() {
            try {
                c cVar = (c) this.a.take();
                try {
                    long currentTimeMillis = System.currentTimeMillis();
                    cVar.d = cVar.a.a.inflate(cVar.c, cVar.b, false);
                    ProductionEnv.d("AsyncLayoutInflater", "async inflate：" + d(cVar) + ", duration: " + (System.currentTimeMillis() - currentTimeMillis));
                } catch (RuntimeException e) {
                    ProductionEnv.w("AsyncLayoutInflater", "Failed to inflate resource in the background! Retrying on the UI res:" + d(cVar) + " thread", e);
                }
                Message.obtain(cVar.a.b, 0, cVar).sendToTarget();
            } catch (InterruptedException e2) {
                ProductionEnv.w("AsyncLayoutInflater", e2);
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (true) {
                g();
            }
        }
    }

    public su(Context context) {
        this.a = new b(context);
    }

    public void a(int i, ViewGroup viewGroup, tu tuVar) {
        if (tuVar != null) {
            c e = this.c.e();
            e.a = this;
            e.c = i;
            e.b = viewGroup;
            e.e = tuVar;
            this.c.b(e);
            return;
        }
        throw new NullPointerException("callback argument may not be null!");
    }
}
