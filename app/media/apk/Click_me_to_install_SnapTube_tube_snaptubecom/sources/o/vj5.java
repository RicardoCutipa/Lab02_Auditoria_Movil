package o;

import android.content.Context;
import com.mobiuspace.framework.launchconductor.Policy;
import com.snaptube.ads.selfbuild.AppsUploadUtils;
import com.snaptube.ads.selfbuild.tracking.SnaptubeTrackingManager;
import com.snaptube.player_guide.apkFileManager.ApkManager;
import com.snaptube.premium.ClipMonitor.ClipMonitorService;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.clean.CleanWorkManager;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.vault.LockManager;
import com.tencent.matrix.util.DeviceUtil;
import com.wandoujia.base.services.AlarmService;
import com.wandoujia.download.storage.DownloadRootDirStore;
import o.sz;
/* loaded from: classes4.dex */
public final class vj5 implements sz {
    public final void a(Context context) {
        if (PhoenixApplication.B().x().h0()) {
            AppsUploadUtils.m(context, eb8.g(PhoenixApplication.y()), PhoenixApplication.B().E());
        } else {
            AppsUploadUtils.c(context);
        }
    }

    public final void b() {
        p71.d("device_memory", DeviceUtil.f(PhoenixApplication.y()));
        p71.c("device_grade", DeviceUtil.c(PhoenixApplication.y()).getValue());
    }

    @Override // java.lang.Runnable
    public void run() {
        Context y = PhoenixApplication.y();
        ap7.n();
        Config.R2();
        LockManager.a.w();
        dr1.A();
        AlarmService.m(y, "APPLICATION_START", com.snaptube.premium.alarm.AlarmService.class);
        PhoenixApplication.H().n(y);
        new com.snaptube.taskManager.d(y).w();
        ClipMonitorService.j(y);
        cr3.e(y, "context");
        a(y);
        ApkManager.b.a().i();
        CleanWorkManager.a.a();
        DownloadRootDirStore.a.z();
        SnaptubeTrackingManager.j();
        b();
    }

    @Override // o.vg3
    public String tag() {
        return "OtherInitTask";
    }

    @Override // o.vg3
    public Policy x() {
        return sz.a.a(this);
    }
}
