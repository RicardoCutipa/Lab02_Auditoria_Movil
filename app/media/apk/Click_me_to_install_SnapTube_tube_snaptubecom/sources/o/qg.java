package o;

import android.os.Bundle;
import com.google.android.gms.measurement.AppMeasurement;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import o.lg;
import o.pi1;
/* loaded from: classes2.dex */
public class qg {
    public final pi1 a;
    public volatile rg b;
    public volatile rc0 c;
    public final List d;

    public qg(pi1 pi1Var) {
        this(pi1Var, new sm1(), new uc8());
    }

    public static lg.a j(lg lgVar, m61 m61Var) {
        lg.a e = lgVar.e("clx", m61Var);
        if (e == null) {
            jb4.f().b("Could not register AnalyticsConnectorListener with Crashlytics origin.");
            e = lgVar.e(AppMeasurement.CRASH_ORIGIN, m61Var);
            if (e != null) {
                jb4.f().k("A new version of the Google Analytics for Firebase SDK is now available. For improved performance and compatibility with Crashlytics, please update to the latest version.");
            }
        }
        return e;
    }

    public rg d() {
        return new rg() { // from class: o.og
            @Override // o.rg
            public final void a(String str, Bundle bundle) {
                qg.this.g(str, bundle);
            }
        };
    }

    public rc0 e() {
        return new rc0() { // from class: o.ng
            @Override // o.rc0
            public final void a(qc0 qc0Var) {
                qg.this.h(qc0Var);
            }
        };
    }

    public final void f() {
        this.a.a(new pi1.a() { // from class: o.pg
            @Override // o.pi1.a
            public final void a(b76 b76Var) {
                qg.this.i(b76Var);
            }
        });
    }

    public final /* synthetic */ void g(String str, Bundle bundle) {
        this.b.a(str, bundle);
    }

    public final /* synthetic */ void h(qc0 qc0Var) {
        synchronized (this) {
            try {
                if (this.c instanceof sm1) {
                    this.d.add(qc0Var);
                }
                this.c.a(qc0Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final /* synthetic */ void i(b76 b76Var) {
        jb4.f().b("AnalyticsConnector now available.");
        lg lgVar = (lg) b76Var.get();
        y61 y61Var = new y61(lgVar);
        m61 m61Var = new m61();
        if (j(lgVar, m61Var) != null) {
            jb4.f().b("Registered Firebase Analytics listener.");
            pc0 pc0Var = new pc0();
            cb0 cb0Var = new cb0(y61Var, 500, TimeUnit.MILLISECONDS);
            synchronized (this) {
                try {
                    for (qc0 qc0Var : this.d) {
                        pc0Var.a(qc0Var);
                    }
                    m61Var.d(pc0Var);
                    m61Var.e(cb0Var);
                    this.c = pc0Var;
                    this.b = cb0Var;
                } finally {
                }
            }
            return;
        }
        jb4.f().k("Could not register Firebase Analytics listener; a listener is already registered.");
    }

    public qg(pi1 pi1Var, rc0 rc0Var, rg rgVar) {
        this.a = pi1Var;
        this.c = rc0Var;
        this.d = new ArrayList();
        this.b = rgVar;
        f();
    }
}
