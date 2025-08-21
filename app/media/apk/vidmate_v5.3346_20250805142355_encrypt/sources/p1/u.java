package p1;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.measurement.AppMeasurement;
import java.util.List;
import java.util.concurrent.Executor;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final /* synthetic */ class u implements d3, a2.f {

    /* renamed from: a  reason: collision with root package name */
    public static final u f3959a = new u();

    /* renamed from: b  reason: collision with root package name */
    public static final u f3960b = new u();

    @Override // p1.d3
    public Object a() {
        List<f3<?>> list = m.f3711a;
        return Long.valueOf(((n1.t6) n1.u6.f3088b.a()).i());
    }

    @Override // a2.f
    public Object c(a2.t tVar) {
        u1.c cVar = (u1.c) tVar.a(u1.c.class);
        Context context = (Context) tVar.a(Context.class);
        h2.d dVar = (h2.d) tVar.a(h2.d.class);
        a1.n.g(cVar);
        a1.n.g(context);
        a1.n.g(dVar);
        a1.n.g(context.getApplicationContext());
        if (y1.c.f4767c == null) {
            synchronized (y1.c.class) {
                if (y1.c.f4767c == null) {
                    Bundle bundle = new Bundle(1);
                    cVar.a();
                    if ("[DEFAULT]".equals(cVar.f4489b)) {
                        dVar.a(new Executor() { // from class: y1.d
                            @Override // java.util.concurrent.Executor
                            public final void execute(Runnable runnable) {
                                runnable.run();
                            }
                        }, new h2.b() { // from class: y1.e
                            @Override // h2.b
                            public final void a(h2.a aVar) {
                                aVar.getClass();
                                throw null;
                            }
                        });
                        bundle.putBoolean("dataCollectionDefaultEnabled", cVar.h());
                    }
                    y1.c.f4767c = new y1.c(AppMeasurement.a(context, bundle));
                }
            }
        }
        return y1.c.f4767c;
    }
}
