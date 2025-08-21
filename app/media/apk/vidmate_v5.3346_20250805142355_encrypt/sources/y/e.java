package y;

import android.os.Build;
import androidx.work.impl.WorkDatabase;
import g0.o;
import g0.p;
import g0.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* compiled from: Schedulers.java */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f4698a = 0;

    static {
        x.h.b("Schedulers");
    }

    public static void a(androidx.work.a aVar, WorkDatabase workDatabase, List<d> list) {
        int i6;
        if (list != null && list.size() != 0) {
            p n6 = workDatabase.n();
            workDatabase.c();
            try {
                if (Build.VERSION.SDK_INT == 23) {
                    i6 = aVar.f221h / 2;
                } else {
                    i6 = aVar.f221h;
                }
                q qVar = (q) n6;
                ArrayList c6 = qVar.c(i6);
                ArrayList b6 = qVar.b();
                if (c6.size() > 0) {
                    long currentTimeMillis = System.currentTimeMillis();
                    Iterator it = c6.iterator();
                    while (it.hasNext()) {
                        qVar.k(currentTimeMillis, ((o) it.next()).f1451a);
                    }
                }
                workDatabase.h();
                workDatabase.f();
                if (c6.size() > 0) {
                    o[] oVarArr = (o[]) c6.toArray(new o[c6.size()]);
                    for (d dVar : list) {
                        if (dVar.f()) {
                            dVar.d(oVarArr);
                        }
                    }
                }
                if (b6.size() > 0) {
                    o[] oVarArr2 = (o[]) b6.toArray(new o[b6.size()]);
                    for (d dVar2 : list) {
                        if (!dVar2.f()) {
                            dVar2.d(oVarArr2);
                        }
                    }
                }
            } catch (Throwable th) {
                workDatabase.f();
                throw th;
            }
        }
    }
}
