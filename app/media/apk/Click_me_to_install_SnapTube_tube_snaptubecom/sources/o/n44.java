package o;

import com.mobiuspace.framework.launchconductor.Policy;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.livechat.LiveChatManager;
import o.sz;
/* loaded from: classes4.dex */
public final class n44 implements sz {
    @Override // java.lang.Runnable
    public void run() {
        try {
            PhoenixApplication B = PhoenixApplication.B();
            LiveChatManager liveChatManager = LiveChatManager.a;
            cr3.e(B, "context");
            String g = eb8.g(B);
            cr3.e(g, "getUDID(context)");
            liveChatManager.q(B, g, new nf2(B), false);
        } catch (Exception e) {
            ProductionEnv.errorLog(tag(), e);
        }
    }

    @Override // o.vg3
    public String tag() {
        return "LifecycleInitTask";
    }

    @Override // o.vg3
    public Policy x() {
        return sz.a.a(this);
    }
}
