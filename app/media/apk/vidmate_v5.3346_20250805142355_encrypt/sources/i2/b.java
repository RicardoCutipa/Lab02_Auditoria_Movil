package i2;

import a2.i;
import a2.r;
import android.content.Context;
/* compiled from: DefaultHeartBeatInfo.java */
/* loaded from: classes.dex */
public final class b implements c {

    /* renamed from: a  reason: collision with root package name */
    public l2.a<d> f1896a;

    public b(Context context) {
        this.f1896a = new r(new i(1, context));
    }

    @Override // i2.c
    public final int a(String str) {
        boolean a6;
        long currentTimeMillis = System.currentTimeMillis();
        boolean a7 = this.f1896a.get().a(currentTimeMillis, str);
        d dVar = this.f1896a.get();
        synchronized (dVar) {
            a6 = dVar.a(currentTimeMillis, "fire-global");
        }
        if (a7 && a6) {
            return 4;
        }
        if (a6) {
            return 3;
        }
        if (a7) {
            return 2;
        }
        return 1;
    }
}
