package m;

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import m.o;
/* compiled from: FragmentTransition.java */
/* loaded from: classes.dex */
public final class n implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ t f2418a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ d.b f2419b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f2420c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ o.a f2421d;
    public final /* synthetic */ ArrayList e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ d f2422f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ d f2423g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ boolean f2424h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ ArrayList f2425i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ Object f2426j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ Rect f2427k;

    public n(t tVar, d.b bVar, Object obj, o.a aVar, ArrayList arrayList, View view, d dVar, d dVar2, boolean z5, ArrayList arrayList2, Object obj2, Rect rect) {
        this.f2418a = tVar;
        this.f2419b = bVar;
        this.f2420c = obj;
        this.f2421d = aVar;
        this.e = arrayList;
        this.f2422f = dVar;
        this.f2423g = dVar2;
        this.f2424h = z5;
        this.f2425i = arrayList2;
        this.f2426j = obj2;
        this.f2427k = rect;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o.c(this.f2418a, this.f2419b, this.f2420c, this.f2421d);
        d dVar = this.f2422f;
        d dVar2 = this.f2423g;
        if (this.f2424h) {
            dVar2.getClass();
        } else {
            dVar.getClass();
        }
        Object obj = this.f2420c;
        if (obj != null) {
            this.f2418a.n(obj, this.f2425i, this.e);
            View g6 = o.g(null, this.f2421d, this.f2426j, this.f2424h);
            if (g6 != null) {
                t tVar = this.f2418a;
                Rect rect = this.f2427k;
                tVar.getClass();
                t.g(g6, rect);
            }
        }
    }
}
