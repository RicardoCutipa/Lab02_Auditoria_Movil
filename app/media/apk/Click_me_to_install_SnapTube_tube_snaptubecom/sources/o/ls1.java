package o;

import android.content.Context;
import com.snaptube.premium.app.PhoenixApplication;
import o.lp2;
/* loaded from: classes4.dex */
public final class ls1 implements lp2.b {
    public static final ls1 a = new ls1();

    public static final void c() {
        if (ai.d()) {
            lp2.a aVar = lp2.f;
            Context y = PhoenixApplication.y();
            cr3.e(y, "getAppContext()");
            aVar.a(y).d(a);
        }
    }

    @Override // o.lp2.b
    public void a() {
        dr1.A().v();
    }

    @Override // o.lp2.b
    public void b() {
    }
}
