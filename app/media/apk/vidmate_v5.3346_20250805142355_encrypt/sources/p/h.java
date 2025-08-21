package p;

import android.content.Context;
import android.database.Cursor;
import android.os.Looper;
import android.util.Log;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import s.c;
/* compiled from: RoomDatabase.java */
/* loaded from: classes.dex */
public abstract class h {
    @Deprecated

    /* renamed from: a  reason: collision with root package name */
    public volatile s.b f3363a;

    /* renamed from: b  reason: collision with root package name */
    public Executor f3364b;

    /* renamed from: c  reason: collision with root package name */
    public s.c f3365c;

    /* renamed from: d  reason: collision with root package name */
    public final g f3366d;
    public boolean e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f3367f;
    @Deprecated

    /* renamed from: g  reason: collision with root package name */
    public List<b> f3368g;

    /* renamed from: h  reason: collision with root package name */
    public final ReentrantReadWriteLock f3369h = new ReentrantReadWriteLock();

    /* renamed from: i  reason: collision with root package name */
    public final ThreadLocal<Integer> f3370i = new ThreadLocal<>();

    /* compiled from: RoomDatabase.java */
    /* loaded from: classes.dex */
    public static class a<T extends h> {

        /* renamed from: b  reason: collision with root package name */
        public final String f3372b;

        /* renamed from: c  reason: collision with root package name */
        public final Context f3373c;

        /* renamed from: d  reason: collision with root package name */
        public ArrayList<b> f3374d;
        public Executor e;

        /* renamed from: f  reason: collision with root package name */
        public Executor f3375f;

        /* renamed from: g  reason: collision with root package name */
        public c.InterfaceC0055c f3376g;

        /* renamed from: h  reason: collision with root package name */
        public boolean f3377h;

        /* renamed from: j  reason: collision with root package name */
        public boolean f3379j;

        /* renamed from: l  reason: collision with root package name */
        public HashSet f3381l;

        /* renamed from: a  reason: collision with root package name */
        public final Class<T> f3371a = WorkDatabase.class;

        /* renamed from: i  reason: collision with root package name */
        public boolean f3378i = true;

        /* renamed from: k  reason: collision with root package name */
        public final c f3380k = new c();

        public a(Context context, String str) {
            this.f3373c = context;
            this.f3372b = str;
        }

        public final void a(q.a... aVarArr) {
            if (this.f3381l == null) {
                this.f3381l = new HashSet();
            }
            for (q.a aVar : aVarArr) {
                this.f3381l.add(Integer.valueOf(aVar.f4094a));
                this.f3381l.add(Integer.valueOf(aVar.f4095b));
            }
            c cVar = this.f3380k;
            cVar.getClass();
            for (q.a aVar2 : aVarArr) {
                int i6 = aVar2.f4094a;
                int i7 = aVar2.f4095b;
                TreeMap<Integer, q.a> treeMap = cVar.f3382a.get(Integer.valueOf(i6));
                if (treeMap == null) {
                    treeMap = new TreeMap<>();
                    cVar.f3382a.put(Integer.valueOf(i6), treeMap);
                }
                q.a aVar3 = treeMap.get(Integer.valueOf(i7));
                if (aVar3 != null) {
                    Log.w("ROOM", "Overriding migration " + aVar3 + " with " + aVar2);
                }
                treeMap.put(Integer.valueOf(i7), aVar2);
            }
        }
    }

    /* compiled from: RoomDatabase.java */
    /* loaded from: classes.dex */
    public static abstract class b {
        public void a(t.a aVar) {
        }
    }

    /* compiled from: RoomDatabase.java */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public HashMap<Integer, TreeMap<Integer, q.a>> f3382a = new HashMap<>();
    }

    public h() {
        new ConcurrentHashMap();
        this.f3366d = d();
    }

    public final void a() {
        boolean z5;
        if (this.e) {
            return;
        }
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (!z5) {
            return;
        }
        throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
    }

    public final void b() {
        if (!((t.a) this.f3365c.B()).f4423a.inTransaction() && this.f3370i.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    @Deprecated
    public final void c() {
        a();
        s.b B = this.f3365c.B();
        this.f3366d.c(B);
        ((t.a) B).a();
    }

    public abstract g d();

    public abstract s.c e(p.a aVar);

    @Deprecated
    public final void f() {
        ((t.a) this.f3365c.B()).m();
        if (!((t.a) this.f3365c.B()).f4423a.inTransaction()) {
            g gVar = this.f3366d;
            if (gVar.f3353d.compareAndSet(false, true)) {
                gVar.f3352c.f3364b.execute(gVar.f3357i);
            }
        }
    }

    public final Cursor g(s.d dVar) {
        a();
        b();
        return ((t.a) this.f3365c.B()).G(dVar);
    }

    @Deprecated
    public final void h() {
        ((t.a) this.f3365c.B()).H();
    }
}
