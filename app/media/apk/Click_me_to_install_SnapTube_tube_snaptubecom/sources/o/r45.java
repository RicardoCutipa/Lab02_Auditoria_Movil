package o;

import android.content.Context;
import com.snaptube.premium.ConfigurationObservable;
import com.snaptube.premium.app.PhoenixApplication;
/* loaded from: classes4.dex */
public final class r45 {
    public static final a a = new a(null);

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final void a() {
            v45 v45Var = v45.a;
            Context y = PhoenixApplication.y();
            cr3.e(y, "getAppContext()");
            v45Var.m(y);
            ConfigurationObservable.a.b(v45Var.j());
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }
}
