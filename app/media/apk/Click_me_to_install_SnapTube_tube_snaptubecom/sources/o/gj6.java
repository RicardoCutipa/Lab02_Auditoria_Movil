package o;

import android.text.TextUtils;
import com.snaptube.player_guide.strategy.model.AppRes;
import com.wandoujia.base.config.GlobalConfig;
import java.util.Map;
/* loaded from: classes3.dex */
public final class gj6 {
    public static final gj6 a = new gj6();

    public static final com.snaptube.player_guide.resAction.d a(AppRes appRes, Map map, boolean z) {
        cr3.f(appRes, "appRes");
        if (!appRes.isEnabled || appRes.getBaseInfo() == null || TextUtils.isEmpty(appRes.getBaseInfo().a)) {
            return null;
        }
        if (ho3.k(GlobalConfig.getAppContext(), appRes.getBaseInfo().a)) {
            return new k5(appRes, map, z);
        }
        if (a.c(appRes)) {
            return b(appRes.getGuideTask().k, appRes, map, z);
        }
        return b(appRes.getGuideTask().a, appRes, map, z);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0092 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0093 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.snaptube.player_guide.resAction.d b(java.lang.String r1, com.snaptube.player_guide.strategy.model.AppRes r2, java.util.Map r3, boolean r4) {
        /*
            if (r1 == 0) goto L87
            int r0 = r1.hashCode()
            switch(r0) {
                case -1371552800: goto L78;
                case 3305: goto L69;
                case 96796: goto L5a;
                case 116079: goto L4b;
                case 65428978: goto L3c;
                case 621266602: goto L2d;
                case 697390446: goto L1c;
                case 1363342074: goto Lb;
                default: goto L9;
            }
        L9:
            goto L87
        Lb:
            java.lang.String r0 = "apk_preferred_url_gp"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L15
            goto L87
        L15:
            o.ml r1 = new o.ml
            r1.<init>(r2, r3, r4)
            goto L8c
        L1c:
            java.lang.String r0 = "apk_common"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L26
            goto L87
        L26:
            com.snaptube.player_guide.resAction.a r1 = new com.snaptube.player_guide.resAction.a
            r1.<init>(r2, r3, r4)
            goto L8c
        L2d:
            java.lang.String r0 = "apk_preferred_gp"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L36
            goto L87
        L36:
            com.snaptube.player_guide.resAction.b r1 = new com.snaptube.player_guide.resAction.b
            r1.<init>(r2, r3, r4)
            goto L8c
        L3c:
            java.lang.String r0 = "guide_page"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L45
            goto L87
        L45:
            o.s03 r1 = new o.s03
            r1.<init>(r2, r3, r4)
            goto L8c
        L4b:
            java.lang.String r0 = "url"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L54
            goto L87
        L54:
            com.snaptube.player_guide.resAction.WebResAction r1 = new com.snaptube.player_guide.resAction.WebResAction
            r1.<init>(r2, r3, r4)
            goto L8c
        L5a:
            java.lang.String r0 = "apk"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L63
            goto L87
        L63:
            com.snaptube.player_guide.resAction.ApkResAction r1 = new com.snaptube.player_guide.resAction.ApkResAction
            r1.<init>(r2, r3, r4)
            goto L8c
        L69:
            java.lang.String r0 = "gp"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L72
            goto L87
        L72:
            o.bz2 r1 = new o.bz2
            r1.<init>(r2, r3, r4)
            goto L8c
        L78:
            java.lang.String r0 = "ad_guide"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L81
            goto L87
        L81:
            o.o9 r1 = new o.o9
            r1.<init>(r2, r3, r4)
            goto L8c
        L87:
            o.bz2 r1 = new o.bz2
            r1.<init>(r2, r3, r4)
        L8c:
            boolean r2 = r1.k()
            if (r2 == 0) goto L93
            return r1
        L93:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: o.gj6.b(java.lang.String, com.snaptube.player_guide.strategy.model.AppRes, java.util.Map, boolean):com.snaptube.player_guide.resAction.d");
    }

    public final boolean c(AppRes appRes) {
        if (cr3.a("gp", appRes.getGuideTask().a) && ((!zy2.a(GlobalConfig.getAppContext()) || !zy2.b(GlobalConfig.getAppContext())) && !TextUtils.isEmpty(appRes.getGuideTask().k))) {
            return true;
        }
        return false;
    }
}
