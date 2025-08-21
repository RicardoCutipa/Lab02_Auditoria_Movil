package d0;

import android.content.Context;
import android.os.Build;
import g0.o;
import x.i;
/* compiled from: NetworkConnectedController.java */
/* loaded from: classes.dex */
public final class d extends c<c0.b> {
    public d(Context context, j0.a aVar) {
        super((e0.e) e0.g.a(context, aVar).f1179c);
    }

    @Override // d0.c
    public final boolean b(o oVar) {
        if (oVar.f1459j.f4594a == i.CONNECTED) {
            return true;
        }
        return false;
    }

    @Override // d0.c
    public final boolean c(c0.b bVar) {
        c0.b bVar2 = bVar;
        if (Build.VERSION.SDK_INT >= 26) {
            if (!bVar2.f346a || !bVar2.f347b) {
                return true;
            }
            return false;
        }
        return true ^ bVar2.f346a;
    }
}
