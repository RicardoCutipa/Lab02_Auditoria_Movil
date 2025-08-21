package com.snaptube.premium.fragment.moweb;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.ProgressBar;
import androidx.annotation.CallSuper;
import androidx.fragment.app.FragmentActivity;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.dataadapter.plugin.cache.ReqParamUtils;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.fragment.TabHostFragment;
import com.snaptube.premium.fragment.VideoWebViewFragment;
import com.snaptube.premium.fragment.moweb.BaseMoWebFragment;
import com.snaptube.premium.fragment.moweb.moutils.CustomMoWebView;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.views.VideoEnabledWebView;
import com.snaptube.premium.webview.c;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import net.pubnative.library.request.PubnativeAsset;
import o.ad0;
import o.bo6;
import o.bw2;
import o.cr3;
import o.fj7;
import o.nf1;
import o.rz3;
import o.uj;
import o.v45;
import o.vc3;
import o.wj5;
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0012\b&\u0018\u0000 d2\u00020\u00012\u00020\u0002:\u0001eB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\u0004J\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u001d\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0019*\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001c\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b#\u0010$J#\u0010'\u001a\u00020\u00052\b\u0010&\u001a\u0004\u0018\u00010%2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0005H\u0016¢\u0006\u0004\b)\u0010*J-\u0010.\u001a\u00020\u00072\b\u0010&\u001a\u0004\u0018\u00010%2\b\u0010+\u001a\u0004\u0018\u00010\r2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b.\u0010/J#\u00100\u001a\u00020\u00072\b\u0010&\u001a\u0004\u0018\u00010%2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b0\u00101J!\u00104\u001a\u00020\u00072\b\u0010&\u001a\u0004\u0018\u00010%2\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b4\u00105J#\u00106\u001a\u00020\u00072\b\u0010&\u001a\u0004\u0018\u00010%2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b6\u00101J5\u0010:\u001a\u00020\u00072\b\u0010&\u001a\u0004\u0018\u00010%2\u0006\u00107\u001a\u0002022\b\u00108\u001a\u0004\u0018\u00010\r2\b\u00109\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0007H\u0016¢\u0006\u0004\b<\u0010\u0004J\u000f\u0010=\u001a\u00020\u0007H\u0016¢\u0006\u0004\b=\u0010\u0004J\u000f\u0010>\u001a\u00020\u0007H\u0014¢\u0006\u0004\b>\u0010\u0004J\u000f\u0010?\u001a\u00020\u0007H\u0017¢\u0006\u0004\b?\u0010\u0004J\u000f\u0010@\u001a\u00020\u0007H\u0017¢\u0006\u0004\b@\u0010\u0004J\u0017\u0010B\u001a\u00020\u00072\u0006\u0010A\u001a\u00020\u0005H\u0017¢\u0006\u0004\bB\u0010\tJ\u000f\u0010C\u001a\u00020\u0007H\u0016¢\u0006\u0004\bC\u0010\u0004J\u000f\u0010D\u001a\u00020\u0007H\u0016¢\u0006\u0004\bD\u0010\u0004R$\u0010L\u001a\u0004\u0018\u00010E8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR$\u0010S\u001a\u0004\u0018\u00010\u00158\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR$\u0010[\u001a\u0004\u0018\u00010T8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\u0018\u0010^\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010a\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010c\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010`¨\u0006f"}, d2 = {"Lcom/snaptube/premium/fragment/moweb/BaseMoWebFragment;", "Lcom/snaptube/premium/fragment/VideoWebViewFragment;", "Lcom/snaptube/premium/fragment/TabHostFragment$c;", "<init>", "()V", "", "visible", "Lo/dd8;", "d5", "(Z)V", "f5", "m5", "e5", "", "url", "n5", "(Ljava/lang/String;)Lcom/snaptube/premium/fragment/moweb/BaseMoWebFragment;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "F3", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Landroid/view/View;", "Lcom/snaptube/premium/views/VideoEnabledWebView;", "T", "Landroid/content/Context;", "context", "root", "C3", "(Landroid/content/Context;Landroid/view/View;)Lcom/snaptube/premium/views/VideoEnabledWebView;", "G3", "(Landroid/view/View;)Landroid/view/ViewGroup;", "Landroid/os/Bundle;", "savedInstanceState", "onActivityCreated", "(Landroid/os/Bundle;)V", "Landroid/webkit/WebView;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "n", "(Landroid/webkit/WebView;Ljava/lang/String;)Z", "g5", "()Z", "referer", "Landroid/content/Intent;", "intent", "v2", "(Landroid/webkit/WebView;Ljava/lang/String;Landroid/content/Intent;)V", "j", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "", "newProgress", "u", "(Landroid/webkit/WebView;I)V", "e", "errorCode", PubnativeAsset.DESCRIPTION, "failingUrl", "s", "(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V", "T0", "L1", "N3", "onResume", "onPause", "isVisibleToUser", "setUserVisibleHint", "l5", "k5", "Landroid/widget/ProgressBar;", "W0", "Landroid/widget/ProgressBar;", "getLoadingProgress", "()Landroid/widget/ProgressBar;", "setLoadingProgress", "(Landroid/widget/ProgressBar;)V", "loadingProgress", "X0", "Landroid/view/View;", "getErrorTip", "()Landroid/view/View;", "setErrorTip", "(Landroid/view/View;)V", "errorTip", "Lo/vc3;", "Y0", "Lo/vc3;", "getActionListener", "()Lo/vc3;", "setActionListener", "(Lo/vc3;)V", "actionListener", "Z0", "Ljava/lang/String;", "lastFailUrl", "a1", "Z", "loadError", "b1", "realResumed", "c1", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nBaseMoWebFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseMoWebFragment.kt\ncom/snaptube/premium/fragment/moweb/BaseMoWebFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,273:1\n262#2,2:274\n262#2,2:276\n*S KotlinDebug\n*F\n+ 1 BaseMoWebFragment.kt\ncom/snaptube/premium/fragment/moweb/BaseMoWebFragment\n*L\n175#1:274,2\n183#1:276,2\n*E\n"})
/* loaded from: classes4.dex */
public abstract class BaseMoWebFragment extends VideoWebViewFragment implements TabHostFragment.c {
    public static final a c1 = new a(null);
    public ProgressBar W0;
    public View X0;
    public vc3 Y0;
    public String Z0;
    public boolean a1;
    public boolean b1;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final String a(String str) {
            String a = rz3.a();
            Context y = PhoenixApplication.y();
            cr3.e(y, "getAppContext()");
            boolean b = v45.b(y);
            String contentRegion = ReqParamUtils.getContentRegion(GlobalConfig.getAppContext());
            if (str == null) {
                str = "";
            }
            return "lang=" + a + "&night=" + b + "&region=" + contentRegion + "&" + str;
        }

        public final String b(String str, String str2) {
            if (str != null && str.length() != 0) {
                if (StringsKt__StringsKt.R(str, "?", false, 2, null)) {
                    String a = a(str2);
                    return str + "&" + a;
                }
                String a2 = a(str2);
                return str + "?" + a2;
            }
            ProductionEnv.throwExceptForDebugging(new Throwable("Should not happen"));
            String str3 = Config.n;
            cr3.e(str3, "{\n        ProductionEnv.…NFIG_HOMEPAGE_URL\n      }");
            return str3;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static final void h5(BaseMoWebFragment baseMoWebFragment, View view) {
        cr3.f(baseMoWebFragment, "this$0");
        WebView webView = baseMoWebFragment.I;
        if (webView != null) {
            webView.loadUrl(String.valueOf(baseMoWebFragment.Z0));
        }
        baseMoWebFragment.d5(false);
    }

    public static final void i5(BaseMoWebFragment baseMoWebFragment) {
        cr3.f(baseMoWebFragment, "this$0");
        ProgressBar progressBar = baseMoWebFragment.W0;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
    }

    public static final void j5(BaseMoWebFragment baseMoWebFragment) {
        cr3.f(baseMoWebFragment, "this$0");
        ProgressBar progressBar = baseMoWebFragment.W0;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
    }

    private final void m5() {
        String str;
        Bundle arguments = getArguments();
        String str2 = null;
        if (arguments != null) {
            str = arguments.getString("url");
        } else {
            str = null;
        }
        if (str != null) {
            Uri parse = Uri.parse(str);
            if (parse != null) {
                str2 = parse.getPath();
            }
            if (str2 == null) {
                str2 = "";
            } else {
                cr3.e(str2, "Uri.parse(it)?.path ?: \"\"");
            }
        } else {
            str2 = "invalid-url";
        }
        bw2.l(str2);
        String D3 = D3(getArguments());
        bo6.K().h(str2, new ReportPropertyBuilder().setProperty("full_url", D3));
        c cVar = this.j;
        if (cVar != null) {
            cVar.q(D3);
        }
    }

    @Override // com.snaptube.premium.fragment.VideoWebViewFragment
    public VideoEnabledWebView C3(Context context, View view) {
        cr3.f(view, "root");
        return (VideoEnabledWebView) com.snaptube.premium.web.a.a(context, (ViewGroup) view.findViewById(R.id.webview_container), CustomMoWebView.class);
    }

    @Override // com.snaptube.premium.fragment.VideoWebViewFragment
    public View F3(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        cr3.f(layoutInflater, "inflater");
        cr3.f(viewGroup, "container");
        View inflate = layoutInflater.inflate(R.layout.base_moweb_layout, viewGroup, false);
        cr3.e(inflate, "inflater.inflate(R.layou…layout, container, false)");
        return inflate;
    }

    @Override // com.snaptube.premium.fragment.VideoWebViewFragment
    public ViewGroup G3(View view) {
        cr3.f(view, "root");
        View findViewById = view.findViewById(R.id.webview_container);
        cr3.e(findViewById, "root.findViewById(R.id.webview_container)");
        return (ViewGroup) findViewById;
    }

    @Override // com.snaptube.premium.fragment.TabHostFragment.c
    public void L1() {
        c cVar = this.j;
        if (cVar != null) {
            cVar.l("page.refresh", null);
        }
    }

    @Override // com.snaptube.premium.fragment.VideoWebViewFragment
    public void N3() {
    }

    @Override // com.snaptube.premium.fragment.VideoWebViewFragment, o.yv6
    public void T0() {
    }

    public final void d5(boolean z) {
        if (z) {
            View view = this.X0;
            if (view != null) {
                uj.c(view, 0L, 0.0f, 3, null);
                return;
            }
            return;
        }
        View view2 = this.X0;
        if (view2 != null) {
            view2.setVisibility(8);
        }
    }

    @Override // com.snaptube.premium.fragment.VideoWebViewFragment, o.sr8.b
    public void e(WebView webView, String str) {
        super.e(webView, str);
        ProgressBar progressBar = this.W0;
        if (progressBar != null) {
            progressBar.postDelayed(new Runnable() { // from class: o.p50
                @Override // java.lang.Runnable
                public final void run() {
                    BaseMoWebFragment.i5(BaseMoWebFragment.this);
                }
            }, 300L);
        }
        if (!this.a1) {
            ad0.r(str);
            WebView webView2 = this.I;
            if (webView2 != null) {
                webView2.setVisibility(0);
            }
        }
    }

    public final void e5() {
        if (!this.b1 && isResumed() && getUserVisibleHint()) {
            this.b1 = true;
            l5();
        }
        if (this.b1) {
            if (!isResumed() || !getUserVisibleHint()) {
                this.b1 = false;
                k5();
            }
        }
    }

    public final void f5() {
    }

    public boolean g5() {
        return true;
    }

    @Override // com.snaptube.premium.fragment.VideoWebViewFragment, o.sr8.b
    public void j(WebView webView, String str) {
        super.j(webView, str);
        ProgressBar progressBar = this.W0;
        if (progressBar != null) {
            progressBar.setVisibility(0);
        }
        ad0.s(str);
        this.a1 = false;
    }

    public void k5() {
    }

    public void l5() {
        m5();
    }

    @Override // com.snaptube.premium.fragment.VideoWebViewFragment, o.sr8.b
    public boolean n(WebView webView, String str) {
        if (g5() && wj5.e(getContext(), str)) {
            return true;
        }
        return super.n(webView, str);
    }

    public final BaseMoWebFragment n5(String str) {
        Bundle arguments;
        cr3.f(str, "url");
        if (getArguments() == null) {
            arguments = new Bundle();
        } else {
            arguments = getArguments();
        }
        cr3.c(arguments);
        arguments.putString("url", str);
        setArguments(arguments);
        return this;
    }

    @Override // com.snaptube.premium.fragment.VideoWebViewFragment, com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        vc3 vc3Var;
        ProgressBar progressBar;
        WebSettings webSettings;
        String B = Config.B();
        View view = null;
        if (B != null) {
            WebView webView = this.I;
            if (webView != null) {
                webSettings = webView.getSettings();
            } else {
                webSettings = null;
            }
            if (webSettings != null) {
                webSettings.setUserAgentString(B);
            }
        }
        super.onActivityCreated(bundle);
        FragmentActivity activity = getActivity();
        if (activity instanceof vc3) {
            vc3Var = (vc3) activity;
        } else {
            vc3Var = null;
        }
        this.Y0 = vc3Var;
        WebView webView2 = this.I;
        if (webView2 != null) {
            webView2.setBackgroundColor(getResources().getColor(R.color.background_primary_color));
        }
        View view2 = getView();
        if (view2 != null) {
            progressBar = (ProgressBar) view2.findViewById(R.id.loading_progress);
        } else {
            progressBar = null;
        }
        this.W0 = progressBar;
        View view3 = getView();
        if (view3 != null) {
            view = view3.findViewById(R.id.tab_no_network_tips_view);
        }
        this.X0 = view;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: o.r50
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    BaseMoWebFragment.h5(BaseMoWebFragment.this, view4);
                }
            });
        }
    }

    @Override // com.snaptube.premium.fragment.VideoWebViewFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        e5();
    }

    @Override // com.snaptube.premium.fragment.VideoWebViewFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    @CallSuper
    public void onResume() {
        super.onResume();
        e5();
    }

    @Override // com.snaptube.premium.fragment.VideoWebViewFragment, o.sr8.b
    public void s(WebView webView, int i, String str, String str2) {
        super.s(webView, i, str, str2);
        ProductionEnv.errorLog("WEB", "onReceivedError:" + i + ":" + str + ":" + str2);
        this.Z0 = str2;
        WebView webView2 = this.I;
        if (webView2 != null) {
            webView2.setVisibility(8);
        }
        d5(true);
        f5();
        ad0.q(str2, i, str);
        this.a1 = true;
    }

    @Override // com.snaptube.premium.fragment.VideoWebViewFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    @CallSuper
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        e5();
    }

    @Override // com.snaptube.premium.fragment.VideoWebViewFragment, o.sr8.b
    public void u(WebView webView, int i) {
        ProgressBar progressBar;
        super.u(webView, i);
        if (i > 60 && (progressBar = this.W0) != null) {
            progressBar.postDelayed(new Runnable() { // from class: o.q50
                @Override // java.lang.Runnable
                public final void run() {
                    BaseMoWebFragment.j5(BaseMoWebFragment.this);
                }
            }, 300L);
        }
    }

    @Override // com.snaptube.premium.fragment.VideoWebViewFragment, o.sr8.b
    public void v2(WebView webView, String str, Intent intent) {
        Context context;
        if (intent == null) {
            return;
        }
        fj7.a aVar = fj7.a;
        if (webView != null) {
            context = webView.getContext();
        } else {
            context = null;
        }
        if (aVar.a(context, intent)) {
            return;
        }
        Context context2 = getContext();
        if (context2 != null) {
            if (wj5.d(context2, intent)) {
                return;
            }
            vc3 vc3Var = this.Y0;
            if (vc3Var != null && vc3Var.g0(context2, null, intent)) {
                return;
            }
        }
        super.v2(webView, str, intent);
    }
}
