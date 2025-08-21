package o;

import android.content.Context;
import com.snaptube.player_guide.LpFirstLaunchCheck;
import com.snaptube.premium.app.PhoenixApplication;
import o.lp2;
/* loaded from: classes3.dex */
public final class bz3 implements lp2.b {
    public static final bz3 a = new bz3();
    public static boolean b = true;

    @Override // o.lp2.b
    public void a() {
        b = false;
        LpFirstLaunchCheck.n();
        if (!bl5.e(PhoenixApplication.y(), "com.dywx.larkplayer")) {
            LpFirstLaunchCheck.a.d();
        } else {
            LpFirstLaunchCheck.a.a();
        }
    }

    @Override // o.lp2.b
    public void b() {
        b = true;
    }

    public final void c() {
        lp2.a aVar = lp2.f;
        Context y = PhoenixApplication.y();
        cr3.e(y, "getAppContext()");
        aVar.a(y).d(this);
    }

    public final boolean d() {
        return b;
    }
}
