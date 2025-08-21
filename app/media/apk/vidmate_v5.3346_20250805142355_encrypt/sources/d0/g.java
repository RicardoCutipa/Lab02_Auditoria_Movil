package d0;

import android.content.Context;
import android.os.Build;
import g0.o;
import x.i;
/* compiled from: NetworkUnmeteredController.java */
/* loaded from: classes.dex */
public final class g extends c<c0.b> {
    public g(Context context, j0.a aVar) {
        super((e0.e) e0.g.a(context, aVar).f1179c);
    }

    @Override // d0.c
    public final boolean b(o oVar) {
        i iVar = oVar.f1459j.f4594a;
        if (iVar != i.UNMETERED && (Build.VERSION.SDK_INT < 30 || iVar != i.TEMPORARILY_UNMETERED)) {
            return false;
        }
        return true;
    }

    @Override // d0.c
    public final boolean c(c0.b bVar) {
        c0.b bVar2 = bVar;
        if (bVar2.f346a && !bVar2.f348c) {
            return false;
        }
        return true;
    }
}
