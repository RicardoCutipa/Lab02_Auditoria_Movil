package k0;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.ListenableWorker;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import c0.d;
import g0.o;
import g0.q;
import i0.c;
import java.util.Collections;
import x.h;
import y.j;
/* compiled from: ConstraintTrackingWorker.java */
/* loaded from: classes.dex */
public final class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ConstraintTrackingWorker f2142a;

    public a(ConstraintTrackingWorker constraintTrackingWorker) {
        this.f2142a = constraintTrackingWorker;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        ConstraintTrackingWorker constraintTrackingWorker = this.f2142a;
        Object obj = constraintTrackingWorker.f203b.f210b.f223a.get("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            h.a().getClass();
            constraintTrackingWorker.f306i.i(new ListenableWorker.a.C0002a());
            return;
        }
        ListenableWorker a6 = constraintTrackingWorker.f203b.f212d.a(constraintTrackingWorker.f202a, str, constraintTrackingWorker.f303f);
        constraintTrackingWorker.f307j = a6;
        if (a6 == null) {
            h.a().getClass();
            constraintTrackingWorker.f306i.i(new ListenableWorker.a.C0002a());
            return;
        }
        o h6 = ((q) j.b(constraintTrackingWorker.f202a).f4716c.n()).h(constraintTrackingWorker.f203b.f209a.toString());
        if (h6 == null) {
            constraintTrackingWorker.f306i.i(new ListenableWorker.a.C0002a());
            return;
        }
        Context context = constraintTrackingWorker.f202a;
        d dVar = new d(context, j.b(context).f4717d, constraintTrackingWorker);
        dVar.b(Collections.singletonList(h6));
        if (dVar.a(constraintTrackingWorker.f203b.f209a.toString())) {
            h a7 = h.a();
            String.format("Constraints met for delegate %s", str);
            a7.getClass();
            try {
                c d2 = constraintTrackingWorker.f307j.d();
                d2.b(new b(constraintTrackingWorker, d2), constraintTrackingWorker.f203b.f211c);
                return;
            } catch (Throwable unused) {
                h a8 = h.a();
                String.format("Delegated worker %s threw exception in startWork.", str);
                a8.getClass();
                synchronized (constraintTrackingWorker.f304g) {
                    if (constraintTrackingWorker.f305h) {
                        h.a().getClass();
                        constraintTrackingWorker.f306i.i(new ListenableWorker.a.b());
                    } else {
                        constraintTrackingWorker.f306i.i(new ListenableWorker.a.C0002a());
                    }
                    return;
                }
            }
        }
        h a9 = h.a();
        String.format("Constraints not met for delegate %s. Requesting retry.", str);
        a9.getClass();
        constraintTrackingWorker.f306i.i(new ListenableWorker.a.b());
    }
}
