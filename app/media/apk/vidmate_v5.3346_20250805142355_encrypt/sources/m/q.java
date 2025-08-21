package m;

import android.view.View;
import java.util.ArrayList;
import l.e;
/* compiled from: FragmentTransitionImpl.java */
/* loaded from: classes.dex */
public final class q implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2443a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ArrayList f2444b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ArrayList f2445c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ ArrayList f2446d;
    public final /* synthetic */ ArrayList e;

    public q(int i6, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
        this.f2443a = i6;
        this.f2444b = arrayList;
        this.f2445c = arrayList2;
        this.f2446d = arrayList3;
        this.e = arrayList4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (int i6 = 0; i6 < this.f2443a; i6++) {
            int i7 = l.e.f2206a;
            e.c.v((View) this.f2444b.get(i6), (String) this.f2445c.get(i6));
            e.c.v((View) this.f2446d.get(i6), (String) this.e.get(i6));
        }
    }
}
