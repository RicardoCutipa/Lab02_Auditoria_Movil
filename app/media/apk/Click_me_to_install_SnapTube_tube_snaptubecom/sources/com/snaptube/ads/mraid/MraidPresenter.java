package com.snaptube.ads.mraid;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.g;
import com.dywx.hybrid.HybridChromeClient;
import com.dywx.hybrid.bridge.HandlerMethod;
import com.dywx.hybrid.bridge.Parameter;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mopub.mraid.PlacementType;
import com.snaptube.ads.feedback.newui.AdFeedbackActivity;
import com.snaptube.ads.mraid.IMraidContract;
import com.snaptube.ads.mraid.MraidPresenter;
import com.snaptube.ads.mraid.data.OrientationPropertiesData;
import com.snaptube.ads.mraid.data.PositionData;
import com.snaptube.ads.mraid.download.H5ApkDownloadInfo;
import com.snaptube.ads.mraid.download.IDownloadDelegate;
import com.snaptube.ads.mraid.download.IDownloadInfoChange;
import com.snaptube.ads.mraid.event.EventManager;
import com.snaptube.ads.mraid.handler.IMraidAdHandler;
import com.snaptube.ads.mraid.handler.MraidAdHandler;
import com.snaptube.ads.mraid.handler.NativeApiUrlHandler;
import com.snaptube.ads.mraid.utils.CmnUtils;
import com.snaptube.ads.mraid.utils.LoggerEventUtils;
import com.snaptube.ads_log_v2.AdLogAttributionCache;
import com.snaptube.ads_log_v2.AdLogV2Action;
import com.snaptube.ads_log_v2.AdLogV2Event;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.snaptube.player_guide.strategy.model.AppRes;
import com.snaptube.util.ProductionEnv;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import java.util.concurrent.CountDownLatch;
import javax.annotation.Nonnull;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import net.pubnative.mediation.adapter.model.SnaptubeNativeAdModel;
import net.pubnative.mediation.broadcast.MediationEventBus;
import net.pubnative.mediation.request.model.AdLogDataFromAdModel;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.aa;
import o.bc;
import o.cr3;
import o.dd8;
import o.de1;
import o.fb1;
import o.gl0;
import o.go3;
import o.h9;
import o.j24;
import o.j83;
import o.ja3;
import o.mv2;
import o.nf1;
import o.o7;
import o.rd5;
import o.u9;
import o.uv2;
import o.v73;
import o.vu2;
import o.wq7;
import o.z51;
import o.z9;
import o.zc3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
@Metadata(d1 = {"\u0000ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0003\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 Í\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b:\u0004\u0082\u0001Î\u0001B\u001f\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u001b\u0010\u001a\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00122\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020$H\u0016¢\u0006\u0004\b'\u0010&J\u000f\u0010(\u001a\u00020\u0012H\u0016¢\u0006\u0004\b(\u0010\u0016J\u000f\u0010)\u001a\u00020\u0012H\u0016¢\u0006\u0004\b)\u0010\u0016J\u000f\u0010*\u001a\u00020\u0012H\u0016¢\u0006\u0004\b*\u0010\u0016J\r\u0010+\u001a\u00020\u0012¢\u0006\u0004\b+\u0010\u0016J\u0017\u0010.\u001a\u00020\u00122\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u00122\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b0\u0010/J\u001b\u00103\u001a\u00020\u00122\n\b\u0001\u00102\u001a\u0004\u0018\u000101H\u0017¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0012H\u0017¢\u0006\u0004\b5\u0010\u0016J\u000f\u00106\u001a\u00020\u0012H\u0017¢\u0006\u0004\b6\u0010\u0016J\u000f\u00107\u001a\u00020\u0012H\u0017¢\u0006\u0004\b7\u0010\u0016J3\u0010<\u001a\u00020\u00122\n\b\u0001\u00108\u001a\u0004\u0018\u00010\u000b2\n\b\u0001\u00109\u001a\u0004\u0018\u00010\u000b2\n\b\u0001\u0010;\u001a\u0004\u0018\u00010:H\u0017¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u0012H\u0017¢\u0006\u0004\b>\u0010\u0016J\u000f\u0010?\u001a\u00020\u0012H\u0017¢\u0006\u0004\b?\u0010\u0016J\u001b\u0010@\u001a\u00020\u00122\n\b\u0001\u0010@\u001a\u0004\u0018\u00010\u000bH\u0017¢\u0006\u0004\b@\u0010\u0014J\u000f\u0010A\u001a\u00020\u0012H\u0017¢\u0006\u0004\bA\u0010\u0016J\u000f\u0010B\u001a\u00020\u0012H\u0017¢\u0006\u0004\bB\u0010\u0016J\u0017\u0010E\u001a\u00020\u00122\u0006\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bE\u0010FJ!\u0010I\u001a\u00020\u00122\b\u0010G\u001a\u0004\u0018\u00010\u000b2\u0006\u0010H\u001a\u00020$H\u0016¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020$H\u0017¢\u0006\u0004\bK\u0010&J\u000f\u0010L\u001a\u00020\u0012H\u0017¢\u0006\u0004\bL\u0010\u0016J\u000f\u0010M\u001a\u00020\u000bH\u0017¢\u0006\u0004\bM\u0010NJ\u000f\u0010P\u001a\u00020OH\u0017¢\u0006\u0004\bP\u0010QJ'\u0010T\u001a\u00020\u00122\n\b\u0001\u0010R\u001a\u0004\u0018\u00010$2\n\b\u0001\u0010S\u001a\u0004\u0018\u00010\u000bH\u0017¢\u0006\u0004\bT\u0010UJ\u000f\u0010V\u001a\u00020\u000bH\u0017¢\u0006\u0004\bV\u0010NJ\u0011\u0010X\u001a\u0004\u0018\u00010WH\u0016¢\u0006\u0004\bX\u0010YJ#\u0010\\\u001a\u00020\u00122\b\u0010Z\u001a\u0004\u0018\u00010\u000b2\b\u0010[\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\\\u0010]J\u0011\u0010_\u001a\u0004\u0018\u00010^H\u0016¢\u0006\u0004\b_\u0010`J\u0017\u0010b\u001a\u00020\u00122\u0006\u0010a\u001a\u00020\u0002H\u0016¢\u0006\u0004\bb\u0010cJ#\u0010g\u001a\u00020\u00122\b\u0010d\u001a\u0004\u0018\u00010,2\b\u0010f\u001a\u0004\u0018\u00010eH\u0016¢\u0006\u0004\bg\u0010hJ-\u0010k\u001a\u00020\u00122\b\u0010d\u001a\u0004\u0018\u00010,2\b\u00108\u001a\u0004\u0018\u00010\u000b2\b\u0010j\u001a\u0004\u0018\u00010iH\u0016¢\u0006\u0004\bk\u0010lJ#\u0010m\u001a\u00020\u00122\b\u0010d\u001a\u0004\u0018\u00010,2\b\u00108\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\bm\u0010nJ%\u0010p\u001a\u0004\u0018\u00010o2\b\u0010d\u001a\u0004\u0018\u00010,2\b\u00108\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\bp\u0010qJ\u0019\u0010r\u001a\u00020\u00122\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\br\u0010\u0014J-\u0010u\u001a\u00020\u00122\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010s\u001a\u0004\u0018\u00010\u000b2\b\u0010t\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\bu\u0010vJ-\u0010w\u001a\u00020\u00122\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010s\u001a\u0004\u0018\u00010\u000b2\b\u0010t\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\bw\u0010vJ-\u0010x\u001a\u00020\u00122\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010s\u001a\u0004\u0018\u00010\u000b2\b\u0010t\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\bx\u0010vJ-\u0010y\u001a\u00020\u00122\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010s\u001a\u0004\u0018\u00010\u000b2\b\u0010t\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\by\u0010vJ\u0019\u0010z\u001a\u00020\u00122\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\bz\u0010\u0014J#\u0010}\u001a\u00020\u00122\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010|\u001a\u0004\u0018\u00010{H\u0016¢\u0006\u0004\b}\u0010~J\u0019\u0010\u007f\u001a\u00020\u00122\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u007f\u0010\u0014J\u001b\u0010\u0080\u0001\u001a\u00020\u00122\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0005\b\u0080\u0001\u0010\u0014J\u0011\u0010\u0081\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\b\u0081\u0001\u0010\u0016R\u001b\u0010\n\u001a\u00020\t8\u0006¢\u0006\u0010\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001a\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\u000f\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0005\b\u0088\u0001\u0010NR\u001a\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\u000f\n\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a\u0005\bM\u0010\u008b\u0001R#\u0010\u008e\u0001\u001a\u000b \u008c\u0001*\u0004\u0018\u00010\u000b0\u000b8\u0006¢\u0006\u000e\n\u0005\b\u001a\u0010\u0087\u0001\u001a\u0005\b\u008d\u0001\u0010NR\u001a\u0010\u0090\u0001\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b|\u0010\u008f\u0001R\u001a\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0013\u0010\u0091\u0001R\u001b\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0093\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0015\u0010\u0094\u0001R\u001a\u0010a\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R\u001b\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0098\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0017\u0010\u0099\u0001R\u001a\u0010\u009e\u0001\u001a\u00030\u009b\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R\u0018\u0010'\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R*\u0010¢\u0001\u001a\u00030¡\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¢\u0001\u0010£\u0001\u001a\u0006\b¤\u0001\u0010¥\u0001\"\u0006\b¦\u0001\u0010§\u0001R*\u0010©\u0001\u001a\u00030¨\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b©\u0001\u0010ª\u0001\u001a\u0006\b«\u0001\u0010¬\u0001\"\u0006\b\u00ad\u0001\u0010®\u0001R*\u0010°\u0001\u001a\u00030¯\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b°\u0001\u0010±\u0001\u001a\u0006\b²\u0001\u0010³\u0001\"\u0006\b´\u0001\u0010µ\u0001R*\u0010·\u0001\u001a\u00030¶\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b·\u0001\u0010¸\u0001\u001a\u0006\b¹\u0001\u0010º\u0001\"\u0006\b»\u0001\u0010¼\u0001R)\u0010Ã\u0001\u001a\u0002018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b½\u0001\u0010¾\u0001\u001a\u0006\b¿\u0001\u0010À\u0001\"\u0006\bÁ\u0001\u0010Â\u0001R\u001d\u0010É\u0001\u001a\u00030Ä\u00018\u0006¢\u0006\u0010\n\u0006\bÅ\u0001\u0010Æ\u0001\u001a\u0006\bÇ\u0001\u0010È\u0001R\u0018\u0010Ì\u0001\u001a\u00030\u009b\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bÊ\u0001\u0010Ë\u0001¨\u0006Ï\u0001"}, d2 = {"Lcom/snaptube/ads/mraid/MraidPresenter;", "Lcom/snaptube/ads/mraid/IMraidContract$IMraidAdPresenter;", "Lo/aa;", "Lcom/snaptube/ads/mraid/download/IDownloadInfoChange;", "Lcom/snaptube/ads/mraid/IWebViewObserver;", "Landroidx/lifecycle/g;", "Lcom/snaptube/ads/mraid/handler/IMraidAdHandler;", "Lo/j24;", "Lcom/snaptube/ads_log_v2/AdLogAttributionCache$c;", "Landroid/content/Context;", "mContext", "", "placementId", "Lcom/mopub/mraid/PlacementType;", "placementType", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lcom/mopub/mraid/PlacementType;)V", "source", "Lo/dd8;", f.c, "(Ljava/lang/String;)V", "g", "()V", "i", "Lnet/pubnative/mediation/adapter/model/SnaptubeNativeAdModel;", "snaptubeAdModel", "d", "(Lnet/pubnative/mediation/adapter/model/SnaptubeNativeAdModel;)Ljava/lang/String;", "Landroidx/lifecycle/Lifecycle$Event;", NotificationCompat.CATEGORY_EVENT, "onStateChanged", "(Lo/j24;Landroidx/lifecycle/Lifecycle$Event;)V", "Lcom/snaptube/ads/mraid/IMraidContract$IMraidAdView;", "mraidAdView", "attach", "(Lcom/snaptube/ads/mraid/IMraidContract$IMraidAdView;)V", "", "isViewAttached", "()Z", "isSourceReady", CampaignEx.JSON_NATIVE_VIDEO_RESUME, CampaignEx.JSON_NATIVE_VIDEO_PAUSE, "detach", "release", "Landroid/webkit/WebView;", "webView", "bindWebView", "(Landroid/webkit/WebView;)V", "showWebViewAd", "", "costTime", "render", "(Ljava/lang/Long;)V", "playableStart", "playableEnd", "complete", "url", "pkgName", "", "type", MRAIDPresenter.OPEN, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "showAdFeedback", "close", "error", "startDownload", "pauseDownload", "Lcom/snaptube/ads/mraid/download/H5ApkDownloadInfo;", "downloadInfo", "onDownloadInfoChange", "(Lcom/snaptube/ads/mraid/download/H5ApkDownloadInfo;)V", "packageName", "notifyLaunch", "onAppInstalled", "(Ljava/lang/String;Z)V", "isViewable", "unload", "getPlacementType", "()Ljava/lang/String;", "Lcom/snaptube/ads/mraid/data/OrientationPropertiesData;", "getOrientationProperties", "()Lcom/snaptube/ads/mraid/data/OrientationPropertiesData;", SnapAdConstants.KEY_ALLOW_ORI_CHANGE, SnapAdConstants.KEY_FORCE_ORI, MRAIDPresenter.SET_ORIENTATION_PROPERTIES, "(Ljava/lang/Boolean;Ljava/lang/String;)V", "getState", "Lcom/snaptube/ads/mraid/data/PositionData;", "getCurrentPosition", "()Lcom/snaptube/ads/mraid/data/PositionData;", "action", "json", "commonTrackEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/snaptube/ads_log_v2/AdLogV2Event;", "getAdMetaInfo", "()Lcom/snaptube/ads_log_v2/AdLogV2Event;", "adListener", "setAdListener", "(Lo/aa;)V", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/webkit/RenderProcessGoneDetail;", "detail", "onWebViewRenderError", "(Landroid/webkit/WebView;Landroid/webkit/RenderProcessGoneDetail;)V", "Landroid/graphics/Bitmap;", "favicon", "onWebViewLoadStart", "(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V", "onWebViewLoadEnd", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "Landroid/webkit/WebResourceResponse;", "onInterceptRequest", "(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;", "onAdRequest", "realPlacementId", MediationEventBus.PARAM_PROVIDER, "onAdNetworkRequest", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "onAdFill", "onAdImpression", "onAdClick", "onAdClose", "", "e", "onAdError", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "onAdSkip", "onAdRewarded", "closeAd", "a", "Landroid/content/Context;", "getMContext", "()Landroid/content/Context;", "b", "Ljava/lang/String;", "getPlacementId", c.a, "Lcom/mopub/mraid/PlacementType;", "()Lcom/mopub/mraid/PlacementType;", "kotlin.jvm.PlatformType", "getTag", Format.Fields.TAG, "Lcom/snaptube/ads/mraid/IMraidContract$IMraidAdView;", "playableView", "Lnet/pubnative/mediation/adapter/model/SnaptubeNativeAdModel;", "nativeAdModel", "Lcom/snaptube/ads/mraid/PlayableHybrid;", "Lcom/snaptube/ads/mraid/PlayableHybrid;", "playableHybrid", h.a, "Lo/aa;", "Lcom/snaptube/ads/mraid/IActivityManagerStrategy;", "Lcom/snaptube/ads/mraid/IActivityManagerStrategy;", "activityManagerStrategy", "Landroidx/lifecycle/Lifecycle;", "j", "Landroidx/lifecycle/Lifecycle;", "myLifecycle", CampaignEx.JSON_KEY_AD_K, "Z", "Lo/zc3;", "nativeAdManager", "Lo/zc3;", "getNativeAdManager", "()Lo/zc3;", "setNativeAdManager", "(Lo/zc3;)V", "Lo/o7;", "adCache", "Lo/o7;", "getAdCache", "()Lo/o7;", "setAdCache", "(Lo/o7;)V", "Lo/j83;", "adResourceService", "Lo/j83;", "getAdResourceService", "()Lo/j83;", "setAdResourceService", "(Lo/j83;)V", "Lcom/snaptube/ads/mraid/download/IDownloadDelegate;", "downloadDelegate", "Lcom/snaptube/ads/mraid/download/IDownloadDelegate;", "getDownloadDelegate", "()Lcom/snaptube/ads/mraid/download/IDownloadDelegate;", "setDownloadDelegate", "(Lcom/snaptube/ads/mraid/download/IDownloadDelegate;)V", "l", "J", "getTime", "()J", "setTime", "(J)V", SiteExtractLog.INFO_TIME, "Lo/z51;", "m", "Lo/z51;", "getExceptionHandler", "()Lo/z51;", "exceptionHandler", "getLifecycle", "()Landroidx/lifecycle/Lifecycle;", "lifecycle", "n", "Injector", "ads_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nMraidPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MraidPresenter.kt\ncom/snaptube/ads/mraid/MraidPresenter\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,785:1\n49#2,4:786\n1#3:790\n*S KotlinDebug\n*F\n+ 1 MraidPresenter.kt\ncom/snaptube/ads/mraid/MraidPresenter\n*L\n747#1:786,4\n*E\n"})
/* loaded from: classes3.dex */
public final class MraidPresenter implements IMraidContract.IMraidAdPresenter, aa, IDownloadInfoChange, IWebViewObserver, g, IMraidAdHandler, j24, AdLogAttributionCache.c {
    public static final a n = new a(null);
    public final Context a;
    @Inject
    public o7 adCache;
    @Inject
    public j83 adResourceService;
    public final String b;
    public final PlacementType c;
    public final String d;
    @Inject
    public IDownloadDelegate downloadDelegate;
    public IMraidContract.IMraidAdView e;
    public SnaptubeNativeAdModel f;
    public PlayableHybrid g;
    public aa h;
    public IActivityManagerStrategy i;
    public Lifecycle j;
    public boolean k;
    public long l;
    public final z51 m;
    @Inject
    public zc3 nativeAdManager;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/snaptube/ads/mraid/MraidPresenter$Injector;", "", "Lcom/snaptube/ads/mraid/MraidPresenter;", "mraidPresenter", "Lo/dd8;", "inject", "(Lcom/snaptube/ads/mraid/MraidPresenter;)V", "ads_release"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes3.dex */
    public interface Injector {
        void inject(@NotNull MraidPresenter mraidPresenter);
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public static final class b implements rd5, uv2 {
        public final /* synthetic */ vu2 a;

        public b(vu2 vu2Var) {
            cr3.f(vu2Var, "function");
            this.a = vu2Var;
        }

        @Override // o.uv2
        public final mv2 a() {
            return this.a;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof rd5) && (obj instanceof uv2)) {
                return cr3.a(a(), ((uv2) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }

        @Override // o.rd5
        public final /* synthetic */ void onChanged(Object obj) {
            this.a.invoke(obj);
        }
    }

    public MraidPresenter(@NotNull Context context, @NotNull String str, @NotNull PlacementType placementType) {
        cr3.f(context, "mContext");
        cr3.f(str, "placementId");
        cr3.f(placementType, "placementType");
        this.a = context;
        this.b = str;
        this.c = placementType;
        String simpleName = MraidPresenter.class.getSimpleName();
        this.d = simpleName;
        ProductionEnv.d(simpleName, "context=" + context + "  m = " + this);
        ((Injector) fb1.a(context.getApplicationContext())).inject(this);
        this.m = new MraidPresenter$special$$inlined$CoroutineExceptionHandler$1(z51.t0, this);
    }

    public static final void e(MraidPresenter mraidPresenter, String str, final CountDownLatch countDownLatch, final Ref$ObjectRef ref$ObjectRef) {
        cr3.f(mraidPresenter, "this$0");
        cr3.f(countDownLatch, "$countDownLatch");
        cr3.f(ref$ObjectRef, "$response");
        j83.a.a(mraidPresenter.getAdResourceService(), str, 0L, 2, null).i(mraidPresenter, new b(new vu2() { // from class: com.snaptube.ads.mraid.MraidPresenter$onInterceptRequest$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((bc) obj);
                return dd8.a;
            }

            /* JADX WARN: Type inference failed for: r1v2, types: [android.webkit.WebResourceResponse, T] */
            public final void invoke(@Nullable bc bcVar) {
                if (bcVar != null) {
                    Ref$ObjectRef<WebResourceResponse> ref$ObjectRef2 = ref$ObjectRef;
                    String a2 = bcVar.a();
                    if (a2 != null && a2.length() != 0) {
                        ref$ObjectRef2.element = new WebResourceResponse(bcVar.a(), gl0.b.name(), bcVar.b());
                    }
                }
                countDownLatch.countDown();
            }
        }));
    }

    public static final void h(MraidPresenter mraidPresenter, String str, JSONObject jSONObject) {
        cr3.f(mraidPresenter, "this$0");
        String str2 = mraidPresenter.d;
        ProductionEnv.d(str2, "event=" + str + " json=" + jSONObject);
    }

    @Override // com.snaptube.ads.mraid.IMraidContract.IMraidAdPresenter
    public void attach(@NotNull IMraidContract.IMraidAdView iMraidAdView) {
        final PubnativeAdModel pubnativeAdModel;
        IActivityManagerStrategy iActivityManagerStrategy;
        Activity context;
        Window window;
        cr3.f(iMraidAdView, "mraidAdView");
        long currentTimeMillis = System.currentTimeMillis();
        if (this.i == null) {
            this.i = CmnUtils.INSTANCE.getActivityManagerStrategy(iMraidAdView.getView());
        }
        if (this.i == null) {
            ProductionEnv.d(this.d, "onAttachedToWindow...activityManagerStrategy == null");
            aa aaVar = this.h;
            if (aaVar != null) {
                aaVar.onAdError(this.b, new Throwable("activityManagerStrategy is null"));
            }
        } else {
            if (!iMraidAdView.getView().isHardwareAccelerated() && (iActivityManagerStrategy = this.i) != null && (context = iActivityManagerStrategy.getContext()) != null && (window = context.getWindow()) != null) {
                window.setFlags(16777216, 16777216);
            }
            this.e = iMraidAdView;
            IActivityManagerStrategy iActivityManagerStrategy2 = this.i;
            if (iActivityManagerStrategy2 != null) {
                iActivityManagerStrategy2.init();
                this.j = iActivityManagerStrategy2.getMyLifecycle();
                iActivityManagerStrategy2.getMyLifecycle().a(this);
            }
            String str = null;
            if (getNativeAdManager().a(this.b)) {
                if (getAdCache().a(this.b) != null) {
                    u9 a2 = getAdCache().a(this.b);
                    if (a2 != null) {
                        pubnativeAdModel = a2.c;
                    } else {
                        pubnativeAdModel = null;
                    }
                    if (CmnUtils.INSTANCE.isPlayableAdModelValid(pubnativeAdModel)) {
                        cr3.d(pubnativeAdModel, "null cannot be cast to non-null type net.pubnative.mediation.adapter.model.SnaptubeNativeAdModel");
                        SnaptubeNativeAdModel snaptubeNativeAdModel = (SnaptubeNativeAdModel) pubnativeAdModel;
                        this.f = snaptubeNativeAdModel;
                        if (snaptubeNativeAdModel != null) {
                            snaptubeNativeAdModel.setListener(new PubnativeAdModel.Listener() { // from class: com.snaptube.ads.mraid.MraidPresenter$attach$3
                                @Override // net.pubnative.mediation.request.model.PubnativeAdModel.Listener
                                public void onAdClick(@Nullable PubnativeAdModel pubnativeAdModel2) {
                                    SnaptubeNativeAdModel snaptubeNativeAdModel2;
                                    aa aaVar2;
                                    String tag = MraidPresenter.this.getTag();
                                    snaptubeNativeAdModel2 = MraidPresenter.this.f;
                                    ProductionEnv.d(tag, "playable ad isLoaded onAdClick =" + snaptubeNativeAdModel2);
                                    aaVar2 = MraidPresenter.this.h;
                                    if (aaVar2 != null) {
                                        aaVar2.onAdClick(MraidPresenter.this.getPlacementId(), ((SnaptubeNativeAdModel) pubnativeAdModel).getAdPos(), ((SnaptubeNativeAdModel) pubnativeAdModel).getProvider());
                                    }
                                }

                                @Override // net.pubnative.mediation.request.model.PubnativeAdModel.Listener
                                public void onAdClose(@Nullable PubnativeAdModel pubnativeAdModel2) {
                                    SnaptubeNativeAdModel snaptubeNativeAdModel2;
                                    aa aaVar2;
                                    String tag = MraidPresenter.this.getTag();
                                    snaptubeNativeAdModel2 = MraidPresenter.this.f;
                                    ProductionEnv.d(tag, "playable ad isLoaded onAdClose =" + snaptubeNativeAdModel2);
                                    aaVar2 = MraidPresenter.this.h;
                                    if (aaVar2 != null) {
                                        aaVar2.onAdClose(MraidPresenter.this.getPlacementId());
                                    }
                                }

                                @Override // net.pubnative.mediation.request.model.PubnativeAdModel.Listener
                                public void onAdImpressionConfirmed(@Nullable PubnativeAdModel pubnativeAdModel2) {
                                    SnaptubeNativeAdModel snaptubeNativeAdModel2;
                                    aa aaVar2;
                                    String tag = MraidPresenter.this.getTag();
                                    snaptubeNativeAdModel2 = MraidPresenter.this.f;
                                    ProductionEnv.d(tag, "playable ad isLoaded onAdImpressionConfirmed=" + snaptubeNativeAdModel2);
                                    aaVar2 = MraidPresenter.this.h;
                                    if (aaVar2 != null) {
                                        aaVar2.onAdImpression(MraidPresenter.this.getPlacementId(), ((SnaptubeNativeAdModel) pubnativeAdModel).getAdPos(), ((SnaptubeNativeAdModel) pubnativeAdModel).getProvider());
                                    }
                                }

                                @Override // net.pubnative.mediation.request.model.PubnativeAdModel.Listener
                                public void onAdRewarded(@Nullable PubnativeAdModel pubnativeAdModel2) {
                                    SnaptubeNativeAdModel snaptubeNativeAdModel2;
                                    aa aaVar2;
                                    String tag = MraidPresenter.this.getTag();
                                    snaptubeNativeAdModel2 = MraidPresenter.this.f;
                                    ProductionEnv.d(tag, "playable ad isLoaded onAdRewarded =" + snaptubeNativeAdModel2);
                                    aaVar2 = MraidPresenter.this.h;
                                    if (aaVar2 != null) {
                                        aaVar2.onAdRewarded(MraidPresenter.this.getPlacementId());
                                    }
                                }

                                @Override // net.pubnative.mediation.request.model.PubnativeAdModel.Listener
                                public void onAdSkip(@Nullable PubnativeAdModel pubnativeAdModel2) {
                                    SnaptubeNativeAdModel snaptubeNativeAdModel2;
                                    aa aaVar2;
                                    String tag = MraidPresenter.this.getTag();
                                    snaptubeNativeAdModel2 = MraidPresenter.this.f;
                                    ProductionEnv.d(tag, "playable ad isLoaded onAdSkip =" + snaptubeNativeAdModel2);
                                    aaVar2 = MraidPresenter.this.h;
                                    if (aaVar2 != null) {
                                        aaVar2.onAdSkip(MraidPresenter.this.getPlacementId());
                                    }
                                }
                            });
                        }
                        SnaptubeNativeAdModel snaptubeNativeAdModel2 = this.f;
                        if (snaptubeNativeAdModel2 != null) {
                            str = snaptubeNativeAdModel2.getPreloadResource();
                        }
                        ProductionEnv.d(this.d, "loadAdSource source=" + str);
                        if (str == null) {
                            aa aaVar2 = this.h;
                            if (aaVar2 != null) {
                                aaVar2.onAdError(this.b, new Throwable("ad preload resource is null!"));
                            }
                        } else {
                            f(str);
                        }
                    } else {
                        aa aaVar3 = this.h;
                        if (aaVar3 != null) {
                            aaVar3.onAdError(this.b, new Throwable("ad is not playable ad!"));
                        }
                    }
                }
            } else {
                getNativeAdManager().i(this);
                getNativeAdManager().g(this.b, null, null, false);
            }
        }
        ProductionEnv.d(this.d, "getActivity cost time " + (System.currentTimeMillis() - currentTimeMillis));
    }

    @Override // com.snaptube.ads.mraid.IMraidContract.IMraidAdPresenter
    public void bindWebView(@NotNull WebView webView) {
        PlayableHybrid playableHybrid;
        Activity context;
        cr3.f(webView, "webView");
        try {
            if (ProductionEnv.isLoggable()) {
                WebView.setWebContentsDebuggingEnabled(true);
                de1.g(webView, true);
            }
            IActivityManagerStrategy iActivityManagerStrategy = this.i;
            if (iActivityManagerStrategy != null && (context = iActivityManagerStrategy.getContext()) != null) {
                playableHybrid = new PlayableHybrid(context, webView);
            } else {
                playableHybrid = null;
            }
            this.g = playableHybrid;
            g();
            PlayableHybrid playableHybrid2 = this.g;
            if (playableHybrid2 != null) {
                webView.setWebViewClient(new MraidWebClient(playableHybrid2, this));
                webView.setWebChromeClient(new HybridChromeClient(playableHybrid2));
            }
        } catch (Throwable th) {
            String str = this.d;
            ProductionEnv.d(str, "bindWebView..." + th);
            aa aaVar = this.h;
            if (aaVar != null) {
                aaVar.onAdError(this.b, th);
            }
        }
    }

    @Override // com.snaptube.ads.mraid.handler.IMraidAdHandler
    @HandlerMethod
    public void close() {
        ProductionEnv.d(this.d, "close...");
        SnaptubeNativeAdModel snaptubeNativeAdModel = this.f;
        if (snaptubeNativeAdModel != null) {
            LoggerEventUtils.INSTANCE.logAdClose(snaptubeNativeAdModel);
        }
        aa aaVar = this.h;
        if (aaVar != null) {
            aaVar.onAdClose(this.b);
        }
    }

    @Override // com.snaptube.ads.mraid.IMraidContract.IMraidAdPresenter
    public void closeAd() {
        SnaptubeNativeAdModel snaptubeNativeAdModel = this.f;
        if (snaptubeNativeAdModel != null) {
            LoggerEventUtils.INSTANCE.logAdClose(snaptubeNativeAdModel);
        }
    }

    @Override // com.snaptube.ads.mraid.handler.IMraidAdHandler
    public void commonTrackEvent(@Nullable String str, @Nullable String str2) {
        LoggerEventUtils.INSTANCE.logCommon(str, str2, this.f);
    }

    @Override // com.snaptube.ads.mraid.handler.IMraidAdHandler
    @HandlerMethod
    public void complete() {
        String str = this.d;
        long currentTimeMillis = System.currentTimeMillis();
        ProductionEnv.d(str, "complete " + currentTimeMillis);
        SnaptubeNativeAdModel snaptubeNativeAdModel = this.f;
        if (snaptubeNativeAdModel != null) {
            LoggerEventUtils.INSTANCE.logPlayableComplete(snaptubeNativeAdModel);
        }
    }

    public final String d(SnaptubeNativeAdModel snaptubeNativeAdModel) {
        String preloadResource;
        if (snaptubeNativeAdModel != null && (preloadResource = snaptubeNativeAdModel.getPreloadResource()) != null) {
            if (this.c == PlacementType.INLINE) {
                return CmnUtils.INSTANCE.zipUrlToSubIndex(preloadResource);
            }
            return CmnUtils.INSTANCE.zipUrlToIndex(preloadResource);
        }
        return null;
    }

    @Override // com.snaptube.ads.mraid.IMraidContract.IMraidAdPresenter
    public void detach() {
        Lifecycle myLifecycle;
        View view;
        IMraidContract.IMraidAdView iMraidAdView = this.e;
        if (iMraidAdView != null && (view = iMraidAdView.getView()) != null) {
            view.setLayerType(1, null);
        }
        getNativeAdManager().d(this);
        IActivityManagerStrategy iActivityManagerStrategy = this.i;
        if (iActivityManagerStrategy != null && (myLifecycle = iActivityManagerStrategy.getMyLifecycle()) != null) {
            myLifecycle.d(this);
        }
        EventManager.Companion.getInstance().onStateChange(SnapAdConstants.VALUE_CONTAINER_STATUS_HIDDEN);
        i();
        pause();
    }

    @Override // com.snaptube.ads.mraid.handler.IMraidAdHandler
    @HandlerMethod
    public void error(@Parameter("error") @Nullable String str) {
        String str2;
        String str3 = this.d;
        SnaptubeNativeAdModel snaptubeNativeAdModel = this.f;
        if (snaptubeNativeAdModel != null) {
            str2 = snaptubeNativeAdModel.getPlacementId();
        } else {
            str2 = null;
        }
        ProductionEnv.d(str3, "placementId=" + str2 + " error = " + str);
        LoggerEventUtils.INSTANCE.logPlayableError(this.f, str);
    }

    public final void f(String str) {
        j83.a.b(getAdResourceService(), str, 30000L, 0L, 4, null).i(this, new b(new vu2() { // from class: com.snaptube.ads.mraid.MraidPresenter$preloadResource$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Boolean) obj);
                return dd8.a;
            }

            public final void invoke(Boolean bool) {
                aa aaVar;
                aa aaVar2;
                SnaptubeNativeAdModel snaptubeNativeAdModel;
                SnaptubeNativeAdModel snaptubeNativeAdModel2;
                String tag = MraidPresenter.this.getTag();
                ProductionEnv.d(tag, "adPreloadSource.preload " + bool);
                MraidPresenter mraidPresenter = MraidPresenter.this;
                cr3.e(bool, "it");
                mraidPresenter.k = bool.booleanValue();
                if (bool.booleanValue()) {
                    aaVar2 = MraidPresenter.this.h;
                    if (aaVar2 != null) {
                        String placementId = MraidPresenter.this.getPlacementId();
                        snaptubeNativeAdModel = MraidPresenter.this.f;
                        String adPos = snaptubeNativeAdModel != null ? snaptubeNativeAdModel.getAdPos() : null;
                        snaptubeNativeAdModel2 = MraidPresenter.this.f;
                        aaVar2.onAdFill(placementId, adPos, snaptubeNativeAdModel2 != null ? snaptubeNativeAdModel2.getProvider() : null);
                        return;
                    }
                    return;
                }
                aaVar = MraidPresenter.this.h;
                if (aaVar != null) {
                    aaVar.onAdError(MraidPresenter.this.getPlacementId(), new Throwable("ad zip source download error"));
                }
            }
        }));
    }

    public final void g() {
        ProductionEnv.d(this.d, "registerHandler...");
        v73.d = new ja3() { // from class: o.iw4
            @Override // o.ja3
            public final void a(String str, JSONObject jSONObject) {
                MraidPresenter.h(MraidPresenter.this, str, jSONObject);
            }
        };
        PlayableHybrid playableHybrid = this.g;
        if (playableHybrid != null) {
            EventManager.Companion.getInstance().registerEvent(playableHybrid);
            playableHybrid.registerUrlHandler(new MraidAdHandler(this.a, this, this));
            playableHybrid.registerUrlHandler(new NativeApiUrlHandler(this.a, this));
        }
        ProductionEnv.d(this.d, "registerHandler...end");
    }

    @NotNull
    public final o7 getAdCache() {
        o7 o7Var = this.adCache;
        if (o7Var != null) {
            return o7Var;
        }
        cr3.w("adCache");
        return null;
    }

    @Override // com.snaptube.ads.mraid.handler.IMraidAdHandler
    @Nullable
    public AdLogV2Event getAdMetaInfo() {
        try {
            ProductionEnv.debugLog(this.d, String.valueOf(this.f));
            SnaptubeNativeAdModel snaptubeNativeAdModel = this.f;
            if (snaptubeNativeAdModel != null) {
                return AdLogV2Event.a.b(AdLogV2Action.AD_PLAYABLE).R(new AdLogDataFromAdModel(snaptubeNativeAdModel)).a();
            }
            return null;
        } catch (Throwable th) {
            String str = this.d;
            ProductionEnv.debugLog(str, "getAdMetaInfo " + th);
            return null;
        }
    }

    @NotNull
    public final j83 getAdResourceService() {
        j83 j83Var = this.adResourceService;
        if (j83Var != null) {
            return j83Var;
        }
        cr3.w("adResourceService");
        return null;
    }

    @Override // com.snaptube.ads.mraid.handler.IMraidAdHandler
    @Nullable
    public PositionData getCurrentPosition() {
        View view;
        ProductionEnv.d(this.d, "getCurrentPosition...");
        IMraidContract.IMraidAdView iMraidAdView = this.e;
        if (iMraidAdView != null) {
            view = iMraidAdView.getView();
        } else {
            view = null;
        }
        if (view == null) {
            return null;
        }
        return new PositionData(view.getX(), view.getY(), view.getWidth(), view.getHeight());
    }

    @NotNull
    public final IDownloadDelegate getDownloadDelegate() {
        IDownloadDelegate iDownloadDelegate = this.downloadDelegate;
        if (iDownloadDelegate != null) {
            return iDownloadDelegate;
        }
        cr3.w("downloadDelegate");
        return null;
    }

    @NotNull
    public final z51 getExceptionHandler() {
        return this.m;
    }

    @Override // o.j24
    @NotNull
    public Lifecycle getLifecycle() {
        Lifecycle lifecycle = this.j;
        if (lifecycle == null) {
            cr3.w("myLifecycle");
            return null;
        }
        return lifecycle;
    }

    @NotNull
    public final Context getMContext() {
        return this.a;
    }

    @NotNull
    public final zc3 getNativeAdManager() {
        zc3 zc3Var = this.nativeAdManager;
        if (zc3Var != null) {
            return zc3Var;
        }
        cr3.w("nativeAdManager");
        return null;
    }

    @Override // com.snaptube.ads.mraid.handler.IMraidAdHandler
    @HandlerMethod
    @NotNull
    public OrientationPropertiesData getOrientationProperties() {
        String str;
        ProductionEnv.d(this.d, "getOrientationProperties...");
        int i = this.a.getResources().getConfiguration().orientation;
        boolean z = true;
        if (i != 1) {
            if (i != 2) {
                str = "none";
            } else {
                str = SnapAdConstants.VALUE_ORI_LANDSCAPE;
            }
        } else {
            str = SnapAdConstants.VALUE_ORI_PORTRAIT;
        }
        if (this.c != PlacementType.INTERSTITIAL) {
            z = false;
        }
        return new OrientationPropertiesData(z, str);
    }

    @NotNull
    public final String getPlacementId() {
        return this.b;
    }

    @NotNull
    public final PlacementType getPlacementType() {
        return this.c;
    }

    @Override // com.snaptube.ads.mraid.handler.IMraidAdHandler
    @HandlerMethod
    @NotNull
    public String getState() {
        ProductionEnv.d(this.d, "getState...");
        IActivityManagerStrategy iActivityManagerStrategy = this.i;
        if (iActivityManagerStrategy != null && iActivityManagerStrategy.getMyLifecycle().b() != Lifecycle.State.RESUMED) {
            return SnapAdConstants.VALUE_CONTAINER_STATUS_HIDDEN;
        }
        return "default";
    }

    public final String getTag() {
        return this.d;
    }

    public final long getTime() {
        return this.l;
    }

    public final void i() {
    }

    @Override // com.snaptube.ads.mraid.IMraidContract.IMraidAdPresenter
    public boolean isSourceReady() {
        return this.k;
    }

    @Override // com.snaptube.ads.mraid.IMraidContract.IMraidAdPresenter
    public boolean isViewAttached() {
        if (this.e != null) {
            return true;
        }
        return false;
    }

    @Override // com.snaptube.ads.mraid.handler.IMraidAdHandler
    @HandlerMethod
    public boolean isViewable() {
        View view;
        IMraidContract.IMraidAdView iMraidAdView = this.e;
        boolean z = false;
        if (iMraidAdView != null && (view = iMraidAdView.getView()) != null && view.getVisibility() == 0) {
            z = true;
        }
        String str = this.d;
        ProductionEnv.d(str, "isViewable..." + z);
        return z;
    }

    @Override // o.aa
    public void onAdClick(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        String str4 = this.d;
        ProductionEnv.d(str4, "onAdClick " + str + " realPlacementId=" + str2);
        aa aaVar = this.h;
        if (aaVar != null) {
            aaVar.onAdClick(str, str2, str3);
        }
    }

    @Override // o.aa
    public void onAdClose(@Nullable String str) {
        String str2 = this.d;
        ProductionEnv.d(str2, "onAdClose " + str);
        aa aaVar = this.h;
        if (aaVar != null) {
            aaVar.onAdClose(str);
        }
    }

    @Override // o.aa
    public void onAdError(@Nullable String str, @Nullable Throwable th) {
        String str2 = this.d;
        ProductionEnv.d(str2, "when onAdError " + str + " e=" + th);
        aa aaVar = this.h;
        if (aaVar != null) {
            aaVar.onAdError(str, th);
        }
    }

    @Override // o.aa
    public void onAdFill(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        PubnativeAdModel pubnativeAdModel;
        ProductionEnv.d(this.d, "onAdFill cureentPlacementId=" + this.b + " placementId=" + str + " realPlacementId=" + str2 + " provider=" + str3);
        if (!TextUtils.equals(this.b, str2)) {
            return;
        }
        u9 a2 = getAdCache().a(str);
        String str4 = null;
        if (a2 != null) {
            pubnativeAdModel = a2.c;
        } else {
            pubnativeAdModel = null;
        }
        if (CmnUtils.INSTANCE.isPlayableAdModelValid(pubnativeAdModel)) {
            cr3.d(pubnativeAdModel, "null cannot be cast to non-null type net.pubnative.mediation.adapter.model.SnaptubeNativeAdModel");
            SnaptubeNativeAdModel snaptubeNativeAdModel = (SnaptubeNativeAdModel) pubnativeAdModel;
            this.f = snaptubeNativeAdModel;
            if (snaptubeNativeAdModel != null) {
                str4 = snaptubeNativeAdModel.getPreloadResource();
            }
            ProductionEnv.d(this.d, "onAdFill source = " + str4);
            if (str4 == null) {
                aa aaVar = this.h;
                if (aaVar != null) {
                    aaVar.onAdError(str, new Throwable("ad preload resource is null."));
                }
            } else {
                f(str4);
            }
        } else {
            aa aaVar2 = this.h;
            if (aaVar2 != null) {
                aaVar2.onAdError(str, new Throwable("ad is invalid"));
            }
        }
        ProductionEnv.d(this.d, "onAdFill " + pubnativeAdModel);
    }

    @Override // o.aa
    public /* bridge */ /* synthetic */ void onAdImpression(String str, String str2, String str3, @Nonnull PubnativeAdModel pubnativeAdModel) {
        z9.a(this, str, str2, str3, pubnativeAdModel);
    }

    @Override // o.aa
    public void onAdNetworkRequest(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        String str4 = this.d;
        ProductionEnv.d(str4, "onAdNetworkRequest " + str);
        aa aaVar = this.h;
        if (aaVar != null) {
            aaVar.onAdNetworkRequest(str, str2, str3);
        }
    }

    @Override // o.aa
    public void onAdRequest(@Nullable String str) {
        String str2 = this.d;
        ProductionEnv.d(str2, "onAdRequest " + str);
        aa aaVar = this.h;
        if (aaVar != null) {
            aaVar.onAdRequest(str);
        }
    }

    @Override // o.aa
    public /* bridge */ /* synthetic */ void onAdResourceReady(int i) {
        z9.b(this, i);
    }

    @Override // o.aa
    public void onAdRewarded(@Nullable String str) {
        String str2 = this.d;
        ProductionEnv.d(str2, "onAdRewarded " + str);
        aa aaVar = this.h;
        if (aaVar != null) {
            aaVar.onAdRewarded(str);
        }
    }

    @Override // o.aa
    public void onAdSkip(@Nullable String str) {
        String str2 = this.d;
        ProductionEnv.d(str2, "onAdSkip " + str);
        aa aaVar = this.h;
        if (aaVar != null) {
            aaVar.onAdSkip(str);
        }
    }

    @Override // com.snaptube.ads_log_v2.AdLogAttributionCache.c
    public void onAppInstalled(@Nullable String str, boolean z) {
        if (str != null) {
            EventManager.Companion.getInstance().onInstall(str, 2);
        }
    }

    @Override // com.snaptube.ads.mraid.download.IDownloadInfoChange
    public void onDownloadInfoChange(@NotNull H5ApkDownloadInfo h5ApkDownloadInfo) {
        cr3.f(h5ApkDownloadInfo, "downloadInfo");
        String str = this.d;
        ProductionEnv.d(str, "onDownloadInfoChange..." + h5ApkDownloadInfo);
        EventManager.Companion companion = EventManager.Companion;
        companion.getInstance().onDownload(h5ApkDownloadInfo);
        if (h5ApkDownloadInfo.getStatus() == 3) {
            AdLogAttributionCache.j().g(this);
            companion.getInstance().onInstall(h5ApkDownloadInfo.getPkgName(), 1);
            if (!getDownloadDelegate().installDownloadedApk(h5ApkDownloadInfo.getPkgName())) {
                companion.getInstance().onInstall(h5ApkDownloadInfo.getPkgName(), 3);
            }
        }
    }

    @Override // com.snaptube.ads.mraid.IWebViewObserver
    @Nullable
    public WebResourceResponse onInterceptRequest(@Nullable WebView webView, @Nullable final String str) {
        if (str == null || str.length() == 0 || ((!wq7.M(str, "http", false, 2, null) && !wq7.M(str, "file", false, 2, null)) || webView == null)) {
            return null;
        }
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        webView.post(new Runnable() { // from class: o.hw4
            @Override // java.lang.Runnable
            public final void run() {
                MraidPresenter.e(MraidPresenter.this, str, countDownLatch, ref$ObjectRef);
            }
        });
        countDownLatch.await();
        return (WebResourceResponse) ref$ObjectRef.element;
    }

    @Override // androidx.lifecycle.g
    public void onStateChanged(@NotNull j24 j24Var, @NotNull Lifecycle.Event event) {
        cr3.f(j24Var, "source");
        cr3.f(event, NotificationCompat.CATEGORY_EVENT);
        String str = this.d;
        ProductionEnv.d(str, "Presenter onStateChanged : source = " + j24Var + " event = " + event);
        int i = WhenMappings.$EnumSwitchMapping$0[event.ordinal()];
        if (i != 1) {
            if (i == 2) {
                pause();
                return;
            }
            return;
        }
        resume();
    }

    @Override // com.snaptube.ads.mraid.IWebViewObserver
    public void onWebViewLoadEnd(@Nullable WebView webView, @Nullable String str) {
        String str2;
        ProductionEnv.d(this.d, "onPageFinished..." + str + " " + Thread.currentThread() + " " + (System.currentTimeMillis() - this.l));
        if (webView != null) {
            webView.setVisibility(0);
        }
        if (webView != null) {
            CmnUtils.INSTANCE.notifyWebDeviceEnv(this.a, webView, this.m);
        }
        EventManager.Companion companion = EventManager.Companion;
        companion.getInstance().onReady();
        companion.getInstance().onStateChange("default");
        SnaptubeNativeAdModel snaptubeNativeAdModel = this.f;
        if (snaptubeNativeAdModel != null) {
            LoggerEventUtils.INSTANCE.logAdImpressionInternal(snaptubeNativeAdModel);
            snaptubeNativeAdModel.confirmBeacons("impression", this.a.getApplicationContext());
        }
        aa aaVar = this.h;
        if (aaVar != null) {
            String str3 = this.b;
            SnaptubeNativeAdModel snaptubeNativeAdModel2 = this.f;
            String str4 = null;
            if (snaptubeNativeAdModel2 != null) {
                str2 = snaptubeNativeAdModel2.getPlacementId();
            } else {
                str2 = null;
            }
            SnaptubeNativeAdModel snaptubeNativeAdModel3 = this.f;
            if (snaptubeNativeAdModel3 != null) {
                str4 = snaptubeNativeAdModel3.getProvider();
            }
            aaVar.onAdImpression(str3, str2, str4);
        }
    }

    @Override // com.snaptube.ads.mraid.IWebViewObserver
    public void onWebViewLoadStart(@Nullable WebView webView, @Nullable String str, @Nullable Bitmap bitmap) {
        long currentTimeMillis = System.currentTimeMillis();
        this.l = currentTimeMillis;
        String str2 = this.d;
        ProductionEnv.d(str2, "onPageStarted..." + str + "  " + currentTimeMillis);
        EventManager.Companion.getInstance().onStateChange(SnapAdConstants.VALUE_CONTAINER_STATUS_LOADING);
    }

    @Override // com.snaptube.ads.mraid.IWebViewObserver
    public void onWebViewRenderError(@Nullable WebView webView, @Nullable RenderProcessGoneDetail renderProcessGoneDetail) {
        String str;
        String str2 = this.d;
        if (renderProcessGoneDetail != null) {
            str = renderProcessGoneDetail.toString();
        } else {
            str = null;
        }
        ProductionEnv.d(str2, "onRenderProcessGone..." + str);
        aa aaVar = this.h;
        if (aaVar != null) {
            String str3 = this.b;
            aaVar.onAdError(str3, new Throwable("onRenderProcessGone..." + renderProcessGoneDetail));
        }
    }

    @Override // com.snaptube.ads.mraid.handler.IMraidAdHandler
    @HandlerMethod
    public void open(@Parameter("url") @Nullable String str, @Parameter("pkgName") @Nullable String str2, @Parameter("type") @Nullable Integer num) {
        int i;
        Activity context;
        String str3 = this.d;
        ProductionEnv.d(str3, "open...url=" + str + "  " + str2 + " type=" + num);
        if (num != null) {
            i = num.intValue();
        } else {
            i = 0;
        }
        SnaptubeNativeAdModel snaptubeNativeAdModel = this.f;
        if (this.c == PlacementType.INLINE) {
            IActivityManagerStrategy iActivityManagerStrategy = this.i;
            if (iActivityManagerStrategy != null && (context = iActivityManagerStrategy.getContext()) != null) {
                AdsHybridActivity.Companion.start(context, this.b);
            }
        } else {
            String str4 = null;
            if (str2 != null && str2.length() != 0 && go3.d(this.a, str2)) {
                CmnUtils.INSTANCE.openDeepLink(this.a, str, str2);
            } else if (str2 != null && str2.length() != 0 && str != null && str.length() != 0 && i == 3) {
                getDownloadDelegate().insertAdApkDownloadTask(str2, str, null, null);
                getDownloadDelegate().notifyDownloadInfoChange(this);
            } else if (str != null) {
                CmnUtils.INSTANCE.onPlayableAdClick(this.a, i, str);
            }
            aa aaVar = this.h;
            if (aaVar != null) {
                String str5 = this.b;
                if (snaptubeNativeAdModel != null) {
                    str4 = snaptubeNativeAdModel.getProvider();
                }
                aaVar.onAdClick(str5, str5, str4);
            }
        }
        SnaptubeNativeAdModel snaptubeNativeAdModel2 = this.f;
        if (snaptubeNativeAdModel2 != null) {
            snaptubeNativeAdModel2.confirmBeacons("click", this.a.getApplicationContext());
            LoggerEventUtils.INSTANCE.logAdClick(str2, snaptubeNativeAdModel2);
        }
    }

    @Override // com.snaptube.ads.mraid.IMraidContract.IMraidAdPresenter
    public void pause() {
        ProductionEnv.d(this.d, "pause...");
        PlayableHybrid playableHybrid = this.g;
        if (playableHybrid != null) {
            playableHybrid.onPause();
        }
    }

    @Override // com.snaptube.ads.mraid.handler.IMraidAdHandler
    @HandlerMethod
    public void pauseDownload() {
        String str;
        AppRes appRes;
        AppRes.a baseInfo;
        String str2 = this.d;
        long currentTimeMillis = System.currentTimeMillis();
        ProductionEnv.d(str2, "pauseDownload " + currentTimeMillis);
        SnaptubeNativeAdModel snaptubeNativeAdModel = this.f;
        if (snaptubeNativeAdModel != null && (appRes = snaptubeNativeAdModel.getAppRes()) != null && (baseInfo = appRes.getBaseInfo()) != null) {
            str = baseInfo.a;
        } else {
            str = null;
        }
        if (str != null) {
            getDownloadDelegate().pauseDownloadTask(str);
        }
    }

    @Override // com.snaptube.ads.mraid.handler.IMraidAdHandler
    @HandlerMethod
    public void playableEnd() {
        String str = this.d;
        long currentTimeMillis = System.currentTimeMillis();
        ProductionEnv.d(str, "playableEnd " + currentTimeMillis);
        SnaptubeNativeAdModel snaptubeNativeAdModel = this.f;
        if (snaptubeNativeAdModel != null) {
            LoggerEventUtils.INSTANCE.logPlayableEnd(snaptubeNativeAdModel);
        }
    }

    @Override // com.snaptube.ads.mraid.handler.IMraidAdHandler
    @HandlerMethod
    public void playableStart() {
        String str = this.d;
        long currentTimeMillis = System.currentTimeMillis();
        ProductionEnv.d(str, "playableStart " + currentTimeMillis);
        SnaptubeNativeAdModel snaptubeNativeAdModel = this.f;
        if (snaptubeNativeAdModel != null) {
            LoggerEventUtils.INSTANCE.logPlayableStart(snaptubeNativeAdModel);
        }
    }

    public final void release() {
        PlayableHybrid playableHybrid = this.g;
        if (playableHybrid != null) {
            playableHybrid.onDestroy();
        }
        this.g = null;
    }

    @Override // com.snaptube.ads.mraid.handler.IMraidAdHandler
    @HandlerMethod
    public void render(@Parameter("costTime") @Nullable Long l) {
        String str = this.d;
        ProductionEnv.d(str, "render " + l);
        SnaptubeNativeAdModel snaptubeNativeAdModel = this.f;
        if (snaptubeNativeAdModel != null) {
            LoggerEventUtils.INSTANCE.logRender(snaptubeNativeAdModel, l);
        }
    }

    @Override // com.snaptube.ads.mraid.IMraidContract.IMraidAdPresenter
    public void resume() {
        ProductionEnv.d(this.d, "resume...");
        PlayableHybrid playableHybrid = this.g;
        if (playableHybrid != null) {
            playableHybrid.onResume();
        }
    }

    public final void setAdCache(@NotNull o7 o7Var) {
        cr3.f(o7Var, "<set-?>");
        this.adCache = o7Var;
    }

    @Override // com.snaptube.ads.mraid.IMraidContract.IMraidAdPresenter
    public void setAdListener(@NotNull aa aaVar) {
        cr3.f(aaVar, "adListener");
        this.h = aaVar;
    }

    public final void setAdResourceService(@NotNull j83 j83Var) {
        cr3.f(j83Var, "<set-?>");
        this.adResourceService = j83Var;
    }

    public final void setDownloadDelegate(@NotNull IDownloadDelegate iDownloadDelegate) {
        cr3.f(iDownloadDelegate, "<set-?>");
        this.downloadDelegate = iDownloadDelegate;
    }

    public final void setNativeAdManager(@NotNull zc3 zc3Var) {
        cr3.f(zc3Var, "<set-?>");
        this.nativeAdManager = zc3Var;
    }

    @Override // com.snaptube.ads.mraid.handler.IMraidAdHandler
    @HandlerMethod
    public void setOrientationProperties(@Parameter("allowOrientationChange") @Nullable Boolean bool, @Parameter("forceOrientation") @Nullable String str) {
        IActivityManagerStrategy iActivityManagerStrategy;
        String str2 = this.d;
        PlacementType placementType = this.c;
        ProductionEnv.d(str2, "setOrientationProperties...allowOrientationChange=" + bool + " forceOrientation=" + str + " placementType=" + placementType);
        if (bool != null && str != null && this.c != PlacementType.INLINE) {
            try {
                if (!bool.booleanValue()) {
                    IActivityManagerStrategy iActivityManagerStrategy2 = this.i;
                    if (iActivityManagerStrategy2 != null) {
                        iActivityManagerStrategy2.setOrientation(14);
                    }
                } else {
                    IActivityManagerStrategy iActivityManagerStrategy3 = this.i;
                    if (iActivityManagerStrategy3 != null) {
                        iActivityManagerStrategy3.setOrientation(-1);
                    }
                }
                if (TextUtils.equals(SnapAdConstants.VALUE_ORI_PORTRAIT, str)) {
                    IActivityManagerStrategy iActivityManagerStrategy4 = this.i;
                    if (iActivityManagerStrategy4 != null) {
                        iActivityManagerStrategy4.setOrientation(1);
                    }
                } else if (TextUtils.equals(SnapAdConstants.VALUE_ORI_LANDSCAPE, str) && (iActivityManagerStrategy = this.i) != null) {
                    iActivityManagerStrategy.setOrientation(0);
                }
            } catch (Throwable th) {
                ProductionEnv.errorLog(this.d, th);
            }
        }
    }

    public final void setTime(long j) {
        this.l = j;
    }

    @Override // com.snaptube.ads.mraid.handler.IMraidAdHandler
    @HandlerMethod
    public void showAdFeedback() {
        AdFeedbackActivity.c.b(this.a, this.f);
        h9.d(this.f);
    }

    @Override // com.snaptube.ads.mraid.IMraidContract.IMraidAdPresenter
    public void showWebViewAd(@NotNull WebView webView) {
        cr3.f(webView, "webView");
        String d = d(this.f);
        String str = this.d;
        ProductionEnv.d(str, "h5Index=" + d);
        if (d != null && d.length() != 0) {
            webView.loadUrl(d);
            return;
        }
        aa aaVar = this.h;
        if (aaVar != null) {
            aaVar.onAdError(this.b, new Throwable("playableIndex is null!"));
        }
    }

    @Override // com.snaptube.ads.mraid.handler.IMraidAdHandler
    @HandlerMethod
    public void startDownload() {
        String str;
        AppRes appRes;
        AppRes.a baseInfo;
        String str2 = this.d;
        long currentTimeMillis = System.currentTimeMillis();
        ProductionEnv.d(str2, "startDownload " + currentTimeMillis);
        SnaptubeNativeAdModel snaptubeNativeAdModel = this.f;
        if (snaptubeNativeAdModel != null && (appRes = snaptubeNativeAdModel.getAppRes()) != null && (baseInfo = appRes.getBaseInfo()) != null) {
            str = baseInfo.a;
        } else {
            str = null;
        }
        if (str != null) {
            getDownloadDelegate().startDownloadTask(str);
        }
    }

    @Override // com.snaptube.ads.mraid.handler.IMraidAdHandler
    @HandlerMethod
    public void unload() {
        ProductionEnv.d(this.d, "unload...");
        IMraidContract.IMraidAdView iMraidAdView = this.e;
        if (iMraidAdView != null) {
            iMraidAdView.destroyAdView();
        }
        aa aaVar = this.h;
        if (aaVar != null) {
            aaVar.onAdClose(this.b);
        }
        EventManager.Companion.getInstance().onStateChange(SnapAdConstants.VALUE_CONTAINER_STATUS_HIDDEN);
    }

    @Override // com.snaptube.ads.mraid.handler.IMraidAdHandler
    @HandlerMethod
    @NotNull
    /* renamed from: getPlacementType  reason: collision with other method in class */
    public String mo54getPlacementType() {
        String str = this.d;
        PlacementType placementType = this.c;
        ProductionEnv.d(str, "getPlacementType..." + placementType);
        return this.c.toString();
    }

    @Override // o.aa
    public void onAdImpression(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        aa aaVar = this.h;
        if (aaVar != null) {
            aaVar.onAdImpression(str, str2, str3);
        }
        String str4 = this.d;
        ProductionEnv.d(str4, "onAdImpression " + str + " realPlacementId=" + str2);
    }
}
