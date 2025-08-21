package com.snaptube.ads.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.JavascriptInterface;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mopub.mraid.MoPubErrorCode;
import com.mopub.mraid.PlacementType;
import com.mopub.mraid.a;
import com.snaptube.ad.tracker.TrackManager;
import com.snaptube.ads.AdxWebChromeClientUtil$JsWebChromeClient;
import com.snaptube.ads.R$id;
import com.snaptube.ads.nativead.AdImagePlaceholderHelper;
import com.snaptube.ads.view.AdBanner;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.util.ProductionEnv;
import com.vungle.ads.internal.ui.AdActivity;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URLDecoder;
import java.util.Locale;
import java.util.regex.Pattern;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.text.StringsKt__StringsKt;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.cr3;
import o.dd8;
import o.fb1;
import o.i14;
import o.j83;
import o.jk1;
import o.m01;
import o.n01;
import o.nf1;
import o.o18;
import o.q83;
import o.tu2;
import o.v68;
import o.wd;
import o.wq7;
import o.xz8;
import o.zk3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00102\u00020\u00012\u00020\u00022\u00020\u0003:\nx7BEIMPSVYB'\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u001a\u001a\u00020\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\f2\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\f2\b\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\fH\u0007¢\u0006\u0004\b'\u0010\u000eJ!\u0010,\u001a\u00020\f2\u0006\u0010)\u001a\u00020(2\b\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\fH\u0016¢\u0006\u0004\b.\u0010\u000eJ\u000f\u0010/\u001a\u00020\fH\u0016¢\u0006\u0004\b/\u0010\u000eJ\u000f\u00100\u001a\u00020(H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\fH\u0016¢\u0006\u0004\b2\u0010\u000eJ\u000f\u00104\u001a\u000203H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00107\u001a\u000206H\u0016¢\u0006\u0004\b7\u00108J\u0019\u0010:\u001a\u00020\f2\b\u0010 \u001a\u0004\u0018\u000109H\u0016¢\u0006\u0004\b:\u0010;R\u001b\u0010@\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u0010=\u001a\u0004\b>\u0010?R\u0014\u0010D\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u001b\u0010H\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010=\u001a\u0004\bF\u0010GR\u0016\u0010K\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010O\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010Q\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010JR \u0010U\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u001e\u0010W\u001a\n\u0012\u0004\u0012\u000209\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010TR\u001e\u0010Z\u001a\n\u0012\u0004\u0012\u00020X\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010TR\u0018\u0010^\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010`\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010JR\u0018\u0010+\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0018\u0010f\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0018\u0010i\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0018\u0010j\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010]R\u0018\u0010l\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010kR\u0018\u0010o\u001a\u0004\u0018\u00010m8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\r\u0010nR\u001b\u0010s\u001a\u00020X8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bp\u0010=\u001a\u0004\bq\u0010rR\u0014\u0010w\u001a\u00020t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010v¨\u0006y"}, d2 = {"Lcom/snaptube/ads/view/AdBanner;", "Landroid/widget/RelativeLayout;", "Lo/zk3;", "Lo/q83;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lo/dd8;", "q", "()V", "u", "t", "Lo/m01;", TtmlNode.TAG_P, "()Lo/m01;", "width", "height", "v", "(II)V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "w", "(Landroid/view/View;II)V", "Landroid/webkit/WebViewClient;", o.a, "()Landroid/webkit/WebViewClient;", "Lcom/snaptube/ads/view/AdBanner$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnBannerClickListener", "(Lcom/snaptube/ads/view/AdBanner$a;)V", "Lcom/snaptube/ads/view/AdBanner$d;", "callback", "setDelayRenderCallback", "(Lcom/snaptube/ads/view/AdBanner$d;)V", "onLoaded", "Landroid/view/ViewGroup;", "bannerContainer", "Lnet/pubnative/mediation/request/model/PubnativeAdModel;", "ad", "bind", "(Landroid/view/ViewGroup;Lnet/pubnative/mediation/request/model/PubnativeAdModel;)V", "unbind", "destroy", "getView", "()Landroid/view/ViewGroup;", "asInterstitial", "", "getMinImpressionTime", "()J", "", "a", "()Z", "Lo/n01;", "setConditionListener", "(Lo/n01;)V", "Lcom/snaptube/ads/view/AdWebView;", "Lo/i14;", "getAdWebView", "()Lcom/snaptube/ads/view/AdWebView;", "adWebView", "Landroid/os/Handler;", "b", "Landroid/os/Handler;", "sHandler", com.snaptube.player_guide.c.a, "getDp16", "()I", "dp16", "d", "Z", "reportImpression", "Landroid/widget/ImageView;", "e", "Landroid/widget/ImageView;", "backgroundImage", com.snaptube.player_guide.f.c, "isPageFinished", "Ljava/lang/ref/WeakReference;", "g", "Ljava/lang/ref/WeakReference;", "bannerClickListenerWeakReference", com.mbridge.msdk.c.h.a, "conditionListenerWeakReference", "Ljava/lang/Runnable;", "i", "timeoutObj", "", "j", "Ljava/lang/String;", "htmlData", CampaignEx.JSON_KEY_AD_K, "hasUserInteraction", "l", "Lnet/pubnative/mediation/request/model/PubnativeAdModel;", "Lcom/mopub/mraid/a;", "m", "Lcom/mopub/mraid/a;", "mraidController", "n", "Landroid/view/ViewGroup;", "mraidContainer", "globalId", "Lcom/snaptube/ads/view/AdBanner$d;", "delayRenderCallback", "Lo/j83;", "Lo/j83;", "mAdResourceService", CampaignEx.JSON_KEY_AD_R, "getMImpressionTimeoutRunnable", "()Ljava/lang/Runnable;", "mImpressionTimeoutRunnable", "Lcom/mopub/mraid/a$g;", "s", "Lcom/mopub/mraid/a$g;", "mraidListener", "BannerChromeClient", "ads_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class AdBanner extends RelativeLayout implements zk3, q83 {
    public static final c t = new c(null);
    public final i14 a;
    public final Handler b;
    public final i14 c;
    public volatile boolean d;
    public ImageView e;
    public boolean f;
    public WeakReference g;
    public WeakReference h;
    public WeakReference i;
    public String j;
    public boolean k;
    public PubnativeAdModel l;
    public com.mopub.mraid.a m;
    public ViewGroup n;

    /* renamed from: o  reason: collision with root package name */
    public String f369o;
    public d p;
    @Inject
    @JvmField
    @Nullable
    public j83 q;
    public final i14 r;
    public final a.g s;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J(\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/snaptube/ads/view/AdBanner$BannerChromeClient;", "Lcom/snaptube/ads/AdxWebChromeClientUtil$JsWebChromeClient;", "()V", "sWebView", "Landroid/webkit/WebView;", "getTargetWebView", "appContext", "Landroid/content/Context;", "onCreateWindow", "", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "isDialog", "isUserGesture", "resultMsg", "Landroid/os/Message;", "ads_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class BannerChromeClient extends AdxWebChromeClientUtil$JsWebChromeClient {
        @Nullable
        private volatile WebView sWebView;

        private final WebView getTargetWebView(Context context) {
            if (this.sWebView == null) {
                synchronized (BannerChromeClient.class) {
                    try {
                        if (this.sWebView == null) {
                            this.sWebView = new WebView(context);
                        }
                        dd8 dd8Var = dd8.a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return this.sWebView;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onCreateWindow(@NotNull WebView webView, boolean z, boolean z2, @NotNull Message message) {
            WeakReference weakReference;
            Object obj;
            WebViewClient webViewClient;
            cr3.f(webView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            cr3.f(message, "resultMsg");
            Context applicationContext = webView.getContext().getApplicationContext();
            cr3.e(applicationContext, "view.context.applicationContext");
            WebView targetWebView = getTargetWebView(applicationContext);
            Object tag = webView.getTag();
            WebView.WebViewTransport webViewTransport = null;
            if (tag instanceof WeakReference) {
                weakReference = (WeakReference) tag;
            } else {
                weakReference = null;
            }
            if (weakReference != null) {
                obj = weakReference.get();
            } else {
                obj = null;
            }
            if (obj instanceof WebViewClient) {
                webViewClient = (WebViewClient) obj;
            } else {
                webViewClient = null;
            }
            if (webViewClient != null) {
                if (targetWebView != null) {
                    targetWebView.setWebViewClient(new g(webViewClient));
                }
                Object obj2 = message.obj;
                if (obj2 instanceof WebView.WebViewTransport) {
                    webViewTransport = (WebView.WebViewTransport) obj2;
                }
                if (webViewTransport != null) {
                    webViewTransport.setWebView(targetWebView);
                }
                message.sendToTarget();
                return true;
            }
            return true;
        }
    }

    /* loaded from: classes3.dex */
    public interface a {
        void onBannerClick(View view, String str);
    }

    /* loaded from: classes3.dex */
    public class b extends WebViewClient {
        public b() {
        }

        public final String a(String str) {
            try {
                String decode = URLDecoder.decode(str, "utf-8");
                cr3.e(decode, "decode(url, \"utf-8\")");
                return decode;
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
                return str;
            } catch (Exception e2) {
                ProductionEnv.logException("DecodeUrlFailedException", e2);
                return str;
            }
        }

        public final String b(String str) {
            String a = a(str);
            int i = 0;
            while (true) {
                String str2 = a;
                String str3 = str;
                str = str2;
                if (TextUtils.equals(str, str3) || i >= 4) {
                    break;
                }
                a = a(str);
                i++;
            }
            return str;
        }

        public final String c(String str, String str2) {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                Locale locale = Locale.getDefault();
                cr3.e(locale, "getDefault()");
                String lowerCase = str2.toLowerCase(locale);
                cr3.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                if (wq7.M(lowerCase, Format.DOWNLOAD_HTTP, false, 2, null) || wq7.M(lowerCase, Format.DOWNLOAD_HTTPS, false, 2, null)) {
                    int c0 = StringsKt__StringsKt.c0(lowerCase, "=http://", 0, false, 6, null);
                    if (c0 == -1) {
                        c0 = StringsKt__StringsKt.c0(lowerCase, "=https://", 0, false, 6, null);
                    }
                    if (c0 > 0) {
                        String substring = str2.substring(0, c0);
                        cr3.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                        cr3.c(str);
                        int c02 = StringsKt__StringsKt.c0(str, substring, 0, false, 6, null);
                        if (c02 > 1) {
                            char charAt = str.charAt(c02 - 1);
                            String substring2 = str.substring(c02);
                            cr3.e(substring2, "this as java.lang.String).substring(startIndex)");
                            int b0 = StringsKt__StringsKt.b0(substring2, charAt, 0, false, 6, null);
                            if (b0 > 0) {
                                String substring3 = substring2.substring(0, b0);
                                cr3.e(substring3, "this as java.lang.String…ing(startIndex, endIndex)");
                                if (TextUtils.equals(b(substring3), b(str2))) {
                                    return substring3;
                                }
                            }
                        }
                    }
                }
            }
            return str2;
        }

        public final void d(String str) {
            if (wd.x(str) && AdBanner.this.h != null) {
                AdBanner.this.d = true;
                AdBanner.this.t();
                WeakReference weakReference = AdBanner.this.h;
                cr3.c(weakReference);
                n01 n01Var = (n01) weakReference.get();
                if (n01Var != null) {
                    n01Var.c(true);
                }
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageCommitVisible(WebView webView, String str) {
            ProductionEnv.debugLog("AdBanner", "onPageCommitVisible url=" + str);
            PubnativeAdModel pubnativeAdModel = AdBanner.this.l;
            if (pubnativeAdModel != null) {
                v68 trackingModel = pubnativeAdModel.getTrackingModel();
                cr3.e(trackingModel, "it.getTrackingModel()");
                TrackManager.g(trackingModel);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            PubnativeAdModel pubnativeAdModel;
            ProductionEnv.debugLog("AdBanner", "onPageFinished url=" + str);
            if (!AdBanner.this.f && (pubnativeAdModel = AdBanner.this.l) != null) {
                pubnativeAdModel.setStandardInfoWhenBannerImpression(AdBanner.this.getAdWebView());
            }
            AdBanner.this.f = true;
            PubnativeAdModel pubnativeAdModel2 = AdBanner.this.l;
            if (pubnativeAdModel2 != null) {
                v68 trackingModel = pubnativeAdModel2.getTrackingModel();
                cr3.e(trackingModel, "it.getTrackingModel()");
                TrackManager.f(trackingModel);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            ProductionEnv.debugLog("AdBanner", "onPageStarted url=" + str);
            PubnativeAdModel pubnativeAdModel = AdBanner.this.l;
            if (pubnativeAdModel != null) {
                v68 trackingModel = pubnativeAdModel.getTrackingModel();
                cr3.e(trackingModel, "it.getTrackingModel()");
                TrackManager.a(trackingModel);
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            cr3.f(webView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            cr3.f(renderProcessGoneDetail, "detail");
            return xz8.a.a(this, webView, renderProcessGoneDetail);
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
            cr3.f(webView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            cr3.f(str, "url");
            d(str);
            return super.shouldInterceptRequest(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            cr3.f(webView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            cr3.f(str, "url");
            if (AdBanner.this.k) {
                AdBanner.this.k = false;
                if (AdBanner.this.g != null) {
                    WeakReference weakReference = AdBanner.this.g;
                    cr3.c(weakReference);
                    a aVar = (a) weakReference.get();
                    if (aVar != null) {
                        aVar.onBannerClick(webView, c(AdBanner.this.j, str));
                    }
                }
                return true;
            }
            return true;
        }
    }

    /* loaded from: classes3.dex */
    public static final class c {
        public c() {
        }

        public /* synthetic */ c(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public interface d {
        void a();
    }

    /* loaded from: classes3.dex */
    public interface e {
        void J(AdBanner adBanner);
    }

    /* loaded from: classes3.dex */
    public static final class f extends Handler {
        public f() {
            super(Looper.getMainLooper());
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            WeakReference weakReference;
            cr3.f(message, "msg");
            if (message.what == 1) {
                Object obj = message.obj;
                Runnable runnable = null;
                if (obj instanceof WeakReference) {
                    weakReference = (WeakReference) obj;
                } else {
                    weakReference = null;
                }
                if (weakReference instanceof Runnable) {
                    runnable = (Runnable) weakReference;
                }
                if (runnable != null) {
                    runnable.run();
                }
            }
        }
    }

    /* loaded from: classes3.dex */
    public static final class g extends WebViewClient {
        public final WeakReference a;

        public g(WebViewClient webViewClient) {
            this.a = new WeakReference(webViewClient);
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            cr3.f(webView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            cr3.f(renderProcessGoneDetail, "detail");
            return xz8.a.a(this, webView, renderProcessGoneDetail);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            cr3.f(webView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            cr3.f(webResourceRequest, AdActivity.REQUEST_KEY_EXTRA);
            String uri = webResourceRequest.getUrl().toString();
            cr3.e(uri, "request.url.toString()");
            return shouldOverrideUrlLoading(webView, uri);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            WebViewClient webViewClient;
            cr3.f(webView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            cr3.f(str, "url");
            WeakReference weakReference = this.a;
            if (weakReference == null || (webViewClient = (WebViewClient) weakReference.get()) == null) {
                return true;
            }
            return webViewClient.shouldOverrideUrlLoading(webView, str);
        }
    }

    /* loaded from: classes3.dex */
    public final class h extends b {
        public h() {
            super();
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            cr3.f(webView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            cr3.f(webResourceRequest, AdActivity.REQUEST_KEY_EXTRA);
            d(webResourceRequest.getUrl().toString());
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }
    }

    /* loaded from: classes3.dex */
    public final class i extends b {
        public i() {
            super();
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            cr3.f(webView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            cr3.f(webResourceRequest, AdActivity.REQUEST_KEY_EXTRA);
            String uri = webResourceRequest.getUrl().toString();
            cr3.e(uri, "request.url.toString()");
            return super.shouldOverrideUrlLoading(webView, uri);
        }
    }

    /* loaded from: classes3.dex */
    public static final class j implements a.g {
        public j() {
        }

        @Override // com.mopub.mraid.a.g
        public void a() {
            AdBanner.this.setVisibility(8);
        }

        @Override // com.mopub.mraid.a.g
        public void b(boolean z) {
        }

        @Override // com.mopub.mraid.a.g
        public void c(MoPubErrorCode moPubErrorCode) {
            cr3.f(moPubErrorCode, "errorCode");
        }

        @Override // com.mopub.mraid.a.g
        public void d(String str) {
            a aVar;
            cr3.f(str, "url");
            WeakReference weakReference = AdBanner.this.g;
            if (weakReference != null && (aVar = (a) weakReference.get()) != null) {
                aVar.onBannerClick(AdBanner.this, str);
            }
        }

        @Override // com.mopub.mraid.a.g
        public void e(View view) {
            cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        }

        @Override // com.mopub.mraid.a.g
        public void f() {
        }

        @Override // com.mopub.mraid.a.g
        public void g() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AdBanner(@NotNull Context context) {
        this(context, null, 0, 6, null);
        cr3.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AdWebView getAdWebView() {
        return (AdWebView) this.a.getValue();
    }

    private final int getDp16() {
        return ((Number) this.c.getValue()).intValue();
    }

    private final Runnable getMImpressionTimeoutRunnable() {
        return (Runnable) this.r.getValue();
    }

    public static final boolean r(AdBanner adBanner, View view, MotionEvent motionEvent) {
        cr3.f(adBanner, "this$0");
        cr3.f(motionEvent, NotificationCompat.CATEGORY_EVENT);
        if (motionEvent.getAction() != 3) {
            adBanner.k = true;
        } else if (adBanner.k) {
            adBanner.k = false;
        }
        return false;
    }

    public static final void s(AdBanner adBanner) {
        int i2;
        cr3.f(adBanner, "this$0");
        PubnativeAdModel pubnativeAdModel = adBanner.l;
        int i3 = 0;
        if (pubnativeAdModel != null) {
            i2 = pubnativeAdModel.getAdxBannerWidth();
        } else {
            i2 = 0;
        }
        PubnativeAdModel pubnativeAdModel2 = adBanner.l;
        if (pubnativeAdModel2 != null) {
            i3 = pubnativeAdModel2.getAdxBannerHeight();
        }
        adBanner.v(i2, i3);
        d dVar = adBanner.p;
        if (dVar != null) {
            dVar.a();
        }
    }

    @Override // o.zk3
    public boolean a() {
        return this.d;
    }

    @Override // o.q83
    public void asInterstitial() {
        int d2 = androidx.core.content.res.a.d(getResources(), 17170445, null);
        setBackgroundColor(d2);
        getAdWebView().setBackgroundColor(d2);
    }

    @Override // o.q83
    public void bind(ViewGroup viewGroup, PubnativeAdModel pubnativeAdModel) {
        boolean z;
        cr3.f(viewGroup, "bannerContainer");
        if (pubnativeAdModel == null) {
            return;
        }
        this.l = pubnativeAdModel;
        this.d = false;
        if (this.p == null) {
            v(pubnativeAdModel.getAdxBannerWidth(), pubnativeAdModel.getAdxBannerHeight());
        }
        pubnativeAdModel.withAdCover(this);
        String adxBannerHtml = pubnativeAdModel.getAdxBannerHtml();
        try {
            Pattern compile = Pattern.compile(wd.j());
            cr3.e(adxBannerHtml, "htmlData");
            Locale locale = Locale.getDefault();
            cr3.e(locale, "getDefault()");
            String lowerCase = adxBannerHtml.toLowerCase(locale);
            cr3.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            z = compile.matcher(lowerCase).find();
        } catch (Exception e2) {
            ProductionEnv.w("AdBanner", e2);
            z = false;
        }
        String adGlobalId = pubnativeAdModel.getAdGlobalId();
        if ((TextUtils.isEmpty(adGlobalId) && !TextUtils.equals(this.j, adxBannerHtml)) || !TextUtils.equals(adGlobalId, this.f369o)) {
            this.j = adxBannerHtml;
            this.f369o = adGlobalId;
            this.f = false;
            if (!TextUtils.isEmpty(adxBannerHtml) && z) {
                ViewGroup viewGroup2 = this.n;
                if (viewGroup2 != null) {
                    viewGroup2.removeAllViews();
                }
                com.mopub.mraid.a aVar = new com.mopub.mraid.a(getContext(), null, PlacementType.INLINE);
                this.m = aVar;
                ViewGroup viewGroup3 = this.n;
                if (viewGroup3 != null) {
                    cr3.c(aVar);
                    viewGroup3.addView(aVar.s());
                }
                com.mopub.mraid.a aVar2 = this.m;
                if (aVar2 != null) {
                    aVar2.O(this.s);
                }
                com.mopub.mraid.a aVar3 = this.m;
                if (aVar3 != null) {
                    String str = this.j;
                    cr3.c(str);
                    aVar3.r(str, null);
                }
                ViewGroup viewGroup4 = this.n;
                if (viewGroup4 != null) {
                    viewGroup4.setVisibility(0);
                }
                getAdWebView().setVisibility(8);
            } else {
                getAdWebView().g(this.j);
                getAdWebView().setVisibility(0);
                ViewGroup viewGroup5 = this.n;
                cr3.c(viewGroup5);
                viewGroup5.setVisibility(8);
            }
        } else if (!this.f) {
            getAdWebView().reload();
        }
        u();
        m01 p = p();
        if (p != null) {
            p.a(this);
        }
        this.k = false;
        setVisibility(0);
    }

    @Override // o.q83
    public void destroy() {
        unbind();
        setOnBannerClickListener(null);
        ViewParent parent = getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this);
        }
        AdWebView adWebView = getAdWebView();
        adWebView.setWebChromeClient(null);
        adWebView.destroy();
        com.mopub.mraid.a aVar = this.m;
        if (aVar != null) {
            aVar.o();
        }
    }

    @Override // o.zk3
    public long getMinImpressionTime() {
        return wd.i();
    }

    @Override // o.q83
    @NotNull
    public ViewGroup getView() {
        return this;
    }

    public final WebViewClient o() {
        if (Build.VERSION.SDK_INT < 24) {
            return new h();
        }
        return new i();
    }

    @JavascriptInterface
    public final void onLoaded() {
        ProductionEnv.d("AdBanner", "onLoaded: called");
        o18.k(new Runnable() { // from class: o.j7
            @Override // java.lang.Runnable
            public final void run() {
                AdBanner.s(AdBanner.this);
            }
        });
    }

    public final m01 p() {
        for (ViewParent parent = getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
            if (parent instanceof m01) {
                return (m01) parent;
            }
        }
        return null;
    }

    public final void q() {
        this.e = new ImageView(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13);
        ImageView imageView = this.e;
        if (imageView != null) {
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        addView(this.e, layoutParams);
        this.n = new FrameLayout(getContext());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(13);
        addView(this.n, layoutParams2);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams3.addRule(13);
        addView(getAdWebView(), layoutParams3);
        AdWebView adWebView = getAdWebView();
        adWebView.setId(R$id.ad_banner_webview);
        WebViewClient o2 = o();
        adWebView.setWebViewClient(o2);
        adWebView.getSettings().setSupportMultipleWindows(true);
        adWebView.setWebChromeClient(new BannerChromeClient());
        adWebView.setTag(new WeakReference(o2));
        adWebView.getSettings().setJavaScriptEnabled(true);
        adWebView.addJavascriptInterface(this, "MobiuspaceAd");
        adWebView.setOnTouchListener(new View.OnTouchListener() { // from class: o.i7
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                boolean r;
                r = AdBanner.r(AdBanner.this, view, motionEvent);
                return r;
            }
        });
    }

    @Override // o.zk3
    public void setConditionListener(@Nullable n01 n01Var) {
        this.h = new WeakReference(n01Var);
    }

    public final void setDelayRenderCallback(@Nullable d dVar) {
        this.p = dVar;
    }

    public final void setOnBannerClickListener(@Nullable a aVar) {
        this.g = new WeakReference(aVar);
    }

    public final synchronized void t() {
        WeakReference weakReference = this.i;
        if (weakReference != null) {
            this.b.removeMessages(1, weakReference);
            this.i = null;
        }
    }

    public final synchronized void u() {
        t();
        WeakReference weakReference = new WeakReference(getMImpressionTimeoutRunnable());
        this.i = weakReference;
        Message obtainMessage = this.b.obtainMessage(1, weakReference);
        cr3.e(obtainMessage, "sHandler.obtainMessage(T…EOUT_MESSAGE, timeoutObj)");
        this.b.sendMessageDelayed(obtainMessage, wd.h());
    }

    @Override // o.q83
    public void unbind() {
        getAdWebView().stopLoading();
        t();
        m01 p = p();
        if (p != null) {
            p.d(this);
        }
    }

    public final void v(int i2, int i3) {
        w(this.e, i2, i3);
        w(getAdWebView(), i2, i3);
        w(this.n, i2, i3);
        AdImagePlaceholderHelper.b(this.e, null, true);
    }

    public final void w(View view, int i2, int i3) {
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        cr3.d(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        int dp16 = getResources().getDisplayMetrics().widthPixels - (getDp16() * 2);
        layoutParams2.width = dp16;
        if (i3 > 0 && i2 > 0) {
            layoutParams2.height = (dp16 * i3) / i2;
        } else {
            layoutParams2.height = -2;
        }
        layoutParams2.addRule(13);
        if ((view instanceof ImageView) && layoutParams2.height > 0) {
            ImageView imageView = (ImageView) view;
            imageView.setMaxWidth(layoutParams2.width);
            imageView.setMaxHeight(layoutParams2.height);
        }
        view.setLayoutParams(layoutParams2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AdBanner(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        cr3.f(context, "context");
    }

    public /* synthetic */ AdBanner(Context context, AttributeSet attributeSet, int i2, int i3, nf1 nf1Var) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AdBanner(@NotNull final Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        cr3.f(context, "context");
        this.a = kotlin.b.b(new tu2() { // from class: com.snaptube.ads.view.AdBanner$adWebView$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final AdWebView invoke() {
                return new AdWebView(context);
            }
        });
        this.b = new f();
        this.c = kotlin.b.b(new tu2() { // from class: com.snaptube.ads.view.AdBanner$dp16$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Integer invoke() {
                return Integer.valueOf(jk1.b(context, 16));
            }
        });
        this.r = kotlin.b.b(new AdBanner$mImpressionTimeoutRunnable$2(this));
        this.s = new j();
        q();
        ((e) fb1.a(context.getApplicationContext())).J(this);
    }
}
