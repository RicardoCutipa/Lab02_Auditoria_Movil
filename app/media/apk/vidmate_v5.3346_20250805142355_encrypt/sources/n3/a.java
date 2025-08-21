package n3;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import g3.c;
import java.io.File;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Iterator;
/* compiled from: AbstractRequest.java */
/* loaded from: classes.dex */
public abstract class a<D> {

    /* renamed from: i  reason: collision with root package name */
    public static final HandlerC0042a f3204i = new HandlerC0042a(Looper.getMainLooper());

    /* renamed from: j  reason: collision with root package name */
    public static Handler f3205j;

    /* renamed from: b  reason: collision with root package name */
    public f<D> f3207b;

    /* renamed from: c  reason: collision with root package name */
    public d f3208c;

    /* renamed from: d  reason: collision with root package name */
    public e<D> f3209d;
    public c e;

    /* renamed from: f  reason: collision with root package name */
    public String f3210f;

    /* renamed from: a  reason: collision with root package name */
    public p3.b f3206a = new p3.b();

    /* renamed from: g  reason: collision with root package name */
    public HashMap<String, String> f3211g = new HashMap<>();

    /* renamed from: h  reason: collision with root package name */
    public volatile int f3212h = 1;

    /* compiled from: AbstractRequest.java */
    /* renamed from: n3.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class HandlerC0042a extends Handler {
        public HandlerC0042a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            b bVar = (b) message.obj;
            a<D> aVar = bVar.f3213a.get();
            if (aVar == null) {
                return;
            }
            int i6 = message.what;
            if (i6 != 0) {
                if (i6 == 1) {
                    Throwable th = bVar.f3215c;
                    d dVar = aVar.f3208c;
                    if (dVar != null) {
                        dVar.a(aVar, th);
                        return;
                    }
                    return;
                }
                return;
            }
            f<D> fVar = aVar.f3207b;
            if (fVar != null) {
                c.a.b bVar2 = (c.a.b) fVar;
                c.a aVar2 = c.a.this;
                aVar2.f1509c = null;
                if (((o3.g) bVar.f3214b).f3314a == 1) {
                    g3.f fVar2 = bVar2.f1514a;
                    File file = aVar2.f1510d;
                    fVar2.getClass();
                    new File(file, fVar2.f1519a).delete();
                    synchronized (c.a.this.f1508b) {
                        c.a.this.f1508b.remove(bVar2.f1514a);
                    }
                    c.a.this.c();
                }
            }
        }
    }

    static {
        if (f3205j == null) {
            HandlerThread handlerThread = new HandlerThread("NetworkRequest");
            handlerThread.start();
            f3205j = new Handler(handlerThread.getLooper());
        }
    }

    public final D a() {
        c cVar = this.e;
        if (cVar != null) {
            cVar.b(this.f3206a);
        }
        String str = null;
        try {
            str = b(this.f3210f, this.f3206a, this.f3211g);
        } catch (g e) {
            HandlerC0042a handlerC0042a = f3204i;
            handlerC0042a.sendMessage(handlerC0042a.obtainMessage(1, new b((a) this, (Throwable) e)));
        } catch (Throwable th) {
            HandlerC0042a handlerC0042a2 = f3204i;
            handlerC0042a2.sendMessage(handlerC0042a2.obtainMessage(1, new b((a) this, th)));
        }
        e<D> eVar = this.f3209d;
        if (eVar != null) {
            return (D) eVar.parse(str);
        }
        StringBuilder c6 = c.b.c("you must set a parser first, url=");
        c6.append(this.f3210f);
        throw new IllegalStateException(c6.toString());
    }

    public abstract String b(String str, p3.b bVar, HashMap hashMap);

    public final a c(String str, String str2) {
        p3.a aVar;
        p3.b bVar = this.f3206a;
        Iterator<p3.a> it = bVar.iterator();
        while (true) {
            if (it.hasNext()) {
                aVar = it.next();
                if (aVar.f4088a.equals(str)) {
                    break;
                }
            } else {
                aVar = null;
                break;
            }
        }
        if (aVar != null) {
            aVar.f4089b = str2;
        } else {
            bVar.add(new p3.a(str, str2));
        }
        return this;
    }

    public final a d(String str, String str2) {
        p3.b bVar = this.f3206a;
        bVar.getClass();
        try {
            bVar.add(new p3.a(str, c1.a.d(str2)));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public final String toString() {
        StringBuilder c6 = c.b.c("[");
        c6.append(this.f3210f);
        c6.append("]");
        c6.append(this.f3206a.toString());
        return c6.toString();
    }

    /* compiled from: AbstractRequest.java */
    /* loaded from: classes.dex */
    public static class b<D> {

        /* renamed from: a  reason: collision with root package name */
        public SoftReference<a<D>> f3213a;

        /* renamed from: b  reason: collision with root package name */
        public D f3214b;

        /* renamed from: c  reason: collision with root package name */
        public Throwable f3215c;

        public b(a<D> aVar, D d2) {
            this.f3213a = new SoftReference<>(aVar);
            this.f3214b = d2;
        }

        public b(a<D> aVar, Throwable th) {
            this.f3213a = new SoftReference<>(aVar);
            this.f3215c = th;
        }
    }
}
