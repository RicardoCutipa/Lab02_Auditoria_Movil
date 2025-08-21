package o;

import android.content.Context;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.push.PushReporter;
/* loaded from: classes4.dex */
public abstract class rh1 implements ef3 {
    public final Context a;
    public final boolean b;
    public final qn5 c;

    public rh1(Context context, boolean z, qn5 qn5Var) {
        cr3.f(context, "context");
        cr3.f(qn5Var, "payloadData");
        this.a = context;
        this.b = z;
        this.c = qn5Var;
    }

    @Override // o.ef3
    public void b() {
        PushReporter.k(this.c, "permission_denied");
    }

    @Override // o.ef3
    public void c() {
        qn5 qn5Var = this.c;
        if (qn5Var.a) {
            PushReporter.k(qn5Var, "arrive");
        } else {
            PushReporter.k(qn5Var, "arrive_error_for_report_disable");
        }
    }

    @Override // o.ef3
    public void e() {
        PushReporter.k(this.c, "setting_disabled");
    }

    @Override // o.ef3
    public void f() {
        PushReporter.k(this.c, "show_error_for_send_notify_failed");
    }

    @Override // o.ef3
    public boolean g() {
        return this.b;
    }

    @Override // o.ef3
    public boolean h() {
        return true;
    }

    @Override // o.ef3
    public boolean i() {
        return Config.j4();
    }

    @Override // o.ef3
    public boolean j() {
        return true;
    }

    public final Context k() {
        return this.a;
    }

    public final qn5 l() {
        return this.c;
    }

    @Override // o.ef3
    public void a() {
    }
}
