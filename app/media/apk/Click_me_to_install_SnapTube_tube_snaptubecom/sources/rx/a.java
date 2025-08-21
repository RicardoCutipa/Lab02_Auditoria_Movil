package rx;

import rx.exceptions.MissingBackpressureException;
/* loaded from: classes5.dex */
public abstract class a {
    public static final d a;
    public static final d b;
    public static final d c;
    public static final d d;

    /* renamed from: rx.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static final class C0591a implements d {
        public static final C0591a a = new C0591a();

        @Override // rx.a.d
        public boolean a() {
            return false;
        }
    }

    /* loaded from: classes5.dex */
    public static final class b implements d {
        public static final b a = new b();

        @Override // rx.a.d
        public boolean a() {
            return true;
        }
    }

    /* loaded from: classes5.dex */
    public static final class c implements d {
        public static final c a = new c();

        @Override // rx.a.d
        public boolean a() {
            throw new MissingBackpressureException("Overflowed buffer");
        }
    }

    /* loaded from: classes5.dex */
    public interface d {
        boolean a();
    }

    static {
        c cVar = c.a;
        a = cVar;
        b = cVar;
        c = b.a;
        d = C0591a.a;
    }
}
