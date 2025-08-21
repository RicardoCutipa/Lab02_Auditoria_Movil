package o;

import com.mobiuspace.framework.launchconductor.Policy;
import com.snaptube.player_guide.db.AdGuideDatabaseManager;
import o.sz;
/* loaded from: classes4.dex */
public final class jf6 implements sz {
    @Override // java.lang.Runnable
    public void run() {
        AdGuideDatabaseManager.a.d();
    }

    @Override // o.vg3
    public String tag() {
        return "RefreshStatisticTask";
    }

    @Override // o.vg3
    public Policy x() {
        return sz.a.a(this);
    }
}
