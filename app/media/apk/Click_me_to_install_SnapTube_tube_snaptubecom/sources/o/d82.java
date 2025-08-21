package o;

import android.content.Context;
import android.os.HandlerThread;
import com.snaptube.playerv2.player.IPlayer;
import com.snaptube.premium.app.PhoenixApplication;
import java.util.ArrayList;
import java.util.List;
import o.f72;
import o.lp2;
/* loaded from: classes3.dex */
public final class d82 implements lp2.b {
    public static final d82 a;
    public static final List b;
    public static final List c;
    public static final HandlerThread d;

    static {
        d82 d82Var = new d82();
        a = d82Var;
        b = new ArrayList();
        c = new ArrayList();
        HandlerThread handlerThread = new HandlerThread("SimpleExoPlayerProxy", -16);
        handlerThread.start();
        d = handlerThread;
        lp2.a aVar = lp2.f;
        Context y = PhoenixApplication.y();
        cr3.e(y, "getAppContext()");
        aVar.a(y).d(d82Var);
    }

    @Override // o.lp2.b
    public void b() {
        c();
    }

    public final void c() {
        for (IPlayer iPlayer : b) {
            iPlayer.release();
        }
        b.clear();
    }

    public final IPlayer d() {
        IPlayer iPlayer = (IPlayer) av0.F(b);
        if (iPlayer == null) {
            f72.a aVar = f72.g;
            Context y = PhoenixApplication.y();
            cr3.e(y, "getAppContext()");
            iPlayer = aVar.a(y, true);
        }
        c.add(iPlayer);
        return iPlayer;
    }

    public final HandlerThread e() {
        return d;
    }

    public final void f(IPlayer iPlayer) {
        cr3.f(iPlayer, "player");
        List list = c;
        list.contains(iPlayer);
        list.remove(iPlayer);
        b.add(iPlayer);
    }

    @Override // o.lp2.b
    public void a() {
    }
}
