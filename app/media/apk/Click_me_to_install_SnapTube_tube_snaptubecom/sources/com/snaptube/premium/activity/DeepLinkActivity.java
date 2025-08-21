package com.snaptube.premium.activity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.base.BaseActivity;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.DeepLinkActivity;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.util.ProductionEnv;
import io.intercom.android.sdk.models.carousel.ActionType;
import net.pubnative.URLDriller;
import o.bk2;
import o.dq3;
import o.e7;
import o.nf3;
import o.sg7;
import o.tg1;
import o.vn5;
/* loaded from: classes3.dex */
public class DeepLinkActivity extends BaseActivity {
    public boolean b = false;
    public nf3 c;

    /* loaded from: classes3.dex */
    public class a implements URLDriller.Listener {
        public final /* synthetic */ Uri a;

        public a(Uri uri) {
            this.a = uri;
        }

        @Override // net.pubnative.URLDriller.Listener
        public void onURLDrillerFail(String str, Exception exc) {
            DeepLinkActivity.this.Z0(this.a);
        }

        @Override // net.pubnative.URLDriller.Listener
        public void onURLDrillerFinish(String str) {
            Uri parse;
            if (TextUtils.isEmpty(str)) {
                parse = this.a;
            } else {
                parse = Uri.parse(str);
            }
            DeepLinkActivity.this.Z0(parse);
        }

        @Override // net.pubnative.URLDriller.Listener
        public void onURLDrillerRedirect(String str) {
        }

        @Override // net.pubnative.URLDriller.Listener
        public void onURLDrillerStart(String str) {
        }
    }

    /* loaded from: classes3.dex */
    public class b implements URLDriller.Listener {
        public b() {
        }

        @Override // net.pubnative.URLDriller.Listener
        public void onURLDrillerFail(String str, Exception exc) {
            NavigationManager.h(DeepLinkActivity.this);
            DeepLinkActivity.this.finish();
        }

        @Override // net.pubnative.URLDriller.Listener
        public void onURLDrillerFinish(String str) {
            DeepLinkActivity.this.T0(str);
        }

        @Override // net.pubnative.URLDriller.Listener
        public void onURLDrillerRedirect(String str) {
        }

        @Override // net.pubnative.URLDriller.Listener
        public void onURLDrillerStart(String str) {
        }
    }

    public final void C0() {
        this.c = ReportPropertyBuilder.e().setEventName("behavior").setAction("deep_link_start");
    }

    public final void D0(Intent intent) {
        this.b = false;
        this.c.setProperty("from_own_channel", Boolean.TRUE);
        if (intent != null && Config.U2()) {
            if (N0(intent)) {
                this.c.reportEvent();
                return;
            }
            Uri data = intent.getData();
            if (data == null) {
                this.c.reportEvent();
                return;
            }
            String host = data.getHost();
            this.c.setProperty(SiteExtractLog.INFO_HOST, host);
            if ("getsnap.link".equals(host)) {
                b1(data);
                return;
            } else {
                Z0(data);
                return;
            }
        }
        this.c.reportEvent();
    }

    public final void E0() {
        String str;
        String g = e7.g(this);
        if (!TextUtils.equals(g, getPackageName())) {
            Intent intent = getIntent();
            if (P0(intent)) {
                str = "larkplayer_search_result";
            } else {
                str = "deep_link_start";
            }
            intent.putExtra("app_start_pos", str);
            intent.putExtra("app_start_pos_new", str);
            intent.putExtra("referrer", g);
            Uri data = intent.getData();
            if (data != null) {
                intent.putExtra("full_url", data.toString());
            }
        }
    }

    public final String G0() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(CampaignEx.JSON_KEY_DEEP_LINK_URL);
        if (this.b) {
            str = "_firebase";
        } else {
            str = "_own";
        }
        sb.append(str);
        return sb.toString();
    }

    /* renamed from: H0 */
    public final void W0(vn5 vn5Var, Intent intent) {
        if (vn5Var != null && vn5Var.a() != null) {
            Uri a2 = vn5Var.a();
            try {
                this.b = true;
                L0(a2);
                this.c.setProperty(SiteExtractLog.INFO_HOST, "snaptube.tv");
                this.c.setProperty("from_own_channel", Boolean.FALSE);
                this.c.reportEvent();
                return;
            } catch (Throwable th) {
                D0(intent);
                ProductionEnv.throwExceptForDebugging(th);
                return;
            }
        }
        D0(intent);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void L0(Uri uri) {
        String host;
        String path;
        String query;
        char c;
        String uri2 = uri.toString();
        String str = "";
        if (uri.getHost() == null) {
            host = "";
        } else {
            host = uri.getHost();
        }
        if (uri.getPath() == null) {
            path = "";
        } else {
            path = uri.getPath();
        }
        if (uri.getQuery() == null) {
            query = "";
        } else {
            query = uri.getQuery();
        }
        this.c.setProperty("url", uri2);
        this.c.setProperty(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, path);
        String c1 = c1(uri, "intent");
        if (!TextUtils.isEmpty(c1)) {
            Intent b2 = dq3.b(c1);
            if (b2 != null) {
                if (b2.resolveActivity(getPackageManager()) != null) {
                    NavigationManager.q1(this, b2);
                } else {
                    NavigationManager.g(this);
                }
            }
            finish();
            return;
        }
        host.hashCode();
        switch (host.hashCode()) {
            case -1836017400:
                if (host.equals("getsnap.link")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -717120305:
                if (host.equals("www.snaptubeapp.com")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 421623479:
                if (host.equals("share.getsnap.link")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                d1(uri2);
                Intent intent = getIntent();
                intent.putExtra("referrer", e7.g(this));
                if (intent.getData() != null) {
                    str = intent.getData().toString();
                }
                intent.putExtra("full_url", str);
                intent.putExtra("app_start_pos", "deep_link_start");
                intent.putExtra("app_start_pos_new", "deep_link_start");
                return;
            case 1:
                this.c.setProperty("arg3", c1(uri, "utm_source"));
                this.c.setProperty("arg4", c1(uri, "utm_campaign"));
                break;
            case 2:
                if (!path.startsWith("/campaigns") && !Config.H4()) {
                    if (path.startsWith("/video") && !TextUtils.isEmpty(query)) {
                        Intent intent2 = new Intent();
                        intent2.addFlags(335544320);
                        intent2.addFlags(335544320);
                        intent2.putExtra("is_back_2_home_page", true);
                        intent2.putExtra("auto_download", false);
                        intent2.putExtra("referrer", e7.g(this));
                        intent2.putExtra("full_url", uri.toString());
                        intent2.putExtra("app_start_pos", "deep_link_start");
                        intent2.putExtra("app_start_pos_new", "deep_link_start");
                        intent2.putExtra(IntentUtil.POS, G0());
                        String c12 = c1(uri, "title");
                        if (!TextUtils.isEmpty(c12)) {
                            intent2.putExtra(IntentUtil.VIDEO_TITLE, c12);
                        }
                        String c13 = c1(uri, "url");
                        if (TextUtils.isEmpty(c13)) {
                            c13 = uri.toString();
                        }
                        NavigationManager.a1(this, c13, "deep_link_start", e7.g(this), G0());
                    }
                } else {
                    NavigationManager.a1(this, uri.toString(), "deep_link_start", e7.g(this), G0());
                }
                finish();
                return;
        }
        Q0();
        finish();
    }

    public final boolean N0(Intent intent) {
        String str;
        String str2;
        if (intent == null) {
            return false;
        }
        String action = intent.getAction();
        if ("android.intent.action.WEB_SEARCH".equals(action)) {
            str = intent.getStringExtra("query");
            str2 = intent.getStringExtra("utm_source");
        } else if ("android.intent.action.VIEW".equals(action)) {
            Uri data = intent.getData();
            if (data == null) {
                return false;
            }
            String c1 = c1(data, "utm_source");
            if (!"larkplayer".equalsIgnoreCase(c1)) {
                return false;
            }
            str = c1(data, "q");
            str2 = c1;
        } else {
            str = null;
            str2 = null;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String str3 = str2 + "_search_result";
        NavigationManager.I0(this, str, "", str3);
        this.c.setProperty("from", str3);
        this.c.setProperty("query", str);
        this.c.setProperty("trigger_pos", action);
        finish();
        return true;
    }

    public final Intent O0(Uri uri) {
        Intent intent = new Intent();
        intent.putExtra(IntentUtil.POS, G0());
        intent.setData(Uri.parse("http://www.snaptubeapp.com" + uri.getPath() + "?" + uri.getEncodedQuery()));
        intent.addFlags(335544320);
        intent.putExtra("app_start_pos_new", "deep_link_start");
        tg1.A(this, intent);
        return intent;
    }

    public final boolean P0(Intent intent) {
        String str;
        String str2;
        if (intent == null) {
            return false;
        }
        String action = intent.getAction();
        if ("android.intent.action.WEB_SEARCH".equals(action)) {
            str = intent.getStringExtra("query");
            str2 = intent.getStringExtra("utm_source");
        } else if ("android.intent.action.VIEW".equals(action)) {
            Uri data = intent.getData();
            if (data == null || data.isOpaque()) {
                return false;
            }
            String c1 = c1(data, "utm_source");
            str = c1(data, "q");
            str2 = c1;
        } else {
            str = null;
            str2 = null;
        }
        if (TextUtils.isEmpty(str) || !"larkplayer".equalsIgnoreCase(str2)) {
            return false;
        }
        return true;
    }

    public final void Q0() {
        String uri;
        try {
            Intent intent = (Intent) getIntent().clone();
            intent.setClass(this, LandingActivity.class);
            intent.putExtra("referrer", e7.g(this));
            if (intent.getData() == null) {
                uri = "";
            } else {
                uri = intent.getData().toString();
            }
            intent.putExtra("full_url", uri);
            intent.putExtra("app_start_pos", "deep_link_start");
            intent.putExtra("app_start_pos_new", "deep_link_start");
            if (TextUtils.isEmpty(intent.getStringExtra(IntentUtil.POS))) {
                intent.putExtra(IntentUtil.POS, G0());
            }
            startActivity(intent);
        } catch (Exception e) {
            ProductionEnv.throwExceptForDebugging(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void T0(java.lang.String r9) {
        /*
            r8 = this;
            java.lang.String r0 = "url"
            r1 = 0
            android.net.Uri r2 = android.net.Uri.parse(r9)     // Catch: java.lang.Exception -> L48
            java.lang.String r3 = r2.getHost()     // Catch: java.lang.Exception -> L48
            java.lang.String r4 = r8.c1(r2, r0)     // Catch: java.lang.Exception -> L48
            java.lang.String r5 = "www.snaptubeapp.com"
            boolean r5 = r5.equalsIgnoreCase(r3)     // Catch: java.lang.Exception -> L48
            r6 = 1
            if (r5 != 0) goto L77
            java.lang.String r5 = "www.snaptube.com"
            boolean r3 = r5.equalsIgnoreCase(r3)     // Catch: java.lang.Exception -> L48
            if (r3 == 0) goto L21
            goto L77
        L21:
            boolean r3 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Exception -> L48
            if (r3 != 0) goto L7b
            boolean r3 = o.hb9.q(r4)     // Catch: java.lang.Exception -> L48
            java.lang.String r5 = "/search_video_play"
            java.lang.String r7 = "intent"
            if (r3 == 0) goto L5b
            android.content.Intent r2 = r8.O0(r2)     // Catch: java.lang.Exception -> L48
            java.lang.String r3 = "playlistUrl"
            r2.putExtra(r3, r4)     // Catch: java.lang.Exception -> L48
            android.net.Uri r3 = r2.getData()     // Catch: java.lang.Exception -> L48
            if (r3 == 0) goto L4a
            android.net.Uri r0 = o.og8.n(r3, r0)     // Catch: java.lang.Exception -> L48
            r2.setData(r0)     // Catch: java.lang.Exception -> L48
            goto L4a
        L48:
            goto L7e
        L4a:
            android.os.Bundle r0 = new android.os.Bundle     // Catch: java.lang.Exception -> L48
            r0.<init>()     // Catch: java.lang.Exception -> L48
            r0.putParcelable(r7, r2)     // Catch: java.lang.Exception -> L48
            com.snaptube.premium.navigator.STNavigator r2 = com.snaptube.premium.navigator.STNavigator.a     // Catch: java.lang.Exception -> L48
            com.snaptube.premium.navigator.LaunchFlag r3 = com.snaptube.premium.navigator.LaunchFlag.SINGLE_TOP     // Catch: java.lang.Exception -> L48
            r2.a(r8, r5, r0, r3)     // Catch: java.lang.Exception -> L48
        L59:
            r1 = 1
            goto L7b
        L5b:
            boolean r0 = o.hb9.t(r4)     // Catch: java.lang.Exception -> L48
            if (r0 == 0) goto L75
            android.content.Intent r0 = r8.O0(r2)     // Catch: java.lang.Exception -> L48
            android.os.Bundle r2 = new android.os.Bundle     // Catch: java.lang.Exception -> L48
            r2.<init>()     // Catch: java.lang.Exception -> L48
            r2.putParcelable(r7, r0)     // Catch: java.lang.Exception -> L48
            com.snaptube.premium.navigator.STNavigator r0 = com.snaptube.premium.navigator.STNavigator.a     // Catch: java.lang.Exception -> L48
            com.snaptube.premium.navigator.LaunchFlag r3 = com.snaptube.premium.navigator.LaunchFlag.SINGLE_TOP     // Catch: java.lang.Exception -> L48
            r0.a(r8, r5, r2, r3)     // Catch: java.lang.Exception -> L48
            goto L59
        L75:
            r9 = r4
            goto L7b
        L77:
            com.snaptube.premium.NavigationManager.h(r8)     // Catch: java.lang.Exception -> L48
            goto L59
        L7b:
            com.snaptube.premium.share.c.l(r9)     // Catch: java.lang.Exception -> L48
        L7e:
            if (r1 != 0) goto L8d
            java.lang.String r0 = o.e7.g(r8)
            java.lang.String r1 = r8.G0()
            java.lang.String r2 = "deep_link_start"
            com.snaptube.premium.NavigationManager.a1(r8, r9, r2, r0, r1)
        L8d:
            r8.finish()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.activity.DeepLinkActivity.T0(java.lang.String):void");
    }

    public final /* synthetic */ void X0(Intent intent, Exception exc) {
        D0(intent);
    }

    public final void Z0(Uri uri) {
        try {
            String c1 = c1(uri, ActionType.LINK);
            if (!TextUtils.isEmpty(c1)) {
                uri = Uri.parse(c1);
            }
            L0(uri);
            this.c.reportEvent();
        } catch (Throwable th) {
            ProductionEnv.throwExceptForDebugging(th);
            this.c.reportEvent();
        }
    }

    public final void a1(final Intent intent) {
        bk2 bk2Var;
        try {
            bk2Var = bk2.b();
        } catch (Exception unused) {
            bk2Var = null;
        }
        if (bk2Var == null) {
            D0(intent);
        } else {
            bk2Var.a(intent).addOnSuccessListener(new OnSuccessListener() { // from class: o.qe1
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    DeepLinkActivity.this.W0(intent, (vn5) obj);
                }
            }).addOnFailureListener(new OnFailureListener() { // from class: o.re1
                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    DeepLinkActivity.this.X0(intent, exc);
                }
            });
        }
    }

    public final void b1(Uri uri) {
        String uri2 = uri.toString();
        sg7 sg7Var = new sg7(true);
        sg7Var.drill(uri2);
        sg7Var.setListener(new a(uri));
    }

    public final String c1(Uri uri, String str) {
        try {
            return uri.getQueryParameter(str);
        } catch (Exception unused) {
            return null;
        }
    }

    public final void d1(String str) {
        Uri parse = Uri.parse(str);
        if (TextUtils.equals("snap", parse.getScheme())) {
            T0(parse.buildUpon().scheme("https").build().toString());
            return;
        }
        sg7 sg7Var = new sg7();
        sg7Var.drill(str);
        sg7Var.setListener(new b());
    }

    @Override // com.snaptube.base.BaseActivity
    public boolean enableTransparentStatusBar() {
        return false;
    }

    @Override // com.snaptube.base.BaseActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        E0();
        super.onCreate(bundle);
        setContentView(R.layout.activity_deeplink);
        C0();
        a1(getIntent());
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        C0();
        a1(intent);
        this.c.reportEvent();
    }
}
