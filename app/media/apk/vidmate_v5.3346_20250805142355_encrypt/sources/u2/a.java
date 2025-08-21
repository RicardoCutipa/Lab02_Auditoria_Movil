package u2;

import java.util.HashMap;
import s1.g;
import s1.h;
import s1.k;
/* compiled from: ConfigCacheClient.java */
/* loaded from: classes.dex */
public final /* synthetic */ class a implements g {

    /* renamed from: a  reason: collision with root package name */
    public final c f4505a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f4506b = true;

    /* renamed from: c  reason: collision with root package name */
    public final d f4507c;

    public a(c cVar, d dVar) {
        this.f4505a = cVar;
        this.f4507c = dVar;
    }

    @Override // s1.g
    public final h then(Object obj) {
        c cVar = this.f4505a;
        boolean z5 = this.f4506b;
        d dVar = this.f4507c;
        Void r42 = (Void) obj;
        HashMap hashMap = c.f4509d;
        if (z5) {
            synchronized (cVar) {
                cVar.f4512c = k.e(dVar);
            }
        }
        return k.e(dVar);
    }
}
