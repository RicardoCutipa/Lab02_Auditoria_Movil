package h0;

import androidx.work.b;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import java.util.HashSet;
import x.k;
/* compiled from: EnqueueRunnable.java */
/* loaded from: classes.dex */
public final class d implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public static final String f1783c = x.h.b("EnqueueRunnable");

    /* renamed from: a  reason: collision with root package name */
    public final y.f f1784a;

    /* renamed from: b  reason: collision with root package name */
    public final y.b f1785b = new y.b();

    public d(y.f fVar) {
        this.f1784a = fVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0372 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:225:0x01b1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0198  */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean a(y.f r26) {
        /*
            Method dump skipped, instructions count: 906
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h0.d.a(y.f):boolean");
    }

    public static void b(g0.o oVar) {
        x.b bVar = oVar.f1459j;
        String str = oVar.f1453c;
        if (!str.equals(ConstraintTrackingWorker.class.getName())) {
            if (bVar.f4597d || bVar.e) {
                b.a aVar = new b.a();
                aVar.a(oVar.e.f223a);
                aVar.f224a.put("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME", str);
                oVar.f1453c = ConstraintTrackingWorker.class.getName();
                androidx.work.b bVar2 = new androidx.work.b(aVar.f224a);
                androidx.work.b.b(bVar2);
                oVar.e = bVar2;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            y.f fVar = this.f1784a;
            fVar.getClass();
            if (!y.f.b(fVar, new HashSet())) {
                WorkDatabase workDatabase = this.f1784a.f4700a.f4716c;
                workDatabase.c();
                boolean a6 = a(this.f1784a);
                workDatabase.h();
                workDatabase.f();
                if (a6) {
                    f.a(this.f1784a.f4700a.f4714a, RescheduleReceiver.class, true);
                    y.j jVar = this.f1784a.f4700a;
                    y.e.a(jVar.f4715b, jVar.f4716c, jVar.e);
                }
                this.f1785b.a(x.k.f4617a);
                return;
            }
            throw new IllegalStateException(String.format("WorkContinuation has cycles (%s)", this.f1784a));
        } catch (Throwable th) {
            this.f1785b.a(new k.a.C0065a(th));
        }
    }
}
