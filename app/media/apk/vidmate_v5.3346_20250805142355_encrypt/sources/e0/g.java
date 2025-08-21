package e0;

import android.content.Context;
import com.google.firebase.remoteconfig.internal.a;
import java.util.Date;
import p1.v4;
import s1.h;
import s1.k;
/* compiled from: Trackers.java */
/* loaded from: classes.dex */
public final class g implements s1.a {
    public static g e;

    /* renamed from: a  reason: collision with root package name */
    public Object f1177a;

    /* renamed from: b  reason: collision with root package name */
    public Object f1178b;

    /* renamed from: c  reason: collision with root package name */
    public Object f1179c;

    /* renamed from: d  reason: collision with root package name */
    public Object f1180d;

    public /* synthetic */ g(com.google.firebase.remoteconfig.internal.a aVar, h hVar, h hVar2, Date date) {
        this.f1177a = aVar;
        this.f1178b = hVar;
        this.f1179c = hVar2;
        this.f1180d = date;
    }

    public static synchronized g a(Context context, j0.a aVar) {
        g gVar;
        synchronized (g.class) {
            if (e == null) {
                e = new g(context, aVar);
            }
            gVar = e;
        }
        return gVar;
    }

    @Override // s1.a
    public final Object then(h hVar) {
        Object o6;
        com.google.firebase.remoteconfig.internal.a aVar = (com.google.firebase.remoteconfig.internal.a) this.f1177a;
        h hVar2 = (h) this.f1178b;
        h hVar3 = (h) this.f1179c;
        Date date = (Date) this.f1180d;
        int[] iArr = com.google.firebase.remoteconfig.internal.a.f1014j;
        if (!hVar2.n()) {
            return k.d(new t2.b("Firebase Installations failed to get installation ID for fetch.", hVar2.i()));
        }
        if (!hVar3.n()) {
            return k.d(new t2.b("Firebase Installations failed to get installation auth token for fetch.", hVar3.i()));
        }
        String str = (String) hVar2.j();
        String a6 = ((m2.g) hVar3.j()).a();
        aVar.getClass();
        try {
            a.C0014a a7 = aVar.a(str, a6, date);
            if (a7.f1022a != 0) {
                o6 = k.e(a7);
            } else {
                u2.c cVar = aVar.e;
                u2.d dVar = a7.f1023b;
                o6 = k.c(cVar.f4510a, new v4(2, cVar, dVar)).o(cVar.f4510a, new u2.a(cVar, dVar)).o(aVar.f1017c, new a2.b(15, a7));
            }
            return o6;
        } catch (t2.c e6) {
            return k.d(e6);
        }
    }

    public /* synthetic */ g(Context context, j0.a aVar) {
        Context applicationContext = context.getApplicationContext();
        this.f1177a = new a(applicationContext, aVar);
        this.f1178b = new b(applicationContext, aVar);
        this.f1179c = new e(applicationContext, aVar);
        this.f1180d = new f(applicationContext, aVar);
    }
}
