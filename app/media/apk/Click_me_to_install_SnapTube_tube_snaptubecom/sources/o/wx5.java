package o;

import com.mobiuspace.framework.launchconductor.Policy;
import com.snaptube.plugin.PluginId;
import o.sz;
/* loaded from: classes4.dex */
public final class wx5 implements sz {
    @Override // java.lang.Runnable
    public void run() {
        PluginId.asyncLoadAll();
    }

    @Override // o.vg3
    public String tag() {
        return "PluginIdInitTask";
    }

    @Override // o.vg3
    public Policy x() {
        return sz.a.a(this);
    }
}
