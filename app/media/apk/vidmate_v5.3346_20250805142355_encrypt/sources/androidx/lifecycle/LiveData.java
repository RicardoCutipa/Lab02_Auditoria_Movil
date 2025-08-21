package androidx.lifecycle;

import android.os.Looper;
import androidx.lifecycle.e;
import c.c;
import java.util.Map;
/* loaded from: classes.dex */
public abstract class LiveData<T> {

    /* renamed from: i  reason: collision with root package name */
    public static final Object f160i = new Object();

    /* renamed from: a  reason: collision with root package name */
    public final Object f161a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public c.c<Object, LiveData<T>.b> f162b = new c.c<>();

    /* renamed from: c  reason: collision with root package name */
    public volatile Object f163c;

    /* renamed from: d  reason: collision with root package name */
    public volatile Object f164d;
    public int e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f165f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f166g;

    /* renamed from: h  reason: collision with root package name */
    public final a f167h;

    /* loaded from: classes.dex */
    public class LifecycleBoundObserver extends LiveData<T>.b implements f {
        public LifecycleBoundObserver() {
            throw null;
        }

        @Override // androidx.lifecycle.f
        public final void a(g gVar, e.b bVar) {
            throw null;
        }

        @Override // androidx.lifecycle.LiveData.b
        public final boolean c() {
            throw null;
        }
    }

    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            Object obj;
            synchronized (LiveData.this.f161a) {
                obj = LiveData.this.f164d;
                LiveData.this.f164d = LiveData.f160i;
            }
            LiveData.this.d(obj);
        }
    }

    /* loaded from: classes.dex */
    public abstract class b {

        /* renamed from: a  reason: collision with root package name */
        public boolean f169a;

        /* renamed from: b  reason: collision with root package name */
        public int f170b;

        public b() {
            throw null;
        }

        public final void b(boolean z5) {
            if (z5 == this.f169a) {
                return;
            }
            this.f169a = z5;
            throw null;
        }

        public abstract boolean c();
    }

    public LiveData() {
        Object obj = f160i;
        this.f164d = obj;
        this.f167h = new a();
        this.f163c = obj;
        this.e = -1;
    }

    public static void a(String str) {
        boolean z5;
        b.a.w().f310a.getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5) {
            return;
        }
        throw new IllegalStateException(c.b.b("Cannot invoke ", str, " on a background thread"));
    }

    public final void b(LiveData<T>.b bVar) {
        if (!bVar.f169a) {
            return;
        }
        if (!bVar.c()) {
            bVar.b(false);
            return;
        }
        int i6 = bVar.f170b;
        int i7 = this.e;
        if (i6 >= i7) {
            return;
        }
        bVar.f170b = i7;
        throw null;
    }

    public final void c(LiveData<T>.b bVar) {
        if (this.f165f) {
            this.f166g = true;
            return;
        }
        this.f165f = true;
        do {
            this.f166g = false;
            if (bVar != null) {
                b(bVar);
                bVar = null;
            } else {
                c.c<Object, LiveData<T>.b> cVar = this.f162b;
                cVar.getClass();
                c.d dVar = new c.d();
                cVar.f342a.put(dVar, Boolean.FALSE);
                while (dVar.hasNext()) {
                    b((b) ((Map.Entry) dVar.next()).getValue());
                    if (this.f166g) {
                        break;
                    }
                }
            }
        } while (this.f166g);
        this.f165f = false;
    }

    public abstract void d(T t6);
}
