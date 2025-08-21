package n4;

import i4.j;
import java.util.concurrent.Callable;
import v3.i;
/* compiled from: Schedulers.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final i f3217a;

    /* renamed from: b  reason: collision with root package name */
    public static final i f3218b;

    /* compiled from: Schedulers.java */
    /* renamed from: n4.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0043a {

        /* renamed from: a  reason: collision with root package name */
        public static final i4.a f3219a = new i4.a();
    }

    /* compiled from: Schedulers.java */
    /* loaded from: classes.dex */
    public static final class b implements Callable<i> {
        @Override // java.util.concurrent.Callable
        public final i call() {
            return C0043a.f3219a;
        }
    }

    /* compiled from: Schedulers.java */
    /* loaded from: classes.dex */
    public static final class c implements Callable<i> {
        @Override // java.util.concurrent.Callable
        public final i call() {
            return d.f3220a;
        }
    }

    /* compiled from: Schedulers.java */
    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        public static final i4.b f3220a = new i4.b();
    }

    /* compiled from: Schedulers.java */
    /* loaded from: classes.dex */
    public static final class e {

        /* renamed from: a  reason: collision with root package name */
        public static final i4.c f3221a = new i4.c();
    }

    /* compiled from: Schedulers.java */
    /* loaded from: classes.dex */
    public static final class f implements Callable<i> {
        @Override // java.util.concurrent.Callable
        public final i call() {
            return e.f3221a;
        }
    }

    /* compiled from: Schedulers.java */
    /* loaded from: classes.dex */
    public static final class g {

        /* renamed from: a  reason: collision with root package name */
        public static final i4.i f3222a = new i4.i();
    }

    /* compiled from: Schedulers.java */
    /* loaded from: classes.dex */
    public static final class h implements Callable<i> {
        @Override // java.util.concurrent.Callable
        public final i call() {
            return g.f3222a;
        }
    }

    static {
        m4.a.a(new h());
        f3217a = m4.a.a(new b());
        f3218b = m4.a.a(new c());
        int i6 = j.f1965a;
        m4.a.a(new f());
    }
}
