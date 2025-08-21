package com.snaptube.premium.playback.window;

import android.app.Activity;
import android.content.Intent;
import com.snaptube.exoplayer.impl.VideoPlayInfo;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.dialog.WindowPermissionActivity;
import com.snaptube.premium.utils.WindowPlayUtils;
import com.wandoujia.base.config.GlobalConfig;
import o.cr3;
import o.ic3;
import o.sa3;
import o.vp3;
/* loaded from: classes4.dex */
public final class d {
    public static final d a = new d();

    /* loaded from: classes4.dex */
    public static final class a implements WindowPlayUtils.d {
        public final /* synthetic */ sa3 a;
        public final /* synthetic */ ic3 b;
        public final /* synthetic */ Activity c;

        public a(sa3 sa3Var, ic3 ic3Var, Activity activity) {
            this.a = sa3Var;
            this.b = ic3Var;
            this.c = activity;
        }

        @Override // com.snaptube.premium.utils.WindowPlayUtils.d
        public void a(Intent intent) {
            cr3.f(intent, "i");
            sa3.a.a(this.a, this.b, intent, false, 4, null);
            WindowPlaybackService.e.c(this.c, intent);
        }

        @Override // com.snaptube.premium.utils.WindowPlayUtils.d
        public void b() {
        }
    }

    public final boolean a() {
        if (b()) {
            return Config.V3();
        }
        if (Config.V3() && WindowPlayUtils.getUserSwitch()) {
            return true;
        }
        return false;
    }

    public final boolean b() {
        return GlobalConfig.isWindowPlayerOptimizeEnabled();
    }

    public final void c(Activity activity, VideoPlayInfo videoPlayInfo, sa3 sa3Var, ic3 ic3Var) {
        cr3.f(activity, "context");
        cr3.f(videoPlayInfo, "info");
        cr3.f(sa3Var, "controller");
        cr3.f(ic3Var, "mediaContainer");
        if (b()) {
            Intent c = vp3.c(videoPlayInfo.videoDetailInfo);
            cr3.e(c, "buildVideoIntent(info.videoDetailInfo)");
            c.putExtra("key.from", "Minify");
            if (WindowPlayUtils.e() && Config.N2()) {
                sa3Var.c0(ic3Var, c, false);
                WindowPlaybackService.e.c(activity, c);
                return;
            }
            sa3Var.c0(ic3Var, c, true);
            c.setClass(activity, WindowPermissionActivity.class);
            NavigationManager.q1(activity, c);
            return;
        }
        WindowPlayUtils.n("Minify", activity, videoPlayInfo, new a(sa3Var, ic3Var, activity));
    }

    public final boolean d() {
        return GlobalConfig.shouldEvokeWindowPlayerWhenUserLeaveApp();
    }
}
