package o;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.fragment.moweb.moutils.WebOuterJumpData;
import java.util.List;
/* loaded from: classes4.dex */
public abstract class wj5 {
    public static final String a(Context context, List list) {
        cr3.f(context, "context");
        if (list == null) {
            list = vu0.m("com.android.chrome", "com.sec.android.app.sbrowser", "org.mozilla.firefox", "com.android.browser");
        }
        for (String str : list) {
            if (ho3.k(context, str)) {
                return str;
            }
        }
        return null;
    }

    public static final String b(Intent intent) {
        cr3.f(intent, "intent");
        String str = intent.getPackage();
        if (str != null) {
            return str;
        }
        ComponentName component = intent.getComponent();
        if (component != null) {
            return component.getPackageName();
        }
        return null;
    }

    public static final WebOuterJumpData c() {
        WebOuterJumpData t2 = Config.t2();
        if (t2 == null) {
            return new WebOuterJumpData(vu0.m("com.android.chrome", "com.sec.android.app.sbrowser", "org.mozilla.firefox", "com.android.browser"), vu0.m("mobiuhome.com", "snapgoto.com", "funsapce.com", "gowantgo.com", "larkgame.com"));
        }
        return t2;
    }

    public static final boolean d(Context context, Intent intent) {
        cr3.f(context, "context");
        cr3.f(intent, "intent");
        String b = b(intent);
        if (b != null && !cr3.a(b, context.getPackageName())) {
            if (!ho3.k(context, b)) {
                intent.setPackage(null);
            }
            return NavigationManager.q1(context, intent);
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0029, code lost:
        if (o.cr3.a("https", r2) != false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean e(android.content.Context r4, java.lang.String r5) {
        /*
            r0 = 0
            if (r4 == 0) goto L57
            if (r5 != 0) goto L6
            goto L57
        L6:
            android.net.Uri r5 = android.net.Uri.parse(r5)     // Catch: java.lang.Exception -> L14
            java.lang.String r1 = "http"
            r2 = 0
            if (r5 == 0) goto L16
            java.lang.String r3 = r5.getScheme()     // Catch: java.lang.Exception -> L14
            goto L17
        L14:
            r4 = move-exception
            goto L54
        L16:
            r3 = r2
        L17:
            boolean r1 = o.cr3.a(r1, r3)     // Catch: java.lang.Exception -> L14
            if (r1 != 0) goto L2b
            java.lang.String r1 = "https"
            if (r5 == 0) goto L25
            java.lang.String r2 = r5.getScheme()     // Catch: java.lang.Exception -> L14
        L25:
            boolean r1 = o.cr3.a(r1, r2)     // Catch: java.lang.Exception -> L14
            if (r1 == 0) goto L57
        L2b:
            com.snaptube.premium.fragment.moweb.moutils.WebOuterJumpData r1 = c()     // Catch: java.lang.Exception -> L14
            java.lang.String r2 = r5.getHost()     // Catch: java.lang.Exception -> L14
            java.util.List r3 = r1.getHostWhiteList()     // Catch: java.lang.Exception -> L14
            boolean r2 = f(r2, r3)     // Catch: java.lang.Exception -> L14
            if (r2 == 0) goto L57
            java.util.List r1 = r1.getBrowserList()     // Catch: java.lang.Exception -> L14
            java.lang.String r1 = a(r4, r1)     // Catch: java.lang.Exception -> L14
            android.content.Intent r2 = new android.content.Intent     // Catch: java.lang.Exception -> L14
            java.lang.String r3 = "android.intent.action.VIEW"
            r2.<init>(r3, r5)     // Catch: java.lang.Exception -> L14
            r2.setPackage(r1)     // Catch: java.lang.Exception -> L14
            boolean r4 = com.snaptube.premium.NavigationManager.q1(r4, r2)     // Catch: java.lang.Exception -> L14
            return r4
        L54:
            com.snaptube.util.ProductionEnv.throwExceptForDebugging(r4)
        L57:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o.wj5.e(android.content.Context, java.lang.String):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean f(java.lang.String r4, java.util.List r5) {
        /*
            r0 = 0
            if (r4 == 0) goto L25
            if (r5 != 0) goto L6
            goto L25
        L6:
            java.util.Iterator r5 = r5.iterator()
        La:
            boolean r1 = r5.hasNext()
            r2 = 1
            if (r1 == 0) goto L24
            java.lang.Object r1 = r5.next()
            java.lang.String r1 = (java.lang.String) r1
            boolean r3 = o.cr3.a(r4, r1)
            if (r3 != 0) goto L23
            boolean r1 = o.wq7.v(r4, r1, r2)
            if (r1 == 0) goto La
        L23:
            return r0
        L24:
            return r2
        L25:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o.wj5.f(java.lang.String, java.util.List):boolean");
    }
}
