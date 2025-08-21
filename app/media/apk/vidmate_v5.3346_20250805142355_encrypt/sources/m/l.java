package m;

import android.view.View;
import java.util.ArrayList;
/* compiled from: FragmentTransition.java */
/* loaded from: classes.dex */
public final class l implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f2406a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ t f2407b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ View f2408c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ d f2409d;
    public final /* synthetic */ ArrayList e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ ArrayList f2410f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ ArrayList f2411g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ Object f2412h;

    public l(Object obj, t tVar, View view, d dVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, Object obj2) {
        this.f2406a = obj;
        this.f2407b = tVar;
        this.f2408c = view;
        this.f2409d = dVar;
        this.e = arrayList;
        this.f2410f = arrayList2;
        this.f2411g = arrayList3;
        this.f2412h = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f2406a;
        if (obj != null) {
            this.f2407b.j(obj, this.f2408c);
            this.f2410f.addAll(o.f(this.f2407b, this.f2406a, this.f2409d, this.e, this.f2408c));
        }
        if (this.f2411g != null) {
            if (this.f2412h != null) {
                ArrayList<View> arrayList = new ArrayList<>();
                arrayList.add(this.f2408c);
                this.f2407b.k(this.f2412h, this.f2411g, arrayList);
            }
            this.f2411g.clear();
            this.f2411g.add(this.f2408c);
        }
    }
}
