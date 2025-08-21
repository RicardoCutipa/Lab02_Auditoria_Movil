package o;

import com.mbridge.msdk.MBridgeConstans;
import com.mobiuspace.framework.launchconductor.Policy;
import com.snaptube.premium.locker.LockerManager;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import o.jh4;
/* loaded from: classes4.dex */
public final class ca4 implements jh4 {

    /* loaded from: classes4.dex */
    public static final class a implements qd3 {
        @Override // o.qd3
        public boolean a(String str) {
            cr3.f(str, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
            if (!di2.v(str) && TaskInfoDBUtils.v0(str) == null) {
                return true;
            }
            return false;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        LockerManager lockerManager = LockerManager.a;
        if (!lockerManager.j()) {
            lockerManager.g(new a());
        }
    }

    @Override // o.vg3
    public String tag() {
        return "LockerMangerInitTask";
    }

    @Override // o.vg3
    public Policy x() {
        return jh4.a.a(this);
    }
}
