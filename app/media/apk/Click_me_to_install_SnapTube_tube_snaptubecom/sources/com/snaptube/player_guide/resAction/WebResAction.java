package com.snaptube.player_guide.resAction;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.webkit.URLUtil;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.core.app.NotificationCompat;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.player_guide.resAction.WebResAction;
import com.snaptube.player_guide.strategy.model.AppRes;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.RxBus;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Ref$ObjectRef;
import o.cr3;
import o.dd8;
import o.ee5;
import o.fb1;
import o.g6;
import o.m03;
import o.nb7;
import o.nf1;
import o.pu6;
import o.q18;
import o.q48;
import o.vu2;
import o.w3;
import o.x13;
import o.x6;
import o.yh;
import o.z35;
import o.zf3;
/* loaded from: classes3.dex */
public class WebResAction extends d {
    public static final a m = new a(null);
    public final AppRes i;
    public final boolean j;
    public ee5 k;
    public zf3 l;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebResAction(AppRes appRes, Map map, boolean z) {
        super(appRes, map, z);
        cr3.f(appRes, "appRes");
        this.i = appRes;
        this.j = z;
        com.snaptube.premium.app.a aVar = (com.snaptube.premium.app.a) fb1.a(GlobalConfig.getAppContext());
        ee5 Y = aVar.Y();
        cr3.e(Y, "appComponent.appHttpClient()");
        this.k = Y;
        zf3 K0 = aVar.K0();
        cr3.e(K0, "appComponent.sensorsTracker()");
        this.l = K0;
    }

    public static final void A(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void B(WebResAction webResAction, String str, long j, final Context context, final Ref$ObjectRef ref$ObjectRef, Throwable th) {
        cr3.f(webResAction, "this$0");
        cr3.f(str, "$url");
        cr3.f(context, "$context");
        cr3.f(ref$ObjectRef, "$progressDialog");
        webResAction.D("fail", str, (System.currentTimeMillis() - j) / 1000, th.toString(), th.getClass().getName());
        ProductionEnv.debugLog("ResWebAction", "error " + th);
        RxBus.d().f(1212);
        q18.c(new Runnable() { // from class: o.uy8
            @Override // java.lang.Runnable
            public final void run() {
                WebResAction.C(context, ref$ObjectRef);
            }
        });
    }

    public static final void C(Context context, Ref$ObjectRef ref$ObjectRef) {
        cr3.f(context, "$context");
        cr3.f(ref$ObjectRef, "$progressDialog");
        q48.l(context, R.string.network_check_tips2);
        nb7 nb7Var = (nb7) ref$ObjectRef.element;
        if (nb7Var != null) {
            nb7Var.c();
        }
    }

    public static /* synthetic */ void E(WebResAction webResAction, String str, String str2, long j, String str3, String str4, int i, Object obj) {
        String str5;
        String str6;
        if (obj == null) {
            if ((i & 4) != 0) {
                j = 0;
            }
            long j2 = j;
            if ((i & 8) != 0) {
                str5 = null;
            } else {
                str5 = str3;
            }
            if ((i & 16) != 0) {
                str6 = null;
            } else {
                str6 = str4;
            }
            webResAction.D(str, str2, j2, str5, str6);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: report");
    }

    public static final String z(WebResAction webResAction, String str) {
        cr3.f(webResAction, "this$0");
        cr3.f(str, "$url");
        return x13.a(webResAction.k, str);
    }

    public final void D(String str, String str2, long j, String str3, String str4) {
        cr3.f(str, "action");
        cr3.f(str2, "url");
        this.l.g(new ReportPropertyBuilder().setEventName("SilentAccess").setAction(str).setProperty("url", str2).setProperty(IntentUtil.DURATION, Long.valueOf(j)).setProperty("error", str3).setProperty("error_no", str4));
    }

    @Override // com.snaptube.player_guide.resAction.d
    public boolean k() {
        if (super.k() && this.i.getGuideTask() != null && URLUtil.isValidUrl(this.i.getGuideTask().g)) {
            return true;
        }
        return false;
    }

    @Override // com.snaptube.player_guide.resAction.d
    public boolean l(Context context) {
        int i;
        cr3.f(context, "context");
        if (super.l(context)) {
            return true;
        }
        r(context);
        if (m03.N(e(this.i.getGuideTask().g, context))) {
            return true;
        }
        AppRes.d launch = this.i.getLaunch();
        if (launch != null && launch.g) {
            i = 2;
        } else {
            i = 1;
        }
        String str = this.i.getGuideTask().h;
        if (str != null) {
            switch (str.hashCode()) {
                case -1581360697:
                    if (str.equals("custom_tab")) {
                        String str2 = this.i.getGuideTask().g;
                        cr3.e(str2, "appRes.guideTask.webUrl");
                        x(context, str2, i);
                        return true;
                    }
                    break;
                case -1183789060:
                    if (str.equals("inside")) {
                        NavigationManager.V0(context, e(this.i.getGuideTask().g, context), i);
                        return true;
                    }
                    break;
                case -1106037339:
                    if (str.equals("outside")) {
                        return NavigationManager.Z0(context, e(this.i.getGuideTask().g, context), i);
                    }
                    break;
                case -902327211:
                    if (str.equals(NotificationCompat.GROUP_KEY_SILENT)) {
                        y(context, i);
                        return true;
                    }
                    break;
            }
        }
        NavigationManager.Z0(context, this.i.getGuideTask().g, i);
        return true;
    }

    public final void x(Context context, String str, int i) {
        dd8 dd8Var;
        Activity c = x6.c();
        if (c != null) {
            CustomTabsIntent a2 = new CustomTabsIntent.d().b(2).d(false).a();
            cr3.e(a2, "Builder()\n        .setCl…d(false)\n        .build()");
            Uri parse = Uri.parse(str);
            cr3.e(parse, "parse(this)");
            a2.a(c, parse);
            dd8Var = dd8.a;
        } else {
            dd8Var = null;
        }
        if (dd8Var == null) {
            NavigationManager.V0(context, str, i);
        }
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [T, o.nb7] */
    public final void y(final Context context, final int i) {
        String str;
        if (!z35.B(context)) {
            q48.l(context, R.string.no_network_tips2);
            return;
        }
        Map h = h();
        if (h != null) {
            str = (String) h.get("HIDE_LOADING_TAG");
        } else {
            str = null;
        }
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        if (!"HIDE_LOADING".equals(str)) {
            ?? nb7Var = new nb7(g6.d(), null, false);
            ref$ObjectRef.element = nb7Var;
            nb7Var.d();
        }
        final String e = e(this.i.getGuideTask().g, context);
        E(this, "start", e, 0L, null, null, 28, null);
        final long currentTimeMillis = System.currentTimeMillis();
        rx.c I0 = rx.c.K(new Callable() { // from class: o.ry8
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String z;
                z = WebResAction.z(WebResAction.this, e);
                return z;
            }
        }).x0(pu6.d()).W(yh.c()).I0(10L, TimeUnit.SECONDS);
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.player_guide.resAction.WebResAction$openUrlBySilent$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return dd8.a;
            }

            public final void invoke(String str2) {
                AppRes appRes;
                appRes = WebResAction.this.i;
                if (appRes.isEnabled) {
                    ProductionEnv.debugLog("ResWebAction", "next called  " + str2 + " ");
                    NavigationManager.e0(context, Uri.parse(str2), i);
                    WebResAction.E(WebResAction.this, "ok", e, (System.currentTimeMillis() - currentTimeMillis) / ((long) 1000), null, null, 24, null);
                    RxBus.d().f(1211);
                }
                nb7 nb7Var2 = ref$ObjectRef.element;
                if (nb7Var2 != null) {
                    nb7Var2.c();
                }
            }
        };
        I0.s0(new w3() { // from class: o.sy8
            @Override // o.w3
            public final void call(Object obj) {
                WebResAction.A(vu2.this, obj);
            }
        }, new w3() { // from class: o.ty8
            @Override // o.w3
            public final void call(Object obj) {
                WebResAction.B(WebResAction.this, e, currentTimeMillis, context, ref$ObjectRef, (Throwable) obj);
            }
        });
    }
}
