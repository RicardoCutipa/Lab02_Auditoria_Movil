package o;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.snaptube.exoplayer.impl.ThirdPartyVideo;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.player_guide.IPlayerGuide;
import com.snaptube.player_guide.IPlayerGuideConfig;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.titan.TitanConsts;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Pattern;
import javax.inject.Inject;
import o.qo8;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public final class tl8 {
    public static final b f = new b(null);
    public static a g = new a();
    public final Context a;
    public final Fragment b;
    public final IPlayerGuide c;
    @Inject
    public wc3 d;
    public final String e;

    /* loaded from: classes3.dex */
    public static final class a {
        public Intent a;

        public final Intent a() {
            return this.a;
        }
    }

    /* loaded from: classes3.dex */
    public static final class b {
        public b() {
        }

        public final void a() {
            t77.g("key.play_guide_install_success_times");
        }

        public final a b() {
            return tl8.g;
        }

        public final String c(String str) {
            cr3.f(str, "appName");
            return str + "_guide_install_times";
        }

        public final String d(String str) {
            cr3.f(str, "appName");
            return str + "_launch_times";
        }

        public /* synthetic */ b(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public interface c {
        void l(tl8 tl8Var);
    }

    public tl8(Context context, Fragment fragment) {
        cr3.f(context, "mContext");
        cr3.f(fragment, "mFragment");
        this.a = context;
        this.b = fragment;
        IPlayerGuide M0 = ((j10) fb1.a(context.getApplicationContext())).M0();
        cr3.e(M0, "get<BaseAppDependencies>…ionContext).playerGuide()");
        this.c = M0;
        ((c) fb1.c(context.getApplicationContext())).l(this);
        this.e = "start_";
    }

    public static /* synthetic */ Map e(tl8 tl8Var, VideoDetailInfo videoDetailInfo, Map map, int i, Object obj) {
        if ((i & 2) != 0) {
            map = null;
        }
        return tl8Var.d(videoDetailInfo, map);
    }

    public static /* synthetic */ boolean g(tl8 tl8Var, VideoDetailInfo videoDetailInfo, String str, Map map, String str2, Map map2, w03 w03Var, View view, int i, Object obj) {
        Map map3;
        String str3;
        Map map4;
        w03 w03Var2;
        View view2;
        if ((i & 4) != 0) {
            map3 = null;
        } else {
            map3 = map;
        }
        if ((i & 8) != 0) {
            str3 = PlayerGuideAdPos.PARENT_IMMERSIVE_INTERACTION;
        } else {
            str3 = str2;
        }
        if ((i & 16) != 0) {
            map4 = null;
        } else {
            map4 = map2;
        }
        if ((i & 32) != 0) {
            w03Var2 = null;
        } else {
            w03Var2 = w03Var;
        }
        if ((i & 64) != 0) {
            view2 = null;
        } else {
            view2 = view;
        }
        return tl8Var.f(videoDetailInfo, str, map3, str3, map4, w03Var2, view2);
    }

    public static /* synthetic */ boolean i(tl8 tl8Var, VideoDetailInfo videoDetailInfo, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = PlayerGuideAdPos.IMMERSIVE_PLAYABLE_PLAY;
        }
        return tl8Var.h(videoDetailInfo, str);
    }

    public static /* synthetic */ boolean m(tl8 tl8Var, VideoDetailInfo videoDetailInfo, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = PlayerGuideAdPos.IMMERSIVE_PLAYABLE_PLAY;
        }
        return tl8Var.l(videoDetailInfo, str);
    }

    public static /* synthetic */ boolean q(tl8 tl8Var, VideoDetailInfo videoDetailInfo, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return tl8Var.p(videoDetailInfo, z);
    }

    public final String b(VideoDetailInfo videoDetailInfo) {
        ThirdPartyVideo thirdPartyVideo;
        if (videoDetailInfo != null && (thirdPartyVideo = videoDetailInfo.X) != null) {
            return thirdPartyVideo.getAppName();
        }
        return null;
    }

    public final String c(VideoDetailInfo videoDetailInfo) {
        ThirdPartyVideo thirdPartyVideo;
        if (videoDetailInfo != null && (thirdPartyVideo = videoDetailInfo.X) != null) {
            return thirdPartyVideo.getPackageName();
        }
        return null;
    }

    public final Map d(VideoDetailInfo videoDetailInfo, Map map) {
        Map<String, String> placeholders;
        HashMap hashMap = new HashMap();
        if (videoDetailInfo == null) {
            return hashMap;
        }
        try {
            JSONObject jSONObject = new JSONObject(videoDetailInfo.r);
            Iterator<String> keys = jSONObject.keys();
            cr3.e(keys, "meta.keys()");
            while (keys.hasNext()) {
                String next = keys.next();
                cr3.e(next, "it");
                String optString = jSONObject.optString(next);
                cr3.e(optString, "meta.optString(it)");
                hashMap.put(next, optString);
            }
            String appName = videoDetailInfo.X.getAppName();
            cr3.e(appName, "videoDetail.thirdPartyVideo.appName");
            hashMap.put("content_source", appName);
        } catch (Exception unused) {
        }
        if (map != null) {
            hashMap.putAll(map);
        }
        ThirdPartyVideo thirdPartyVideo = videoDetailInfo.X;
        if (thirdPartyVideo != null && (placeholders = thirdPartyVideo.getPlaceholders()) != null) {
            hashMap.putAll(placeholders);
        }
        return hashMap;
    }

    public final boolean f(VideoDetailInfo videoDetailInfo, String str, Map map, String str2, Map map2, w03 w03Var, View view) {
        Integer d;
        cr3.f(str, "baseAdPosName");
        cr3.f(str2, "parentAdPosName");
        String str3 = null;
        if (q(this, videoDetailInfo, false, 2, null) || videoDetailInfo == null) {
            return false;
        }
        String b2 = b(videoDetailInfo);
        PlayerGuideAdPos playerGuideAdPos = new PlayerGuideAdPos(str + b2, str2);
        if (!this.c.v(playerGuideAdPos)) {
            return false;
        }
        if (TextUtils.equals(str, PlayerGuideAdPos.IMMERSIVE_PLAYABLE_DOWNLOAD) && (d = com.snaptube.player_guide.h.d(this.c.c().g(playerGuideAdPos), IPlayerGuideConfig.Key.DOWNLOAD_GUIDE_TYPE.getName(), 0)) != null && d.intValue() == 1) {
            Context appContext = GlobalConfig.getAppContext();
            cr3.e(appContext, "getAppContext()");
            ThirdPartyVideo thirdPartyVideo = videoDetailInfo.X;
            if (thirdPartyVideo != null) {
                str3 = thirdPartyVideo.getPackageName();
            }
            if (ej2.a(appContext, str3)) {
                return false;
            }
        }
        return this.c.l(playerGuideAdPos, new u03(d(videoDetailInfo, map), map2, w03Var, view));
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0023, code lost:
        if (o.ej2.a(r0, c(r7)) == false) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean h(com.snaptube.exoplayer.impl.VideoDetailInfo r7, java.lang.String r8) {
        /*
            r6 = this;
            java.lang.String r0 = "baseAdPosName"
            o.cr3.f(r8, r0)
            java.lang.String r0 = r6.b(r7)
            boolean r0 = com.snaptube.mixed_list.util.FilterAppNameUtils.q(r0)
            r1 = 2
            r2 = 0
            r3 = 0
            if (r0 == 0) goto L25
            android.content.Context r0 = com.wandoujia.base.config.GlobalConfig.getAppContext()
            java.lang.String r4 = "getAppContext()"
            o.cr3.e(r0, r4)
            java.lang.String r4 = r6.c(r7)
            boolean r0 = o.ej2.a(r0, r4)
            if (r0 != 0) goto L2c
        L25:
            boolean r0 = m(r6, r7, r3, r1, r3)
            if (r0 != 0) goto L2c
            return r2
        L2c:
            com.snaptube.player_guide.PlayerGuideAdPos r0 = new com.snaptube.player_guide.PlayerGuideAdPos
            java.lang.String r4 = r6.b(r7)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r8)
            r5.append(r4)
            java.lang.String r8 = r5.toString()
            java.lang.String r4 = "adpos_immersive_play"
            r0.<init>(r8, r4)
            com.snaptube.player_guide.IPlayerGuide r8 = r6.c
            boolean r8 = r8.v(r0)
            if (r8 != 0) goto L4f
            return r2
        L4f:
            com.snaptube.player_guide.IPlayerGuide r8 = r6.c
            boolean r8 = r8.n(r0)
            if (r8 != 0) goto L6e
            boolean r8 = r6.n(r0)
            if (r8 == 0) goto L5e
            return r2
        L5e:
            com.snaptube.player_guide.IPlayerGuide r8 = r6.c
            java.util.Map r7 = e(r6, r7, r3, r1, r3)
            boolean r7 = r8.w(r0, r7)
            if (r7 == 0) goto L6d
            r6.r(r0)
        L6d:
            return r7
        L6e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: o.tl8.h(com.snaptube.exoplayer.impl.VideoDetailInfo, java.lang.String):boolean");
    }

    public final boolean j() {
        return cj0.k(this.a).h(TitanConsts.Component.PAID_LICENSE);
    }

    public final boolean k() {
        if (t77.c("key.play_guide_install_success_times", 0, 2, null) < GlobalConfig.getPlayGuideSuccessMaxTimesPerDay()) {
            return false;
        }
        return true;
    }

    public final boolean l(VideoDetailInfo videoDetailInfo, String str) {
        cr3.f(str, "baseAdPosName");
        if (videoDetailInfo == null) {
            return false;
        }
        String b2 = b(videoDetailInfo);
        PlayerGuideAdPos playerGuideAdPos = new PlayerGuideAdPos(str + b2, PlayerGuideAdPos.PARENT_IMMERSIVE_PLAY);
        if (o(videoDetailInfo, playerGuideAdPos)) {
            ProductionEnv.debugLog("VideoAppGuidePresenter", "skip guide");
            return false;
        }
        if (k()) {
            Context appContext = GlobalConfig.getAppContext();
            cr3.e(appContext, "getAppContext()");
            if (!ej2.a(appContext, c(videoDetailInfo))) {
                return false;
            }
        }
        return this.c.v(playerGuideAdPos);
    }

    public final boolean n(PlayerGuideAdPos playerGuideAdPos) {
        if (!this.c.b(playerGuideAdPos)) {
            return false;
        }
        Integer d = com.snaptube.player_guide.h.d(this.c.c().g(playerGuideAdPos), IPlayerGuideConfig.Key.MAX_TIMES_GUIDE_LAUNCH.getName(), -1);
        if (d != null && d.intValue() == -1) {
            return false;
        }
        String g2 = com.snaptube.player_guide.h.g(this.c.c().g(playerGuideAdPos), IPlayerGuideConfig.Key.APP_NAME.getName(), "");
        int b2 = t77.b(g2 + "_launch_times", 0);
        cr3.e(d, "maxGuideTimes");
        if (b2 < d.intValue()) {
            return false;
        }
        return true;
    }

    public final boolean o(VideoDetailInfo videoDetailInfo, PlayerGuideAdPos playerGuideAdPos) {
        Integer d;
        String str;
        if (p(videoDetailInfo, true)) {
            return true;
        }
        String c2 = c(videoDetailInfo);
        if (ej2.a(this.a, c2)) {
            d = com.snaptube.player_guide.h.d(this.c.c().g(playerGuideAdPos), IPlayerGuideConfig.Key.APP_AFTER_INSTALLED_GUIDE_COUNT.getName(), 0);
        } else {
            d = com.snaptube.player_guide.h.d(this.c.c().g(playerGuideAdPos), IPlayerGuideConfig.Key.APP_GUIDE_COUNT.getName(), 5);
        }
        String str2 = null;
        String g2 = com.snaptube.player_guide.h.g(this.c.c().g(playerGuideAdPos), IPlayerGuideConfig.Key.APP_GUIDE_COUNT_REGEX.getName(), null);
        if (d != null && d.intValue() == 0 && TextUtils.isEmpty(g2)) {
            return false;
        }
        qo8.a aVar = qo8.c;
        qo8 a2 = aVar.a();
        cr3.e(d, "maxCount");
        int intValue = d.intValue();
        if (videoDetailInfo != null) {
            str = videoDetailInfo.n;
        } else {
            str = null;
        }
        boolean d2 = a2.d(c2, intValue, g2, str);
        if (d2) {
            qo8 a3 = aVar.a();
            if (videoDetailInfo != null) {
                str2 = videoDetailInfo.n;
            }
            a3.e(str2, c2, true);
        }
        return !d2;
    }

    public final boolean p(VideoDetailInfo videoDetailInfo, boolean z) {
        String str;
        if (videoDetailInfo != null && (str = videoDetailInfo.g) != null) {
            try {
                if (Pattern.matches(GlobalConfig.getPushPosRegex(), str) || z) {
                    return true;
                }
                if (Pattern.matches(GlobalConfig.getIgnoreGuidePosRegex(), str)) {
                    return true;
                }
            } catch (Exception e) {
                ProductionEnv.logException("match ad pos regex exception", e);
            }
        }
        if (j()) {
            return true;
        }
        return false;
    }

    public final void r(PlayerGuideAdPos playerGuideAdPos) {
        String g2 = com.snaptube.player_guide.h.g(this.c.c().g(playerGuideAdPos), IPlayerGuideConfig.Key.APP_NAME.getName(), "");
        if (this.c.b(playerGuideAdPos)) {
            b bVar = f;
            cr3.e(g2, "appName");
            t77.g(bVar.d(g2));
            return;
        }
        b bVar2 = f;
        cr3.e(g2, "appName");
        t77.g(bVar2.c(g2));
    }
}
