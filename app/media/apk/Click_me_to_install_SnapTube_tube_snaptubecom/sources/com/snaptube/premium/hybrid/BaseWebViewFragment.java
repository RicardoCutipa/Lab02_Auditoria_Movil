package com.snaptube.premium.hybrid;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.ProgressBar;
import com.mbridge.msdk.foundation.same.report.o;
import com.snaptube.premium.R;
import com.snaptube.premium.hybrid.listener.ListenerRegistryImpl;
import com.snaptube.premium.hybrid.listener.b;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.ef5;
import o.mz8;
import o.nf1;
import o.z35;
@Metadata(d1 = {"\u0000U\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\u0007*\u0001*\b\u0016\u0018\u0000 .2\u00020\u00012\u00020\u0002:\u0001/B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u0004J\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0004J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\u0004R$\u0010!\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010)\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u00060"}, d2 = {"Lcom/snaptube/premium/hybrid/BaseWebViewFragment;", "Lcom/snaptube/premium/hybrid/HybridWebViewNoCrashFragment;", "Lo/ef5;", "<init>", "()V", "", "F2", "()I", "Landroid/webkit/WebView;", "webView", "Lo/dd8;", "W2", "(Landroid/webkit/WebView;)V", "initViews", "Lcom/snaptube/premium/hybrid/BaseWebViewCompatContent;", "X2", "()Lcom/snaptube/premium/hybrid/BaseWebViewCompatContent;", "Y2", "Lcom/snaptube/premium/hybrid/listener/ListenerRegistryImpl;", "registry", "T2", "(Lcom/snaptube/premium/hybrid/listener/ListenerRegistryImpl;)V", "", "onBackPressed", "()Z", "c3", "Landroid/widget/ProgressBar;", "l", "Landroid/widget/ProgressBar;", "b3", "()Landroid/widget/ProgressBar;", "setMProgressBar", "(Landroid/widget/ProgressBar;)V", "mProgressBar", "Landroid/view/View;", "m", "Landroid/view/View;", "a3", "()Landroid/view/View;", "setMNoNetworkView", "(Landroid/view/View;)V", "mNoNetworkView", "com/snaptube/premium/hybrid/BaseWebViewFragment$b", "n", "Lcom/snaptube/premium/hybrid/BaseWebViewFragment$b;", "mInternalWebViewClientListener", o.a, "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nBaseWebViewFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseWebViewFragment.kt\ncom/snaptube/premium/hybrid/BaseWebViewFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,110:1\n262#2,2:111\n260#2:113\n262#2,2:114\n262#2,2:116\n262#2,2:118\n262#2,2:120\n*S KotlinDebug\n*F\n+ 1 BaseWebViewFragment.kt\ncom/snaptube/premium/hybrid/BaseWebViewFragment\n*L\n48#1:111,2\n90#1:113\n97#1:114,2\n98#1:116,2\n102#1:118,2\n103#1:120,2\n*E\n"})
/* loaded from: classes4.dex */
public class BaseWebViewFragment extends HybridWebViewNoCrashFragment implements ef5 {

    /* renamed from: o  reason: collision with root package name */
    public static final a f442o = new a(null);
    public ProgressBar l;
    public View m;
    public final b n = new b();

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements com.snaptube.premium.hybrid.listener.b {
        public b() {
        }

        @Override // com.snaptube.premium.hybrid.listener.b
        public void e(WebView webView, String str) {
            ProgressBar b3 = BaseWebViewFragment.this.b3();
            if (b3 != null) {
                b3.setVisibility(8);
            }
        }

        @Override // com.snaptube.premium.hybrid.listener.b
        public boolean n(WebView webView, String str) {
            return b.a.g(this, webView, str);
        }

        @Override // com.snaptube.premium.hybrid.listener.b
        public void s(WebView webView, int i, String str, String str2) {
            Context context;
            if (!mz8.a.a(Integer.valueOf(i))) {
                if (webView != null) {
                    context = webView.getContext();
                } else {
                    context = null;
                }
                if (z35.B(context)) {
                    return;
                }
            }
            View a3 = BaseWebViewFragment.this.a3();
            if (a3 != null && a3.getVisibility() != 0) {
                if (webView != null) {
                    webView.loadUrl("about:blank");
                }
                BaseWebViewFragment.this.c3();
            }
        }

        @Override // com.snaptube.premium.hybrid.listener.b
        public void u(WebView webView, int i) {
            ProgressBar b3 = BaseWebViewFragment.this.b3();
            if (b3 != null) {
                b3.setProgress(i);
            }
        }

        @Override // com.snaptube.premium.hybrid.listener.b
        public void v(WebView webView, String str, Bitmap bitmap) {
            ProgressBar b3 = BaseWebViewFragment.this.b3();
            if (b3 != null) {
                b3.setVisibility(0);
            }
        }

        @Override // com.snaptube.premium.hybrid.listener.b
        public void w(WebView webView, String str) {
            b.a.d(this, webView, str);
        }

        @Override // com.snaptube.premium.hybrid.listener.b
        public boolean x(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
            return b.a.f(this, webView, valueCallback, fileChooserParams);
        }
    }

    @Override // com.snaptube.base.BaseFragment
    public int F2() {
        return R.layout.fragment_buildin_webview;
    }

    @Override // com.snaptube.premium.hybrid.BaseHybridWebViewFragment
    public void T2(ListenerRegistryImpl listenerRegistryImpl) {
        cr3.f(listenerRegistryImpl, "registry");
        super.T2(listenerRegistryImpl);
        listenerRegistryImpl.b(this.n);
    }

    @Override // com.snaptube.premium.hybrid.HybridWebViewNoCrashFragment
    public void W2(WebView webView) {
        cr3.f(webView, "webView");
        super.W2(webView);
    }

    @Override // com.snaptube.premium.hybrid.HybridWebViewNoCrashFragment
    public BaseWebViewCompatContent X2() {
        View view = getView();
        if (view != null) {
            return (BaseWebViewCompatContent) view.findViewById(R.id.webView_content);
        }
        return null;
    }

    @Override // com.snaptube.premium.hybrid.HybridWebViewNoCrashFragment
    public void Y2() {
        super.Y2();
        ProgressBar progressBar = this.l;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
    }

    public final View a3() {
        return this.m;
    }

    public final ProgressBar b3() {
        return this.l;
    }

    public final void c3() {
        View view = this.m;
        if (view != null) {
            view.setVisibility(0);
        }
        WebView N2 = N2();
        if (N2 != null) {
            N2.setVisibility(8);
        }
    }

    @Override // com.snaptube.premium.hybrid.HybridWebViewNoCrashFragment, com.snaptube.premium.hybrid.BaseHybridWebViewFragment
    public void initViews() {
        ProgressBar progressBar;
        super.initViews();
        View view = getView();
        View view2 = null;
        if (view != null) {
            progressBar = (ProgressBar) view.findViewById(R.id.progress_bar);
        } else {
            progressBar = null;
        }
        this.l = progressBar;
        View view3 = getView();
        if (view3 != null) {
            view2 = view3.findViewById(R.id.no_network_view);
        }
        this.m = view2;
        ProgressBar progressBar2 = this.l;
        if (progressBar2 != null) {
            progressBar2.setMax(100);
        }
    }

    @Override // com.snaptube.premium.hybrid.BaseHybridWebViewFragment, o.ef5
    public boolean onBackPressed() {
        View view = this.m;
        if (view != null && view.getVisibility() == 0) {
            return false;
        }
        return super.onBackPressed();
    }
}
