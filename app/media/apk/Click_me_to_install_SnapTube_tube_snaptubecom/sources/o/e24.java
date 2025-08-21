package o;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.mobiuspace.framework.launchconductor.Policy;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.notification.ToolbarNotificationLifecycleTrigger;
import com.snaptube.premium.reyclerbin.DeleteRecordHelper;
import com.snaptube.premium.selfupgrade.force.AppForceUpdateHelper;
import o.jh4;
/* loaded from: classes4.dex */
public final class e24 implements jh4 {
    @Override // java.lang.Runnable
    public void run() {
        PhoenixApplication B = PhoenixApplication.B();
        ls1.c();
        fs.d();
        x6.e(B);
        cr3.e(B, MimeTypes.BASE_TYPE_APPLICATION);
        ur5.j(B);
        e6.a.a(B);
        cp.h(B);
        AppForceUpdateHelper.a.k(B);
        g6.g(B);
        DeleteRecordHelper.a.l();
        bp.e();
        B.registerActivityLifecycleCallbacks(new m6());
        lp2.f.a(B);
        bz3.a.c();
        ToolbarNotificationLifecycleTrigger.f();
    }

    @Override // o.vg3
    public String tag() {
        return "LifecycleInitTask";
    }

    @Override // o.vg3
    public Policy x() {
        return jh4.a.a(this);
    }
}
