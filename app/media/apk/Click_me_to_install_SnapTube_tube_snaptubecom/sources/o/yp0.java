package o;

import com.mobiuspace.framework.launchconductor.Policy;
import com.snaptube.premium.configs.Config;
import com.wandoujia.base.config.GlobalConfig;
import o.sz;
/* loaded from: classes4.dex */
public final class yp0 implements sz {
    public final void a() {
        xp0.j0(Config.P0());
        xp0.o0(Config.E1());
        xp0.k0(Config.Q0());
        xp0.m0(Config.d1());
        xp0.q0(Config.y4());
        xp0.f0(Config.n0());
        GlobalConfig.getAppContext().getSharedPreferences("clean_content_sp", 0).edit().putBoolean("key.clean_android_11_enable", GlobalConfig.getCleanAppCacheEnable()).putLong("key.foreground_scan_time", GlobalConfig.getForegroundScanTime()).apply();
    }

    @Override // java.lang.Runnable
    public void run() {
        a();
    }

    @Override // o.vg3
    public String tag() {
        return "CleanConfigInitTask";
    }

    @Override // o.vg3
    public Policy x() {
        return sz.a.a(this);
    }
}
