package e0;

import android.content.Context;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import x.h;
/* compiled from: ConstraintTracker.java */
/* loaded from: classes.dex */
public abstract class d<T> {

    /* renamed from: a  reason: collision with root package name */
    public final j0.a f1165a;

    /* renamed from: b  reason: collision with root package name */
    public final Context f1166b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f1167c = new Object();

    /* renamed from: d  reason: collision with root package name */
    public final LinkedHashSet f1168d = new LinkedHashSet();
    public T e;

    /* compiled from: ConstraintTracker.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ List f1169a;

        public a(ArrayList arrayList) {
            this.f1169a = arrayList;
        }

        @Override // java.lang.Runnable
        public final void run() {
            for (c0.a aVar : this.f1169a) {
                aVar.a(d.this.e);
            }
        }
    }

    static {
        h.b("ConstraintTracker");
    }

    public d(Context context, j0.a aVar) {
        this.f1166b = context.getApplicationContext();
        this.f1165a = aVar;
    }

    public abstract T a();

    public final void b(T t6) {
        synchronized (this.f1167c) {
            T t7 = this.e;
            if (t7 != t6 && (t7 == null || !t7.equals(t6))) {
                this.e = t6;
                ((j0.b) this.f1165a).f1988c.execute(new a(new ArrayList(this.f1168d)));
            }
        }
    }

    public abstract void c();

    public abstract void d();
}
