package o;

import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.log.LaunchLogger;
import o.dc3;
/* loaded from: classes4.dex */
public final class ob4 implements dc3 {
    @Override // o.dc3
    public void a() {
        bo6.K().h("/ad_splash_launch", null);
    }

    @Override // o.hc3
    public String getName() {
        return dc3.a.a(this);
    }

    @Override // o.dc3
    public void h() {
        LaunchLogger launchLogger = PhoenixApplication.E;
        launchLogger.j("splash_ad_duration");
        launchLogger.C("splash_ad_duration");
    }

    @Override // o.dc3
    public void i(String str) {
        cr3.f(str, "nodeName");
        PhoenixApplication.E.L(str);
    }
}
