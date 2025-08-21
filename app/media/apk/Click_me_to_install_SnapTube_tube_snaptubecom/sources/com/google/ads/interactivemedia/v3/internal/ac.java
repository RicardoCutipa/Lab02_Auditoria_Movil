package com.google.ads.interactivemedia.v3.internal;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public final class ac implements r {
    private static ac a = new ac();
    private static Handler b = new Handler(Looper.getMainLooper());
    private static Handler c = null;
    private static final Runnable j = new ae();
    private static final Runnable k = new af();
    private int e;
    private double i;
    private List<ag> d = new ArrayList();
    private ab g = new ab();
    private s f = new s();
    private al h = new al(new ak());

    public static ac a() {
        return a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        this.e = 0;
        this.i = ho.f();
        this.g.c();
        double f = ho.f();
        q a2 = this.f.a();
        if (this.g.b().size() > 0) {
            this.h.b(a2.a(null), this.g.b(), f);
        }
        if (this.g.a().size() > 0) {
            JSONObject a3 = a2.a(null);
            a(null, a2, a3, ah.PARENT_VIEW);
            z.a(a3);
            this.h.a(a3, this.g.a(), f);
        } else {
            this.h.b();
        }
        this.g.d();
        ho.f();
        if (this.d.size() > 0) {
            for (ag agVar : this.d) {
                agVar.a();
            }
        }
    }

    public final void b() {
        if (c == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            c = handler;
            handler.post(j);
            c.postDelayed(k, 200L);
        }
    }

    public final void c() {
        Handler handler = c;
        if (handler != null) {
            handler.removeCallbacks(k);
            c = null;
        }
        this.d.clear();
        b.post(new ad(this));
    }

    public final void d() {
        Handler handler = c;
        if (handler != null) {
            handler.removeCallbacks(k);
            c = null;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.r
    public final void a(View view, q qVar, JSONObject jSONObject) {
        ah c2;
        if (ho.d(view) && (c2 = this.g.c(view)) != ah.UNDERLYING_VIEW) {
            JSONObject a2 = qVar.a(view);
            z.a(jSONObject, a2);
            String a3 = this.g.a(view);
            if (a3 != null) {
                z.a(a2, a3);
                this.g.e();
            } else {
                ArrayList<String> b2 = this.g.b(view);
                if (b2 != null) {
                    z.a(a2, b2);
                }
                a(view, qVar, a2, c2);
            }
            this.e++;
        }
    }

    private final void a(View view, q qVar, JSONObject jSONObject, ah ahVar) {
        qVar.a(view, jSONObject, this, ahVar == ah.PARENT_VIEW);
    }
}
