package com.snaptube.premium.webview;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.webkit.JsPromptResult;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.Toast;
import com.snaptube.dataadapter.IYouTubeDataAdapter;
import com.snaptube.extractor.pluginlib.models.ExtractResult;
import com.snaptube.extractor.pluginlib.models.TrackerModel;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.extractor.pluginlib.models.YouTubePlaybackModel;
import com.snaptube.extractor.pluginlib.models.YouTubePlaylist;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.batch_download.BatchVideoSelectManager;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.webview.f;
import com.snaptube.premium.webview.module.CustomMoModule;
import com.snaptube.taskManager.CombinTask;
import java.util.List;
import net.pubnative.mediation.adapter.model.GuideNativeAdModel;
import o.aa7;
import o.au3;
import o.cf7;
import o.d03;
import o.du3;
import o.fb1;
import o.hb8;
import o.hb9;
import o.ih3;
import o.kw0;
import o.m99;
import o.o03;
import o.oa3;
import o.og8;
import o.p77;
import o.qa4;
import o.qb6;
import o.s40;
import o.t57;
import o.uo1;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class c extends f.a implements Handler.Callback {
    public boolean c;
    public au3 d;
    public final Handler f;
    public hb8 g;
    public BatchVideoSelectManager i;
    public final IYouTubeDataAdapter j;
    public Handler e = new Handler(this);
    public boolean h = false;
    public boolean l = false;
    public String m = null;
    public oa3 k = PhoenixApplication.N().i();

    public c(Handler handler, IYouTubeDataAdapter iYouTubeDataAdapter) {
        this.f = handler;
        this.j = iYouTubeDataAdapter;
    }

    public static boolean k() {
        return au3.h();
    }

    public void B(String str) {
        hb8 hb8Var = this.g;
        hb8Var.t("extract.backgroundJs", "{\"url\":\"" + str + "\"}");
    }

    public final boolean d(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        String g = og8.g(str);
        if (TextUtils.isEmpty(g) || !g.endsWith("animeflv.net") || !h()) {
            return true;
        }
        return false;
    }

    @Override // com.snaptube.premium.webview.f.a, com.snaptube.premium.webview.f
    public void e(WebView webView, String str) {
        super.e(webView, str);
        g(webView.getUrl());
    }

    public void f(String str) {
        this.g.t("download.click", str);
    }

    public final void g(String str) {
        if (b() == null || TextUtils.isEmpty(str) || this.c) {
            return;
        }
        this.c = true;
        this.d.m();
        if (this.l) {
            this.g.t("report.screenview", str);
            this.l = false;
        }
        String e = this.d.e(!true, false, false, t57.g());
        try {
            c().evaluateJavascript(e, null);
        } catch (IllegalStateException e2) {
            e2.printStackTrace();
            c().loadUrl(String.format("javascript:%s;", e));
        }
    }

    public final boolean h() {
        if (Build.VERSION.SDK_INT == 22) {
            return true;
        }
        return false;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        List c;
        String str;
        au3 au3Var;
        switch (message.what) {
            case 1:
                int i = message.arg1;
                if (i == 1) {
                    this.f.sendEmptyMessage(6);
                } else if (i == 2) {
                    this.f.sendEmptyMessage(16);
                } else if (i == 3) {
                    this.f.sendEmptyMessage(9);
                } else if (i == 5) {
                    this.f.sendEmptyMessage(20);
                } else if (i == 4) {
                    this.f.sendEmptyMessage(21);
                }
                return true;
            case 2:
                this.f.obtainMessage(7, message.obj).sendToTarget();
                return true;
            case 3:
                Object obj = message.obj;
                if (!(obj instanceof ExtractResult)) {
                    return false;
                }
                ExtractResult extractResult = (ExtractResult) obj;
                VideoInfo j = extractResult.j();
                this.f.obtainMessage(5, 256, -1, extractResult).sendToTarget();
                if (j == null) {
                    this.f.obtainMessage(34, extractResult.d()).sendToTarget();
                }
                return true;
            case 4:
                this.f.obtainMessage(17, aa7.a((JSONObject) message.obj)).sendToTarget();
                return true;
            case 5:
                this.f.obtainMessage(18, uo1.a((JSONObject) message.obj)).sendToTarget();
                return true;
            case 6:
                Object obj2 = message.obj;
                if (!(obj2 instanceof YouTubePlaylist) || (c = ((YouTubePlaylist) obj2).c()) == null || c.isEmpty()) {
                    return false;
                }
                this.f.obtainMessage(19, message.obj).sendToTarget();
                return true;
            case 7:
                Object obj3 = message.obj;
                if (obj3 == null || !(obj3 instanceof String)) {
                    return false;
                }
                this.f.obtainMessage(22, obj3).sendToTarget();
                return true;
            case 8:
                Object obj4 = message.obj;
                if (!(obj4 instanceof TrackerModel)) {
                    return false;
                }
                this.f.obtainMessage(23, obj4).sendToTarget();
                return true;
            case 9:
                String str2 = (String) message.obj;
                ih3.b c2 = ((com.snaptube.premium.app.a) fb1.a(b())).r().c();
                if (c2 != null) {
                    str = c2.a().a();
                } else {
                    str = "";
                }
                this.d.d().a(str2, !TextUtils.isEmpty(str), str, true);
                return true;
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 20:
            default:
                return false;
            case 16:
                this.f.obtainMessage(24, message.obj).sendToTarget();
                return true;
            case 17:
                this.f.obtainMessage(25).sendToTarget();
                return true;
            case 18:
                this.f.obtainMessage(32).sendToTarget();
                return true;
            case 19:
                Object obj5 = message.obj;
                if (!(obj5 instanceof YouTubePlaybackModel)) {
                    return false;
                }
                this.f.obtainMessage(33, obj5).sendToTarget();
                return true;
            case 21:
                Object obj6 = message.obj;
                if (!(obj6 instanceof String)) {
                    return false;
                }
                this.f.obtainMessage(35, obj6).sendToTarget();
                return true;
            case 22:
                Context y = PhoenixApplication.y();
                String str3 = (String) message.obj;
                if (y == null || (au3Var = this.d) == null) {
                    return false;
                }
                au3Var.d().a(str3, true, y.getString(R.string.download), true);
                return true;
            case 23:
                Context y2 = PhoenixApplication.y();
                if (y2 == null) {
                    return false;
                }
                Toast.makeText(y2, (int) R.string.click_gray_download_btn_prompt, 0).show();
                return true;
            case 24:
                this.f.obtainMessage(36, message.obj).sendToTarget();
                return true;
        }
    }

    @Override // com.snaptube.premium.webview.f.a, com.snaptube.premium.webview.f
    public void i(WebView webView, String str) {
        super.i(webView, str);
        if (d(webView.getUrl())) {
            g(webView.getUrl());
        }
    }

    @Override // com.snaptube.premium.webview.f.a, com.snaptube.premium.webview.f
    public void j(WebView webView, String str) {
        super.j(webView, str);
        r();
    }

    public void l(String str, String str2) {
        this.g.t(str, str2);
    }

    public void m() {
        n(false);
    }

    public void n(boolean z) {
        f("{\"button\": \"single\", \"isAutoClick\":" + z + "}");
    }

    @Override // com.snaptube.premium.webview.f.a, com.snaptube.premium.webview.f
    public boolean o(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        if (this.d.c(str2, str3, jsPromptResult)) {
            return true;
        }
        return super.o(webView, str, str2, str3, jsPromptResult);
    }

    @Override // com.snaptube.premium.webview.f.a, com.snaptube.premium.webview.f
    public void onDestroy() {
        super.onDestroy();
        this.e.removeCallbacksAndMessages(null);
        au3 au3Var = this.d;
        if (au3Var != null) {
            au3Var.j();
            this.d = null;
        }
    }

    public void p() {
        f("{\"button\":\"multi\"}");
    }

    public void q(String str) {
        if (this.c) {
            this.g.t("report.screenview", str);
            this.l = false;
            return;
        }
        this.l = true;
        this.m = str;
    }

    public void r() {
        this.c = false;
    }

    public void s(boolean z) {
        this.h = z;
    }

    public void t(BatchVideoSelectManager batchVideoSelectManager) {
        this.i = batchVideoSelectManager;
    }

    public void u(p77 p77Var, String str) {
        au3 au3Var = this.d;
        if (au3Var != null) {
            String a = p77Var.a();
            cf7.a("plugin_js_bridge", "sharePickRespond " + a);
            au3Var.d().a(str, true, a, true);
        }
    }

    @Override // com.snaptube.premium.webview.f.a, com.snaptube.premium.webview.f
    public WebResourceResponse w(WebView webView, WebResourceRequest webResourceRequest) {
        oa3 oa3Var = this.k;
        if (oa3Var != null) {
            return oa3Var.shouldInterceptRequest(webResourceRequest);
        }
        return null;
    }

    @Override // com.snaptube.premium.webview.f.a, com.snaptube.premium.webview.f
    public WebResourceResponse x(WebView webView, String str) {
        au3 au3Var = this.d;
        if (au3Var != null) {
            return au3Var.g(str);
        }
        return null;
    }

    @Override // com.snaptube.premium.webview.f.a, com.snaptube.premium.webview.f
    public void z(Context context, WebView webView) {
        super.z(context, webView);
        this.d = new au3("$" + qb6.a(5), t57.b(), t57.a());
        hb8 hb8Var = new hb8(context.getApplicationContext(), this.e, this.d.d());
        this.g = hb8Var;
        hb8Var.v(Config.q());
        this.g.u(this.h);
        this.g.A(Config.K4());
        this.g.z(Config.J4());
        this.g.w(CombinTask.isSupported());
        this.g.y(hb9.p(context));
        this.g.x(new du3());
        s40.c = Config.C4();
        this.d.l("ui", this.g);
        this.d.i(context, PhoenixApplication.N().i(), this.e);
        if (this.j != null) {
            this.d.l("youtube-data-adapter", new m99(this.j, d03.g()));
        }
        CustomMoModule customMoModule = new CustomMoModule(context, this.e);
        customMoModule.h(this.i);
        this.d.l("common-mo", customMoModule);
        this.d.l(GuideNativeAdModel.NETWORK_NAME, new o03(context, this.e));
        this.d.l("common", new kw0(PhoenixApplication.y(), this.k));
        this.d.l("log", new qa4());
        au3 au3Var = this.d;
        webView.addJavascriptInterface(au3Var, au3Var.f());
    }
}
