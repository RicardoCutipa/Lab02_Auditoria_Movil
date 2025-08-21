package com.snaptube.playerv2;

import android.content.Context;
import com.snaptube.exoplayer.impl.VideoPlayInfo;
import com.snaptube.playerv2.player.IPlayer;
import com.snaptube.playerv2.player.WebViewPlayerImpl;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import kotlin.b;
import o.cr3;
import o.f72;
import o.i14;
import o.tu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public final class OnlinePlayerProvider {
    public static IPlayer b;
    public static volatile IPlayer c;
    public static final OnlinePlayerProvider a = new OnlinePlayerProvider();
    public static final i14 d = b.b(new tu2() { // from class: com.snaptube.playerv2.OnlinePlayerProvider$mWebViewPlayer$2
        @Override // o.tu2
        @NotNull
        public final IPlayer invoke() {
            return WebViewPlayerImpl.C.a();
        }
    });

    public static final IPlayer d(boolean z) {
        if (z) {
            f72.a aVar = f72.g;
            Context appContext = GlobalConfig.getAppContext();
            cr3.e(appContext, "getAppContext()");
            return aVar.a(appContext, true);
        }
        return a.a();
    }

    public final IPlayer a() {
        IPlayer iPlayer = c;
        if (iPlayer == null) {
            synchronized (this) {
                iPlayer = c;
                if (iPlayer == null) {
                    f72.a aVar = f72.g;
                    Context appContext = GlobalConfig.getAppContext();
                    cr3.e(appContext, "getAppContext()");
                    iPlayer = f72.a.b(aVar, appContext, false, 2, null);
                    c = iPlayer;
                }
            }
        }
        return iPlayer;
    }

    public final IPlayer b() {
        return b;
    }

    public final IPlayer c(VideoPlayInfo videoPlayInfo, boolean z) {
        return d(z);
    }

    public final IPlayer e(VideoPlayInfo videoPlayInfo, boolean z) {
        cr3.f(videoPlayInfo, "info");
        IPlayer c2 = c(videoPlayInfo, z);
        if (!z) {
            b = c2;
        }
        return c2;
    }

    public final void f() {
        ProductionEnv.d("OnlinePlayerProvider", "releaseInstancePlayer");
        IPlayer iPlayer = c;
        if (iPlayer != null) {
            iPlayer.release();
        }
        c = null;
        b = null;
    }
}
