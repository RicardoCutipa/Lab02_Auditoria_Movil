package m;

import android.graphics.Rect;
import android.view.View;
/* compiled from: FragmentTransition.java */
/* loaded from: classes.dex */
public final class m implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d f2413a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ d f2414b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f2415c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ View f2416d;
    public final /* synthetic */ t e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Rect f2417f;

    public m(d dVar, d dVar2, boolean z5, d.b bVar, View view, t tVar, Rect rect) {
        this.f2413a = dVar;
        this.f2414b = dVar2;
        this.f2415c = z5;
        this.f2416d = view;
        this.e = tVar;
        this.f2417f = rect;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d dVar = this.f2413a;
        d dVar2 = this.f2414b;
        if (this.f2415c) {
            dVar2.getClass();
        } else {
            dVar.getClass();
        }
        View view = this.f2416d;
        if (view != null) {
            t tVar = this.e;
            Rect rect = this.f2417f;
            tVar.getClass();
            t.g(view, rect);
        }
    }
}
