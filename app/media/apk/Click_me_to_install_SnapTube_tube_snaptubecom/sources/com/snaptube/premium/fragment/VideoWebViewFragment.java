package com.snaptube.premium.fragment;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.animation.DecelerateInterpolator;
import android.webkit.CookieManager;
import android.webkit.JsPromptResult;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.phoenix.download.DownloadInfo;
import com.phoenix.slog.SnapTubeLogger;
import com.phoenix.slog.SnapTubeLoggerManager;
import com.snaptube.ads.AdFlavor;
import com.snaptube.ads.base.AdsPos;
import com.snaptube.ads.nativead.AdView;
import com.snaptube.base.BaseFragment;
import com.snaptube.dataadapter.IYouTubeDataAdapter;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.dataadapter.youtube.BaseYoutubeDataAdapter;
import com.snaptube.dataadapter.youtube.Constants;
import com.snaptube.downloader.logic.BannerDLGuide;
import com.snaptube.extractor.pluginlib.models.ExtractResult;
import com.snaptube.extractor.pluginlib.models.TrackerModel;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.extractor.pluginlib.models.YouTubePlaybackModel;
import com.snaptube.extractor.pluginlib.models.YouTubePlaylist;
import com.snaptube.extractor.pluginlib.utils.MediaUtil;
import com.snaptube.mixed_list.view.FABBatchDownload;
import com.snaptube.plugin.extension.nonlifecycle.root.ChooseFormatFragment;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.anim.Animations;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.app.d;
import com.snaptube.premium.batch_download.BatchVideoSelectManager;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.dialog.BatchDownloadFormatFragment;
import com.snaptube.premium.fragment.VideoWebViewFragment;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.share.SharePopupFragment;
import com.snaptube.premium.views.VideoEnabledWebView;
import com.snaptube.premium.webview.PluginForIndividualVideoSites;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.snaptube.util.ProductionEnv;
import com.snaptube.video.videoextractor.net.HttpHeader;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.InputMethodHelper;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.base.view.c;
import io.intercom.android.sdk.models.carousel.AppearanceType;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Pattern;
import javax.inject.Inject;
import kotlin.Pair;
import net.pubnative.mediation.adapter.model.SnaptubeNativeAdModel;
import o.aa7;
import o.az2;
import o.b43;
import o.bo6;
import o.c09;
import o.cb2;
import o.dd7;
import o.dy4;
import o.ef5;
import o.en0;
import o.f25;
import o.fz8;
import o.hb9;
import o.ho3;
import o.ib2;
import o.ih3;
import o.ir1;
import o.j93;
import o.k3;
import o.kj;
import o.l7;
import o.lz8;
import o.m7;
import o.mb9;
import o.nd0;
import o.nf3;
import o.nh7;
import o.o25;
import o.og8;
import o.oj8;
import o.pn0;
import o.py5;
import o.py8;
import o.q45;
import o.q48;
import o.q99;
import o.qf5;
import o.qt4;
import o.qx7;
import o.qy5;
import o.ry5;
import o.sr8;
import o.u56;
import o.uo1;
import o.v3;
import o.vs4;
import o.vv7;
import o.w3;
import o.w67;
import o.wc3;
import o.xp1;
import o.yc0;
import o.yv6;
import o.z5;
import o.zd;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class VideoWebViewFragment extends BaseFragment implements yv6, sr8.b, ef5, f25, j93, com.snaptube.premium.batch_download.a {
    public static final String[] P0 = {"vimeo.com", "facebook.com", "getsnap.link"};
    public static final String[] Q0 = {"facebook.com"};
    public static final String[] R0 = {"vimeo.com", "facebook.com"};
    public static final String[] S0 = {"snaptube.in", "snaptubevideo.com", "accounts.google.com"};
    public static final String[] T0 = {"instagram.com"};
    public static final String[] U0 = {"com.facebook.katana", "com.instagram.android", "com.zhiliaoapp.musically"};
    public static boolean V0 = false;
    public FABBatchDownload B;
    public FabLoadingView C;
    public ProgressBar D;
    @Inject
    ih3 D0;
    public sr8 E;
    @Inject
    wc3 E0;
    public o25 F;
    @Inject
    IYouTubeDataAdapter F0;
    public View G;
    public b43 G0;
    public ViewGroup H;
    public WebView I;
    public View J;
    public w J0;
    public View K;
    public WebChromeClient.CustomViewCallback L;
    public EditText M;
    public int N;
    public String O;
    public String P;
    public String Q;
    public z R;
    public y S;
    public qf5 T;
    public int U;
    public VideoInfo V;
    public boolean W;
    public w67 X;
    public String Y;
    public String Z;
    public String f0;
    public Context g;
    public List h;
    public com.snaptube.premium.webview.c j;
    public ValueCallback l;
    public ValueCallback m;
    public String n;
    public AdView w0;
    public String x;
    public ViewGroup x0;
    public String y;
    public String z;
    public final m7 f = new m7();
    public boolean i = true;
    public boolean k = false;

    /* renamed from: o  reason: collision with root package name */
    public boolean f438o = false;
    public boolean p = false;
    public boolean q = false;
    public boolean r = false;
    public boolean s = true;
    public boolean t = false;
    public boolean u = true;
    public int v = 0;
    public long w = 0;
    public final Handler A = new x(this);
    public boolean v0 = false;
    public boolean y0 = false;
    public boolean z0 = true;
    public String A0 = null;
    public boolean B0 = false;
    public String C0 = null;
    public BatchVideoSelectManager H0 = new BatchVideoSelectManager();
    public String I0 = null;
    public boolean K0 = false;
    public final String L0 = "youtube-webview-playlist-guide-shown";
    public final String M0 = "https://m.youtube.com/feed/account";
    public final View.OnClickListener N0 = new View.OnClickListener() { // from class: o.nr8
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            VideoWebViewFragment.this.c4(view);
        }
    };
    public final View.OnClickListener O0 = new View.OnClickListener() { // from class: o.or8
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            VideoWebViewFragment.this.b4(view);
        }
    };

    /* loaded from: classes4.dex */
    public enum DownloadButtonStatus {
        GONE,
        DISABLE_NOT_IN_DETAIL_PAGE,
        DISABLE_WAIT_FOR_VIDEO_TAG,
        ENABLE,
        ENABLE_BY_VIDEO_TAG,
        ENABLE_BY_JSBRIDGE,
        LOADING,
        MULTI_SELECT
    }

    /* loaded from: classes4.dex */
    public static class FullscreenHolder extends FrameLayout {
        public FullscreenHolder(Context context) {
            super(context);
        }
    }

    /* loaded from: classes4.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.snaptube.premium.webview.c cVar;
            if ((TextUtils.isEmpty(VideoWebViewFragment.this.n) || !VideoWebViewFragment.this.n.startsWith(Constants.MOBILE_BASE_URL) || VideoWebViewFragment.this.getActivity() == null || !oj8.m(VideoWebViewFragment.this.getActivity())) && (cVar = VideoWebViewFragment.this.j) != null) {
                cVar.m();
            }
        }
    }

    /* loaded from: classes4.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            VideoWebViewFragment videoWebViewFragment = VideoWebViewFragment.this;
            videoWebViewFragment.u4(videoWebViewFragment.m());
        }
    }

    /* loaded from: classes4.dex */
    public class c implements ChooseFormatFragment.b {
        public c() {
        }

        @Override // com.snaptube.plugin.extension.nonlifecycle.root.ChooseFormatFragment.b
        public void a(String str) {
            VideoWebViewFragment.this.k4(str, true);
        }
    }

    /* loaded from: classes4.dex */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            WebView webView = VideoWebViewFragment.this.I;
            if (webView != null) {
                webView.reload();
            }
            VideoWebViewFragment.this.I4(false);
        }
    }

    /* loaded from: classes4.dex */
    public class e implements DialogInterface.OnClickListener {
        public final /* synthetic */ String a;

        public e(String str) {
            this.a = str;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            ir1.a(this.a, VideoWebViewFragment.this.O);
        }
    }

    /* loaded from: classes4.dex */
    public class f implements Runnable {
        public final /* synthetic */ String a;

        public f(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoWebViewFragment.this.j4(this.a);
        }
    }

    /* loaded from: classes4.dex */
    public class g implements v3 {
        public g() {
        }

        @Override // o.v3
        public void call() {
        }
    }

    /* loaded from: classes4.dex */
    public class h implements w3 {
        public h() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            ProductionEnv.throwExceptForDebugging(th);
        }
    }

    /* loaded from: classes4.dex */
    public class i implements ChooseFormatFragment.b {
        public i() {
        }

        @Override // com.snaptube.plugin.extension.nonlifecycle.root.ChooseFormatFragment.b
        public void a(String str) {
            VideoWebViewFragment.this.k4(str, true);
        }
    }

    /* loaded from: classes4.dex */
    public class j implements ChooseFormatFragment.b {
        public j() {
        }

        @Override // com.snaptube.plugin.extension.nonlifecycle.root.ChooseFormatFragment.b
        public void a(String str) {
            VideoWebViewFragment.this.k4(str, true);
        }
    }

    /* loaded from: classes4.dex */
    public class k implements View.OnFocusChangeListener {
        public k() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z) {
            if (z) {
                VideoWebViewFragment.this.Y4(((WebView) view).getUrl());
            }
        }
    }

    /* loaded from: classes4.dex */
    public class l implements DialogInterface.OnClickListener {
        public final /* synthetic */ SharedPreferences a;

        public l(SharedPreferences sharedPreferences) {
            this.a = sharedPreferences;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            this.a.edit().putBoolean("youtube-webview-playlist-guide-shown", true).apply();
            VideoWebViewFragment.V0 = false;
        }
    }

    /* loaded from: classes4.dex */
    public class m implements DialogInterface.OnClickListener {
        public final /* synthetic */ SharedPreferences a;

        public m(SharedPreferences sharedPreferences) {
            this.a = sharedPreferences;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            VideoWebViewFragment.this.j4("https://m.youtube.com/feed/account");
            this.a.edit().putBoolean("youtube-webview-playlist-guide-shown", true).apply();
            VideoWebViewFragment.V0 = false;
        }
    }

    /* loaded from: classes4.dex */
    public static /* synthetic */ class n {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[DownloadButtonStatus.values().length];
            a = iArr;
            try {
                iArr[DownloadButtonStatus.DISABLE_NOT_IN_DETAIL_PAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[DownloadButtonStatus.DISABLE_WAIT_FOR_VIDEO_TAG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[DownloadButtonStatus.ENABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[DownloadButtonStatus.ENABLE_BY_VIDEO_TAG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[DownloadButtonStatus.ENABLE_BY_JSBRIDGE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[DownloadButtonStatus.MULTI_SELECT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[DownloadButtonStatus.LOADING.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[DownloadButtonStatus.GONE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* loaded from: classes4.dex */
    public class o implements w3 {
        public o() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(RxBus.d dVar) {
            String str;
            Object obj = dVar.d;
            if (obj instanceof String) {
                str = (String) obj;
            } else {
                str = null;
            }
            if (VideoWebViewFragment.this.w0 != null && TextUtils.equals(VideoWebViewFragment.this.w0.getPlacementAlias(), str)) {
                VideoWebViewFragment.this.v0 = false;
                yc0 yc0Var = yc0.a;
                yc0Var.j(VideoWebViewFragment.this.x0);
                yc0Var.i();
                VideoWebViewFragment.this.x0.setVisibility(8);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class p implements w3 {
        public p() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            ProductionEnv.logException("RxjavaExecuteException", th);
        }
    }

    /* loaded from: classes4.dex */
    public class q implements Runnable {
        public q() {
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoWebViewFragment videoWebViewFragment = VideoWebViewFragment.this;
            videoWebViewFragment.j4(videoWebViewFragment.n);
            VideoWebViewFragment videoWebViewFragment2 = VideoWebViewFragment.this;
            videoWebViewFragment2.U4(videoWebViewFragment2.n);
        }
    }

    /* loaded from: classes4.dex */
    public class r implements Runnable {
        public r() {
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoWebViewFragment videoWebViewFragment = VideoWebViewFragment.this;
            videoWebViewFragment.t4(videoWebViewFragment.n, true, true);
        }
    }

    /* loaded from: classes4.dex */
    public class s implements InputMethodHelper.c {
        public int a = 0;

        public s() {
        }

        @Override // com.wandoujia.base.utils.InputMethodHelper.c
        public void a(Rect rect, boolean z) {
            boolean z2;
            int height = rect.height();
            int i = this.a;
            if (i == height) {
                return;
            }
            if (height - i > 200) {
                this.a = height;
                z2 = true;
            } else {
                z2 = false;
            }
            if (this.a - height > 200) {
                this.a = height;
                z2 = false;
            }
            if (VideoWebViewFragment.this.w0 == null) {
                return;
            }
            if (z2) {
                VideoWebViewFragment.this.w0.setVisibility(8);
            } else {
                VideoWebViewFragment.this.w0.setVisibility(0);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class t implements Runnable {
        public final /* synthetic */ String a;

        public t(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.snaptube.premium.webview.c cVar;
            if (!dy4.c(this.a) || (cVar = VideoWebViewFragment.this.j) == null) {
                VideoWebViewFragment.this.t4(this.a, true, true);
            } else {
                cVar.n(true);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class u implements View.OnClickListener {
        public final /* synthetic */ String a;

        public u(String str) {
            this.a = str;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            VideoWebViewFragment.this.t4(this.a, true, false);
        }
    }

    /* loaded from: classes4.dex */
    public class v implements View.OnClickListener {
        public final /* synthetic */ String a;

        public v(String str) {
            this.a = str;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            VideoWebViewFragment.this.t4(this.a, true, false);
            VideoWebViewFragment.this.z3(DownloadButtonStatus.DISABLE_WAIT_FOR_VIDEO_TAG, null);
        }
    }

    /* loaded from: classes4.dex */
    public static class w implements AdView.d {
        @Override // com.snaptube.ads.nativead.AdView.d
        public void a() {
        }

        @Override // com.snaptube.ads.nativead.AdView.d
        public void onAdShow() {
            yc0.a.h();
        }
    }

    /* loaded from: classes4.dex */
    public static class x extends Handler {
        public WeakReference a;

        public x(VideoWebViewFragment videoWebViewFragment) {
            this.a = new WeakReference(videoWebViewFragment);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            VideoWebViewFragment videoWebViewFragment = (VideoWebViewFragment) this.a.get();
            if (videoWebViewFragment != null && videoWebViewFragment.getActivity() != null) {
                int i = message.what;
                if (i == 25) {
                    videoWebViewFragment.Z4();
                    return;
                }
                boolean z = false;
                switch (i) {
                    case 1:
                        removeMessages(1);
                        videoWebViewFragment.R4((String) message.obj);
                        return;
                    case 2:
                        videoWebViewFragment.z3(DownloadButtonStatus.DISABLE_WAIT_FOR_VIDEO_TAG, null);
                        return;
                    case 3:
                        VideoInfo videoInfo = (VideoInfo) message.obj;
                        videoWebViewFragment.V = videoInfo;
                        videoWebViewFragment.z3(DownloadButtonStatus.ENABLE_BY_VIDEO_TAG, videoInfo.getSource());
                        return;
                    case 4:
                        videoWebViewFragment.t4((String) message.obj, true, false);
                        return;
                    case 5:
                        u56.b();
                        videoWebViewFragment.w4();
                        Object obj = message.obj;
                        if (obj != null && (obj instanceof ExtractResult)) {
                            ExtractResult extractResult = (ExtractResult) obj;
                            if (message.arg1 != 256) {
                                z = true;
                            }
                            videoWebViewFragment.r4(extractResult, z);
                            return;
                        }
                        q48.e(videoWebViewFragment.getActivity(), R.string.video_info_query_failure);
                        return;
                    case 6:
                        videoWebViewFragment.z3(DownloadButtonStatus.ENABLE_BY_JSBRIDGE, null);
                        return;
                    case 7:
                        removeMessages(8);
                        videoWebViewFragment.x4(message.obj);
                        return;
                    case 8:
                        u56.b();
                        return;
                    case 9:
                        videoWebViewFragment.z3(DownloadButtonStatus.GONE, null);
                        return;
                    default:
                        switch (i) {
                            case 16:
                                videoWebViewFragment.z3(DownloadButtonStatus.DISABLE_WAIT_FOR_VIDEO_TAG, null);
                                return;
                            case 17:
                                videoWebViewFragment.L4((aa7) message.obj);
                                return;
                            case 18:
                                videoWebViewFragment.A3((uo1) message.obj);
                                return;
                            case 19:
                                Object obj2 = message.obj;
                                if (obj2 != null && (obj2 instanceof YouTubePlaylist)) {
                                    videoWebViewFragment.s4((YouTubePlaylist) obj2);
                                    return;
                                } else {
                                    q48.e(videoWebViewFragment.getActivity(), R.string.video_info_query_failure);
                                    return;
                                }
                            case 20:
                                videoWebViewFragment.z3(DownloadButtonStatus.LOADING, null);
                                return;
                            case 21:
                                videoWebViewFragment.z3(DownloadButtonStatus.MULTI_SELECT, null);
                                return;
                            case 22:
                                videoWebViewFragment.H4((String) message.obj);
                                return;
                            case 23:
                                videoWebViewFragment.Q4(message);
                                return;
                            default:
                                switch (i) {
                                    case 32:
                                        videoWebViewFragment.p4();
                                        return;
                                    case 33:
                                        videoWebViewFragment.O3(message);
                                        return;
                                    case 34:
                                        videoWebViewFragment.B3((String) message.obj);
                                        return;
                                    case 35:
                                        if (videoWebViewFragment.getContext() != null && (message.obj instanceof String)) {
                                            fz8.a.b(videoWebViewFragment.getContext(), (String) message.obj, null);
                                            return;
                                        }
                                        return;
                                    default:
                                        return;
                                }
                        }
                }
            }
        }
    }

    /* loaded from: classes4.dex */
    public interface y {
        void a0();

        void k0();
    }

    /* loaded from: classes4.dex */
    public interface z {
        void a(String str);
    }

    private void A4(String str) {
        ProductionEnv.debugLog("VideoWebView", "onUrlChanged: url= " + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.A.sendEmptyMessage(8);
        this.x = str;
        this.z = null;
        this.V = null;
        U4(str);
        z3(V4(str), null);
        Y4(str);
        this.A.removeMessages(1);
        if (PhoenixApplication.N().k(str)) {
            Handler handler = this.A;
            handler.sendMessageDelayed(handler.obtainMessage(1, str), 500L);
        }
        List<com.snaptube.premium.webview.f> list = this.h;
        if (list != null) {
            for (com.snaptube.premium.webview.f fVar : list) {
                fVar.a(str);
            }
        }
        X4();
    }

    public static boolean K4(String str) {
        if (q99.H(S0, str) || str.startsWith("file:///") || q99.H(Q0, str)) {
            return false;
        }
        return true;
    }

    public static boolean R3(String str) {
        return q99.H(P0, str);
    }

    public static boolean S3(String str) {
        List<String> pathSegments;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Uri parse = Uri.parse(str);
        try {
            if (q99.H(T0, str) && (pathSegments = parse.getPathSegments()) != null && pathSegments.size() > 0) {
                if (TtmlNode.TAG_P.equals(parse.getPathSegments().get(0))) {
                    return true;
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return false;
    }

    public static boolean T3(String str) {
        if (PhoenixApplication.N().k(str) && (R3(str) || PhoenixApplication.N().l(str))) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ void Y3(TaskInfo taskInfo) {
        ho3.g(taskInfo.i());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y4(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String g2 = og8.g(str);
        EditText editText = this.M;
        if (editText != null) {
            if (TextUtils.isEmpty(g2)) {
                g2 = str;
            }
            editText.setText(g2);
        }
        z zVar = this.R;
        if (zVar != null) {
            zVar.a(str);
        }
    }

    public static /* synthetic */ void Z3(String str) {
        Context y2 = PhoenixApplication.y();
        q48.h(y2, y2.getResources().getString(R.string.toast_start_downloading, str));
    }

    @Override // o.f25
    public void A1() {
    }

    public final void A3(uo1 uo1Var) {
        w67 w67Var = this.X;
        if (w67Var != null) {
            w67Var.h(getContext(), uo1Var);
        }
    }

    @Override // o.f25
    public boolean B1() {
        sr8 sr8Var = this.E;
        if (sr8Var == null) {
            return false;
        }
        return sr8Var.e();
    }

    public final void B3(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String[] split = str.split("\\|");
        for (int length = split.length - 1; length >= 0; length--) {
            if (split[length].startsWith("https:") || split[length].startsWith("http:")) {
                str2 = split[length];
                break;
            }
        }
        str2 = null;
        if (str2 != null) {
            SnapTubeLoggerManager.Instance.reportFeedbackExtractorLog(str2);
        }
    }

    public final void B4(String[] strArr) {
        String str;
        if (strArr != null && strArr.length == 1) {
            String str2 = strArr[0];
            if (!TextUtils.isEmpty(str2)) {
                String lowerCase = str2.toLowerCase();
                if (lowerCase.contains("video")) {
                    str = "video/*";
                } else if (lowerCase.contains(AppearanceType.IMAGE)) {
                    str = "image/*";
                }
                Intent intent = new Intent("android.intent.action.GET_CONTENT");
                intent.addCategory("android.intent.category.OPENABLE");
                intent.setType(str);
                startActivityForResult(Intent.createChooser(intent, getActivity().getString(R.string.select_image)), 10000);
            }
        }
        str = "*/*";
        Intent intent2 = new Intent("android.intent.action.GET_CONTENT");
        intent2.addCategory("android.intent.category.OPENABLE");
        intent2.setType(str);
        startActivityForResult(Intent.createChooser(intent2, getActivity().getString(R.string.select_image)), 10000);
    }

    public VideoEnabledWebView C3(Context context, View view) {
        return (VideoEnabledWebView) com.snaptube.premium.web.a.a(context, (ViewGroup) view.findViewById(R.id.container_webview), VideoEnabledWebView.class);
    }

    public final void C4(VideoInfo videoInfo, boolean z2) {
        if (cb2.a.c()) {
            RxBus.d().g(1221, videoInfo.getSource());
        } else {
            new pn0.a().c(new pn0.c().m(this.O).i("jump_from_web")).g(videoInfo).f(Collections.singletonList(videoInfo.getSource()), z2, getActivity());
        }
    }

    public String D3(Bundle bundle) {
        String str;
        if (bundle != null) {
            str = bundle.getString("url");
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            return Config.n;
        }
        return str;
    }

    public final boolean D4(String str, boolean z2, boolean z3) {
        String str2;
        if (z3) {
            str2 = "download_button_auto_click";
        } else {
            str2 = "download_button_click";
        }
        qx7.a(str2);
        if (!TextUtils.isEmpty(str) && getActivity() != null && !getActivity().isFinishing()) {
            if (dy4.k(str)) {
                o4(str, this.O);
                return false;
            }
            VideoInfo videoInfo = this.V;
            if (videoInfo != null && TextUtils.equals(videoInfo.getSource(), str)) {
                new pn0.a().c(new pn0.c().m(this.O).i("jump_from_web")).g(this.V).f(Collections.singletonList(this.V.getSource()), z2, getActivity());
                return true;
            }
            new pn0.a().e(new i()).c(new pn0.c().m(this.O).i("jump_from_web")).f(Collections.singletonList(str), z2, getActivity());
        }
        return false;
    }

    public final String E3() {
        String str;
        CharSequence text;
        ClipboardManager clipboardManager = (ClipboardManager) getActivity().getSystemService("clipboard");
        if (clipboardManager.hasPrimaryClip() && clipboardManager.getPrimaryClip().getItemCount() > 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
            str = text.toString();
        } else {
            str = null;
        }
        if (!S3(str)) {
            return null;
        }
        return str;
    }

    public final void E4(View view, WebView webView) {
        ((ViewGroup) view.findViewById(R.id.container_webview)).removeView(webView);
    }

    @Override // o.sr8.b
    public void F1(WebView webView, String str) {
        N4(null);
        N3();
    }

    public View F3(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return layoutInflater.inflate(R.layout.video_webview_container_layout, viewGroup, false);
    }

    public final void F4(String str, Intent intent) {
        if (intent == null) {
            return;
        }
        ReportPropertyBuilder.e().setEventName("Trigger").setAction("click_intent_url").setProperty("content_url", str).setProperty("arg1", intent.toUri(1)).reportEvent();
    }

    public ViewGroup G3(View view) {
        return (ViewGroup) view.findViewById(R.id.webview_container);
    }

    public void G4(qf5 qf5Var) {
        this.T = qf5Var;
    }

    public String H3() {
        return "webview";
    }

    public void H4(String str) {
        this.Y = str;
    }

    @Override // o.sr8.b
    public void I1(WebView webView) {
        E4(this.G, webView);
    }

    public final String I3() {
        if (!TextUtils.isEmpty(this.Y)) {
            return this.Y;
        }
        return m();
    }

    public final void I4(boolean z2) {
        View findViewById;
        int i2;
        if (getView() == null || (findViewById = getView().findViewById(R.id.list_no_network_tips_view)) == null) {
            return;
        }
        if (z2) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        findViewById.setVisibility(i2);
        findViewById.setOnClickListener(new d());
    }

    public String J3() {
        WebView webView;
        sr8 sr8Var = this.E;
        if (sr8Var != null && (webView = sr8Var.d) != null) {
            return webView.getTitle();
        }
        return null;
    }

    public final void J4(View view, boolean z2) {
        int i2;
        this.x0 = (ViewGroup) view.findViewById(R.id.ad_container);
        AdView adView = (AdView) view.findViewById(R.id.adview);
        this.w0 = adView;
        if (this.x0 != null && adView != null && PhoenixApplication.B().m()) {
            if (!yc0.a.b()) {
                z2 = false;
            }
            this.v0 = z2;
            this.x0.setVisibility(8);
            if (!z2) {
                return;
            }
            AdsPos adsPos = AdsPos.NATIVE_BROWSER_BANNER;
            int b0 = PhoenixApplication.B().x().b0(adsPos.pos());
            boolean s0 = PhoenixApplication.B().x().s0(adsPos.pos());
            AdFlavor findByFlavor = AdFlavor.findByFlavor(b0);
            AdView adView2 = this.w0;
            if (findByFlavor == null) {
                i2 = R.layout.card_ad_unit_youtube_details_top_banner;
            } else {
                i2 = findByFlavor.resId;
            }
            adView2.setLayoutId(i2);
            this.w0.setPlacementAlias(adsPos.pos());
            this.w0.setShowCtaAction(s0);
            w wVar = new w();
            this.J0 = wVar;
            this.w0.setAdShowListener(wVar);
            RxBus.d().c(1052).g(RxBus.f).g(A2()).s0(new o(), new p());
            return;
        }
        this.v0 = false;
    }

    public boolean K3() {
        if (M3()) {
            return true;
        }
        sr8 sr8Var = this.E;
        if (sr8Var != null && sr8Var.d()) {
            return true;
        }
        return false;
    }

    public final boolean L3(String str, String str2, String str3) {
        final TaskInfo taskInfo;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String b2 = vs4.b(str);
        if (TextUtils.isEmpty(b2)) {
            b2 = vs4.c().a(str3);
        }
        Uri parse = Uri.parse(str);
        String queryParameter = parse.getQueryParameter("packageName");
        if (TextUtils.isEmpty(queryParameter)) {
            queryParameter = parse.getQueryParameter("id");
        }
        String queryParameter2 = parse.getQueryParameter("adsource");
        String queryParameter3 = parse.getQueryParameter("thumbnailUrl");
        final String queryParameter4 = parse.getQueryParameter("title");
        String queryParameter5 = parse.getQueryParameter("launchAfterInstall");
        if (TextUtils.isEmpty(queryParameter4)) {
            queryParameter4 = queryParameter;
        }
        if (!TextUtils.equals(b2, "apk") || TextUtils.isEmpty(queryParameter) || !TextUtils.equals(queryParameter2, SnaptubeNativeAdModel.NETWORK_NAME)) {
            return false;
        }
        if (TextUtils.equals("true", queryParameter5)) {
            com.snaptube.ads.selfbuild.b.c().b(queryParameter);
        }
        String f2 = zd.f(queryParameter);
        Iterator it2 = TaskInfoDBUtils.u0().iterator();
        while (true) {
            if (it2.hasNext()) {
                taskInfo = (TaskInfo) it2.next();
                if ((taskInfo instanceof com.snaptube.taskManager.datasets.a) && TextUtils.equals(((com.snaptube.taskManager.datasets.a) taskInfo).getPackageName(), queryParameter)) {
                    break;
                }
            } else {
                taskInfo = null;
                break;
            }
        }
        if (taskInfo != null && taskInfo.i == TaskInfo.TaskStatus.FINISH) {
            this.A.post(new Runnable() { // from class: o.qr8
                @Override // java.lang.Runnable
                public final void run() {
                    VideoWebViewFragment.Y3(TaskInfo.this);
                }
            });
            return true;
        }
        if (taskInfo == null) {
            com.snaptube.taskManager.datasets.a aVar = new com.snaptube.taskManager.datasets.a();
            aVar.a0(queryParameter);
            aVar.w = f2;
            aVar.r = DownloadInfo.ContentType.APP;
            aVar.k = queryParameter4;
            aVar.f487o = str;
            aVar.l = queryParameter3;
            aVar.P(zd.g(queryParameter));
            aVar.B = TaskInfo.ContentType.APK;
            TaskInfoDBUtils.j(aVar, null);
        }
        this.A.post(new Runnable() { // from class: o.rr8
            @Override // java.lang.Runnable
            public final void run() {
                VideoWebViewFragment.Z3(queryParameter4);
            }
        });
        return true;
    }

    public final void L4(aa7 aa7Var) {
        w67 w67Var = this.X;
        if (w67Var != null) {
            w67Var.r(getActivity(), aa7Var);
        }
    }

    public final boolean M3() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return false;
        }
        return pn0.c(activity.getSupportFragmentManager());
    }

    public final void M4() {
        FragmentActivity activity;
        SharedPreferences c0 = Config.c0();
        if (c0.getBoolean("youtube-webview-playlist-guide-shown", false) || (activity = getActivity()) == null || activity.isFinishing() || V0) {
            return;
        }
        V0 = true;
        new c.e(activity).o(LayoutInflater.from(this.g).inflate(R.layout.youtube_playlist_download_guide, (ViewGroup) null)).c(true).k(R.string.lark_player_try_it, new m(c0)).j(R.string.upgrade_ignore, new l(c0)).p();
    }

    public void N3() {
        WebView webView;
        String url;
        String E3;
        sr8 sr8Var = this.E;
        if (sr8Var != null && (webView = sr8Var.d) != null && (url = webView.getUrl()) != null && url.startsWith("https://www.snaptube.in/_sites-page/instagram-guide.html") && (E3 = E3()) != null && !E3.equals(this.n)) {
            this.n = E3;
            j4(E3);
        }
    }

    public final void N4(String str) {
        WebView webView;
        sr8 sr8Var = this.E;
        if (sr8Var != null && (webView = sr8Var.d) != null) {
            if (str == null) {
                str = webView.getUrl();
            }
            if (TextUtils.isEmpty(str) || TextUtils.equals(str, this.x)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("testIfUrlChanged: currentUrl= ");
            String str2 = this.x;
            if (str2 == null) {
                str2 = "null";
            }
            sb.append(str2);
            sb.append(", newUrl= ");
            sb.append(str);
            ProductionEnv.debugLog("VideoWebView", sb.toString());
            A4(str);
        }
    }

    @Override // o.sr8.b
    public boolean O1(ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        this.m = valueCallback;
        if (fileChooserParams != null) {
            B4(fileChooserParams.getAcceptTypes());
            return true;
        }
        B4(null);
        return true;
    }

    public final void O3(Message message) {
        sr8 sr8Var;
        WebView webView;
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        YouTubePlaybackModel youTubePlaybackModel = (YouTubePlaybackModel) message.obj;
        String e2 = youTubePlaybackModel.e();
        String f2 = youTubePlaybackModel.f();
        String c2 = youTubePlaybackModel.c();
        int d2 = youTubePlaybackModel.d();
        long g2 = youTubePlaybackModel.g();
        if (!TextUtils.isEmpty(e2) && !TextUtils.isEmpty(f2)) {
            String k2 = hb9.k(f2);
            if (TextUtils.isEmpty(k2)) {
                return;
            }
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse("https://snaptubeapp.com/watch").buildUpon().appendQueryParameter("url", f2).build());
            intent.setPackage(activity.getPackageName());
            intent.putExtra(IntentUtil.COVER_URL, "https://i.ytimg.com/vi/" + k2 + "/hqdefault.jpg");
            intent.putExtra(IntentUtil.POS, "youtube-webview-intercept-video");
            intent.putExtra(IntentUtil.VIDEO_TITLE, e2);
            intent.putExtra("play_count", g2);
            intent.putExtra(IntentUtil.DURATION, d2);
            intent.putExtra("author", c2);
            intent.putExtra("auto_download", this.p);
            if (getContext() != null && this.E0.g0(getContext(), null, intent) && (sr8Var = this.E) != null && (webView = sr8Var.d) != null) {
                y4(webView, getActivity());
            }
        }
    }

    /* renamed from: O4 */
    public final void g4(String str) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        intent.setFlags(268435456);
        startActivity(intent);
    }

    public final boolean P3(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String g2 = og8.g(str);
        if (TextUtils.isEmpty(g2) || !g2.matches(GlobalConfig.getAdsenseHostRegex())) {
            return false;
        }
        return true;
    }

    public final void P4(String str) {
        if (str.startsWith("https://static.snaptube.in/lottie/index.html")) {
            k3.c("extract_fail_common_login_page");
        }
    }

    public final boolean Q3(String str) {
        if (!str.startsWith(nh7.c.h.c()) && !str.startsWith(nh7.b.h.c())) {
            return false;
        }
        return true;
    }

    public final void Q4(Message message) {
        TrackerModel trackerModel = (TrackerModel) message.obj;
        String f2 = trackerModel.f();
        f2.hashCode();
        if (!f2.equals("YouTubeWebviewPlaylist")) {
            if (!f2.equals("YouTubeWebPlayback")) {
                ProductionEnv.throwExceptForDebugging(new IllegalArgumentException("Unknown event found, event " + trackerModel.f()));
                return;
            }
            String d2 = trackerModel.d();
            String k2 = hb9.k(d2);
            String j2 = hb9.j(d2);
            nf3 property = new ReportPropertyBuilder().setEventName(trackerModel.f()).setAction(trackerModel.c()).setProperty("title", trackerModel.k()).setProperty("content_url", d2).setProperty("yt_video_id", k2).setProperty("video_duration", Integer.valueOf(trackerModel.l())).setProperty("play_position", Integer.valueOf(trackerModel.i())).setProperty("played_time", Integer.valueOf(trackerModel.j()));
            if (j2 != null) {
                property.setProperty(BaseYoutubeDataAdapter.YTB_PLAYLIST_ID, j2);
            }
            bo6.K().g(property);
            return;
        }
        bo6.K().g(new ReportPropertyBuilder().setEventName(trackerModel.f()).setAction(trackerModel.c()).setProperty("list_url", trackerModel.h()).setProperty("list_type", trackerModel.g()).setProperty("error", trackerModel.e()));
    }

    @Override // o.j93
    public void R1(boolean z2) {
    }

    public final void R4(String str) {
        if (this.B == null) {
            return;
        }
        String str2 = this.x;
        if (!TextUtils.isEmpty(str2)) {
            str = str2;
        }
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, this.z)) {
            return;
        }
        this.z = str;
        if (PhoenixApplication.N().e(str) && !T3(str)) {
            z3(DownloadButtonStatus.ENABLE, str);
        }
    }

    public final void S4(String str) {
        if (!TextUtils.isEmpty(this.I0) && X3(str, this.I0) && dd7.b(str)) {
            this.I0 = null;
            WebView webView = this.E.d;
            if (webView == null) {
                return;
            }
            ViewCompat.postOnAnimation(webView, new t(str));
        }
    }

    @Override // o.yv6
    public void T0() {
        com.snaptube.premium.webview.c cVar = this.j;
        if (cVar != null) {
            cVar.q(this.Q);
        }
    }

    @Override // o.sr8.b
    public void T1(WebView webView, Bitmap bitmap) {
        nd0.a.f(webView.getContext(), webView.getUrl(), bitmap);
    }

    public final void T4(String str) {
        if (this.x0 == null || this.w0 == null || str == null || TextUtils.equals(this.y, str)) {
            return;
        }
        SystemClock.elapsedRealtime();
        this.y = str;
        X4();
    }

    @Override // o.sr8.b
    public void U(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        if (this.K != null) {
            customViewCallback.onCustomViewHidden();
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.N = activity.getRequestedOrientation();
            FrameLayout frameLayout = (FrameLayout) activity.getWindow().getDecorView();
            FullscreenHolder fullscreenHolder = new FullscreenHolder(activity);
            this.H = fullscreenHolder;
            fullscreenHolder.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
            this.H.addView(view, new FrameLayout.LayoutParams(-1, -1));
            if (U3()) {
                frameLayout.addView(this.H, new FrameLayout.LayoutParams(-1, -1));
                z5.b(activity, 0);
                y yVar = this.S;
                if (yVar != null) {
                    yVar.a0();
                }
            } else {
                ((FrameLayout) this.G).addView(this.H, new FrameLayout.LayoutParams(-1, -1));
            }
        }
        this.J.setVisibility(8);
        this.K = view;
        this.L = customViewCallback;
    }

    @Override // o.sr8.b
    public void U1() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            z5.b(activity, this.N);
        }
        y yVar = this.S;
        if (yVar != null) {
            yVar.k0();
        }
        View view = this.K;
        if (view != null) {
            view.setVisibility(8);
            this.K = null;
            try {
                this.L.onCustomViewHidden();
            } catch (Throwable unused) {
            }
        }
        ViewGroup viewGroup = this.H;
        if (viewGroup != null) {
            try {
                viewGroup.removeAllViews();
                ViewParent parent = this.H.getParent();
                if (parent != null) {
                    ((ViewGroup) parent).removeView(this.H);
                }
            } catch (Throwable th) {
                SnapTubeLogger.e(th);
            }
        }
        this.J.setVisibility(0);
    }

    public final boolean U3() {
        WebView webView = this.I;
        if (webView != null && !q99.H(T0, webView.getUrl())) {
            return true;
        }
        return false;
    }

    public final void U4(String str) {
        o25 o25Var;
        sr8 sr8Var;
        WebView webView;
        if (str != null && (o25Var = this.F) != null && (sr8Var = this.E) != null && (webView = sr8Var.d) != null) {
            o25Var.b(webView.canGoBack());
            this.F.c(this.E.d.canGoForward());
            this.F.a(str, false);
        }
    }

    @Override // com.snaptube.premium.batch_download.a
    public BatchVideoSelectManager V1() {
        return this.H0;
    }

    public final boolean V3(String str) {
        if (!TextUtils.isEmpty(this.C0) && !TextUtils.isEmpty(str) && this.C0.equals(og8.g(str))) {
            return true;
        }
        return false;
    }

    public final DownloadButtonStatus V4(String str) {
        if (T3(str)) {
            return DownloadButtonStatus.GONE;
        }
        if (K4(str)) {
            return DownloadButtonStatus.DISABLE_WAIT_FOR_VIDEO_TAG;
        }
        return DownloadButtonStatus.GONE;
    }

    public final boolean W3() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return false;
        }
        return arguments.getBoolean("arg_is_restore", false);
    }

    public final void W4(String str) {
        if (this.n != null && str != null && az2.b(this.O) && this.n.contains("www.google.com/sorry/index")) {
            boolean z2 = !str.contains("www.google.com/sorry/index");
            for (Map.Entry entry : az2.a().entrySet()) {
                Pair pair = (Pair) entry.getValue();
                if (z2) {
                    entry.setValue(new Pair(Boolean.TRUE, Boolean.FALSE));
                } else if (m4((String) entry.getKey(), this.O)) {
                    entry.setValue(new Pair(Boolean.FALSE, Boolean.TRUE));
                }
            }
        }
    }

    public final boolean X3(String str, String str2) {
        Uri parse = Uri.parse(str);
        Uri parse2 = Uri.parse(str2);
        if (TextUtils.equals(parse.getHost(), parse2.getHost()) && TextUtils.equals(parse.getPath(), parse2.getPath())) {
            return true;
        }
        return false;
    }

    public final void X4() {
        boolean z2;
        if (this.x0 == null || this.K0) {
            return;
        }
        if (!yc0.a.g()) {
            z2 = !Pattern.compile((String) PhoenixApplication.B().x().d0(AdsPos.NATIVE_BROWSER_BANNER.pos(), "url_exclude_regex", String.class)).matcher(m()).matches();
            if (!z2) {
            }
            if (this.x0.getVisibility() != 0) {
            }
            return;
        }
        z2 = false;
        if (!z2 && this.v0 && this.w0 != null) {
            this.K0 = true;
            this.x0.setVisibility(0);
            this.x0.removeView(this.w0);
            this.x0.addView(this.w0, -1, -2);
            this.w0.o0();
        } else if (this.x0.getVisibility() != 0 && this.I != null) {
            this.x0.setVisibility(8);
            int measuredWidth = this.I.getMeasuredWidth();
            int measuredHeight = this.I.getMeasuredHeight();
            ViewGroup.LayoutParams layoutParams = this.I.getLayoutParams();
            layoutParams.width = measuredWidth;
            layoutParams.height = measuredHeight;
            this.I.setLayoutParams(layoutParams);
            ProductionEnv.d("VideoWebView", "measuredWidth : " + measuredWidth + " measuredHeight:" + measuredHeight);
        }
    }

    public final void Z4() {
    }

    public final /* synthetic */ Boolean a4(String str, String str2) {
        boolean z2 = true;
        if (new pn0.a().e(new j()).c(new pn0.c().m(str).i("jump_from_web")).f(Collections.singletonList(str2), true, getActivity()) == null) {
            z2 = false;
        }
        return Boolean.valueOf(z2);
    }

    public final /* synthetic */ void b4(View view) {
        com.snaptube.premium.webview.a.d(this.x, false, true);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            new c.e(activity).m(R.string.dialog_title_wait_for_video_tag).f(R.string.dialog_message_wait_for_video_tag).c(true).k(R.string.ok, null).p();
        }
    }

    public final /* synthetic */ void c4(View view) {
        com.snaptube.premium.webview.a.d(this.x, false, true);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            new c.e(activity).m(R.string.dialog_title_not_in_detail_page).f(R.string.dialog_message_not_in_detail_page).c(true).k(R.string.ok, null).p();
        }
    }

    @Override // o.sr8.b
    public void d0(ValueCallback valueCallback, String str, String str2) {
        this.l = valueCallback;
        B4(null);
    }

    public final /* synthetic */ void d4(RxBus.d dVar) {
        com.snaptube.premium.webview.c cVar = this.j;
        if (cVar != null) {
            cVar.n(true);
        } else {
            t4(this.x, true, true);
        }
    }

    @Override // o.sr8.b
    public void e(WebView webView, final String str) {
        WebView webView2;
        ProductionEnv.debugLog("VideoWebView", "onPageFinished: " + str);
        List<com.snaptube.premium.webview.f> list = this.h;
        if (list != null) {
            for (com.snaptube.premium.webview.f fVar : list) {
                fVar.e(webView, str);
            }
        }
        if (hb9.B(str) && hb9.p(PhoenixApplication.y()) && Config.K4()) {
            M4();
        }
        qf5 qf5Var = this.T;
        if (qf5Var != null) {
            qf5Var.f1(webView.getTitle(), 100);
        }
        if (!this.y0 && (webView2 = this.I) != null) {
            webView2.setVisibility(0);
            S4(str);
        }
        if (W3()) {
            return;
        }
        en0.a.c(str, getArguments(), webView, new Runnable() { // from class: o.hr8
            @Override // java.lang.Runnable
            public final void run() {
                VideoWebViewFragment.this.i4(str);
            }
        });
    }

    @Override // o.sr8.b
    public boolean e2(WebView webView, boolean z2, boolean z3, Message message) {
        if (z3 && this.G != null && getActivity() != null) {
            long currentTimeMillis = System.currentTimeMillis();
            VideoEnabledWebView C3 = C3(getActivity(), this.G);
            new sr8(this, C3, currentTimeMillis).l(C3, currentTimeMillis);
            ((WebView.WebViewTransport) message.obj).setWebView(C3);
            CookieManager.getInstance().setAcceptThirdPartyCookies(C3, !this.t);
            message.sendToTarget();
            return true;
        }
        return false;
    }

    @Override // o.sr8.b
    public void f2(WebView webView, String str, boolean z2) {
        List<com.snaptube.premium.webview.f> list = this.h;
        if (list != null) {
            for (com.snaptube.premium.webview.f fVar : list) {
                fVar.A(webView, str, z2);
            }
        }
    }

    public final /* synthetic */ void f4() {
        WebView webView = this.I;
        if (webView != null) {
            webView.setOnFocusChangeListener(null);
        }
        sr8 sr8Var = this.E;
        if (sr8Var != null) {
            sr8Var.g();
            this.I = null;
        }
        List<com.snaptube.premium.webview.f> list = this.h;
        if (list != null) {
            for (com.snaptube.premium.webview.f fVar : list) {
                fVar.onDestroy();
            }
            this.h.clear();
        }
        AdView adView = this.w0;
        if (adView != null) {
            adView.T();
            this.w0 = null;
        }
    }

    @Override // o.f25
    public void h0() {
    }

    public final /* synthetic */ void h4(String str) {
        FragmentActivity activity = getActivity();
        if (activity != null && !pn0.d(activity.getSupportFragmentManager())) {
            t4(str, true, true);
        }
    }

    @Override // o.sr8.b
    public void i(WebView webView, String str) {
        List<com.snaptube.premium.webview.f> list = this.h;
        if (list != null) {
            for (com.snaptube.premium.webview.f fVar : list) {
                fVar.i(webView, str);
            }
        }
        if (!TextUtils.isEmpty(webView.getUrl()) && !this.t) {
            this.G0.a(webView.getUrl(), str).g(new g(), new h());
        }
    }

    public final /* synthetic */ void i4(final String str) {
        com.snaptube.premium.webview.c cVar = this.j;
        if (cVar != null) {
            cVar.n(true);
        }
        if (dy4.f(str) && !Q3(str)) {
            this.A.postDelayed(new Runnable() { // from class: o.pr8
                @Override // java.lang.Runnable
                public final void run() {
                    VideoWebViewFragment.this.h4(str);
                }
            }, 2500L);
        }
    }

    @Override // o.sr8.b
    public void j(WebView webView, String str) {
        this.y0 = false;
        if (!this.W) {
            this.W = true;
        }
        this.Z = str;
        List<com.snaptube.premium.webview.f> list = this.h;
        if (list != null) {
            for (com.snaptube.premium.webview.f fVar : list) {
                fVar.j(webView, str);
            }
        }
        ProductionEnv.debugLog("VideoWebView", "onPageStarted: " + str);
        this.f.b(str);
        N4(str);
        T4(str);
        P4(str);
    }

    public void j4(String str) {
        k4(str, false);
    }

    public void k4(String str, boolean z2) {
        sr8 sr8Var;
        if (getActivity() != null && !TextUtils.isEmpty(str) && (sr8Var = this.E) != null && sr8Var.d != null && !"speeddial://tabs".equals(str) && !"speeddial://tabs/incognito".equals(str)) {
            Y4(str);
            if (isAdded()) {
                this.E.d.requestFocus();
            }
            if (str.equals(this.E.d.getUrl()) && !z2) {
                return;
            }
            ProgressBar progressBar = this.D;
            if (progressBar != null) {
                progressBar.setProgress(0);
            }
            if (!n(this.E.d, str)) {
                this.E.f(str);
            }
        }
    }

    public final void l4(String str) {
        bo6.K().g(new ReportPropertyBuilder().setEventName("Click").setProperty("action", "multi_select").setProperty("position_source", this.O).setProperty("content_url", str));
    }

    public String m() {
        WebView webView;
        sr8 sr8Var = this.E;
        if (sr8Var != null && (webView = sr8Var.d) != null) {
            return webView.getUrl();
        }
        return null;
    }

    public final boolean m4(String str, String str2) {
        if (str != null && str2 != null) {
            return str2.endsWith(str);
        }
        return false;
    }

    @Override // o.sr8.b
    public boolean n(WebView webView, String str) {
        ProductionEnv.debugLog("VideoWebView", "shouldOverrideUrlLoading: " + str);
        this.A0 = str;
        W4(str);
        List<com.snaptube.premium.webview.f> list = this.h;
        if (list != null) {
            for (com.snaptube.premium.webview.f fVar : list) {
                String y2 = fVar.y(webView, str);
                if (y2 != null) {
                    this.A.post(new f(y2));
                    return true;
                }
            }
        }
        if (l7.d(str)) {
            return true;
        }
        return lz8.f().m(webView, str);
    }

    @Override // o.j93
    public void n1() {
    }

    public final WebResourceResponse n4(String str, Map map) {
        map.put("x-requested-with", GlobalConfig.getXRequestedWithValue());
        return lz8.f().a(str, map);
    }

    @Override // o.sr8.b
    public boolean o(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        List<com.snaptube.premium.webview.f> list = this.h;
        if (list != null) {
            for (com.snaptube.premium.webview.f fVar : list) {
                if (fVar.o(webView, str, str2, str3, jsPromptResult)) {
                    return true;
                }
            }
        }
        if (!this.k) {
            jsPromptResult.cancel();
            return true;
        }
        return false;
    }

    public final void o4(final String str, final String str2) {
        if (cb2.a.c()) {
            RxBus.d().g(1221, str);
            return;
        }
        new xp1().n(this.g, str, new q45() { // from class: o.ir8
            @Override // o.q45
            public final Object run() {
                Boolean a4;
                a4 = VideoWebViewFragment.this.a4(str2, str);
                return a4;
            }
        });
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        sr8 sr8Var = this.E;
        if (sr8Var != null && sr8Var.d != null) {
            CopyOnWriteArrayList<com.snaptube.premium.webview.f> copyOnWriteArrayList = new CopyOnWriteArrayList(v4());
            this.h = copyOnWriteArrayList;
            for (com.snaptube.premium.webview.f fVar : copyOnWriteArrayList) {
                fVar.z(getActivity(), this.E.d);
            }
            FragmentActivity activity = getActivity();
            if (activity instanceof z) {
                this.R = (z) activity;
            }
            if (activity instanceof y) {
                this.S = (y) activity;
            }
            ViewCompat.postOnAnimation(this.E.d, new q());
            this.X = new w67(this.j);
            RxBus.d().c(1271).g(RxBus.f).g(A2()).s0(new w3() { // from class: o.kr8
                @Override // o.w3
                public final void call(Object obj) {
                    VideoWebViewFragment.this.d4((RxBus.d) obj);
                }
            }, new w3() { // from class: o.lr8
                @Override // o.w3
                public final void call(Object obj) {
                    ProductionEnv.logException("RxjavaExecuteException", (Throwable) obj);
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i2, int i3, Intent intent) {
        Uri uri;
        super.onActivityResult(i2, i3, intent);
        if (i2 == 10000) {
            if (this.l == null && this.m == null) {
                return;
            }
            if (intent != null && i3 == -1) {
                uri = intent.getData();
            } else {
                uri = null;
            }
            if (this.m != null) {
                q4(i2, i3, intent);
                return;
            }
            ValueCallback valueCallback = this.l;
            if (valueCallback != null) {
                valueCallback.onReceiveValue(uri);
                this.l = null;
            }
        }
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.g = context.getApplicationContext();
    }

    @Override // o.ef5
    public boolean onBackPressed() {
        return K3();
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((d.b) getContext().getApplicationContext()).b().e0(this);
        this.G0 = com.snaptube.premium.web.history.a.g0(PhoenixApplication.B());
        Bundle arguments = getArguments();
        if (arguments != null) {
            String D3 = D3(arguments);
            this.n = D3;
            this.Q = D3;
            boolean z2 = arguments.getBoolean("auto_download", false);
            this.f438o = z2;
            this.p = z2;
            this.q = arguments.getBoolean("show_address_bar", false);
            this.r = arguments.getBoolean("show_toolbar", false);
            this.s = arguments.getBoolean("show_status_bar", true);
            this.t = arguments.getBoolean("incognito_mode");
            this.f0 = arguments.getString("title");
            this.u = arguments.getBoolean("ad_block", true);
            this.u = arguments.getBoolean("ad_block", true);
            this.v = arguments.getInt("background_color", 0);
            this.w = arguments.getLong("click_time", 0L);
            this.O = arguments.getString(IntentUtil.POS);
            this.z0 = arguments.getBoolean("is_show_browser_ad", true);
            if (arguments.getBoolean("adsense_supported", false)) {
                this.C0 = og8.g(this.n);
            }
            if (this.O == null) {
                this.O = "webview";
            }
            this.P = arguments.getString("log_download_url");
        }
        this.f.c(this.u);
        w3(this);
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        boolean z2;
        View F3 = F3(layoutInflater, viewGroup);
        this.G = F3;
        if (F3 == null) {
            return null;
        }
        FrameLayout frameLayout = (FrameLayout) F3.findViewById(R.id.banner_container);
        new BannerDLGuide().l(getActivity(), frameLayout);
        if (this.z0) {
            if (frameLayout != null && frameLayout.getVisibility() == 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            J4(F3, z2);
        }
        this.W = false;
        ProgressBar progressBar = (ProgressBar) F3.findViewById(R.id.progress);
        this.D = progressBar;
        if (progressBar != null) {
            progressBar.setMax(100);
        }
        this.B = (FABBatchDownload) F3.findViewById(R.id.download);
        this.C = (FabLoadingView) F3.findViewById(R.id.fab_loading_view);
        this.J = G3(F3);
        FABBatchDownload fABBatchDownload = this.B;
        if (fABBatchDownload != null) {
            fABBatchDownload.h(fABBatchDownload.getContext().getString(R.string.download));
            this.B.setCloseButtonVisibility(8);
            this.H0.z0(this.B);
        }
        u3(F3);
        x3();
        long currentTimeMillis = System.currentTimeMillis();
        VideoEnabledWebView C3 = C3(getActivity(), F3);
        if (C3 == null) {
            return F3;
        }
        CookieManager.getInstance().setAcceptThirdPartyCookies(C3, !this.t);
        this.E = new sr8(this, C3, currentTimeMillis);
        c09.a(this.g, C3);
        C3.setOnFocusChangeListener(new k());
        this.I = C3;
        this.k = true;
        v3(F3);
        return F3;
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.k = false;
        en0.a.b();
        this.X = null;
        this.j = null;
        this.A.removeCallbacksAndMessages(null);
        this.T = null;
        if (this.J0 != null) {
            this.J0 = null;
        }
        PhoenixApplication.L().post(new Runnable() { // from class: o.jr8
            @Override // java.lang.Runnable
            public final void run() {
                VideoWebViewFragment.this.f4();
            }
        });
        super.onDestroyView();
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.g = null;
    }

    @Override // o.sr8.b
    public void onDownloadStart(final String str, String str2, String str3, String str4, long j2) {
        WebView webView;
        try {
            if (L3(str, str2, str4)) {
                return;
            }
        } catch (Exception unused) {
        }
        MediaUtil.MediaType s2 = MediaUtil.s(str4);
        if (s2 != MediaUtil.MediaType.VIDEO && s2 != MediaUtil.MediaType.AUDIO && s2 != MediaUtil.MediaType.IMAGE) {
            this.A.post(new Runnable() { // from class: o.mr8
                @Override // java.lang.Runnable
                public final void run() {
                    VideoWebViewFragment.this.g4(str);
                }
            });
            return;
        }
        sr8 sr8Var = this.E;
        if (sr8Var != null && (webView = sr8Var.d) != null && webView.getUrl() != null) {
            VideoInfo g2 = q99.g(this.E.d.getUrl(), str, str4, null, null);
            ExtractResult extractResult = new ExtractResult();
            extractResult.u(g2);
            Handler handler = this.A;
            handler.sendMessage(handler.obtainMessage(5, extractResult));
        }
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        ProductionEnv.debugLog("VideoWebView", "Fragment onPause process: " + this.U);
        List<com.snaptube.premium.webview.f> list = this.h;
        if (list != null) {
            for (com.snaptube.premium.webview.f fVar : list) {
                fVar.onPause();
            }
        }
        n1();
    }

    @Override // o.sr8.b
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        List<com.snaptube.premium.webview.f> list = this.h;
        if (list != null) {
            for (com.snaptube.premium.webview.f fVar : list) {
                fVar.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            }
        }
        py8.a(webView, webResourceRequest, webResourceResponse);
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        s0();
        super.onResume();
        if (this.E != null) {
            ProductionEnv.debugLog("VideoWebView", "WebView onResume");
            this.E.i();
            N3();
        }
        List<com.snaptube.premium.webview.f> list = this.h;
        if (list != null) {
            for (com.snaptube.premium.webview.f fVar : list) {
                fVar.onResume();
            }
        }
        if (hb9.B(this.n)) {
            com.snaptube.premium.minibar.c.a.c(getActivity(), qt4.d(getActivity()));
        } else {
            com.snaptube.premium.minibar.c.a.i(getActivity());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        WebView webView;
        super.onSaveInstanceState(bundle);
        sr8 sr8Var = this.E;
        if (sr8Var != null && (webView = sr8Var.d) != null) {
            bundle.putString("url", webView.getUrl());
        }
        bundle.putString(IntentUtil.POS, this.O);
        bundle.putString("title", this.f0);
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (dy4.f(this.n)) {
            en0.a.b();
        }
        if (this.f438o) {
            this.f438o = false;
            sr8 sr8Var = this.E;
            if (sr8Var != null && sr8Var.d != null && hb9.t(this.n)) {
                ViewCompat.postOnAnimation(this.E.d, new r());
            } else {
                hb9.q(this.n);
            }
        }
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        u56.b();
        sr8 sr8Var = this.E;
        if (sr8Var != null) {
            sr8Var.j();
        }
    }

    public void p4() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    public final void q4(int i2, int i3, Intent intent) {
        if (i2 == 10000 && this.m != null) {
            Uri[] uriArr = null;
            if (i3 == -1 && intent != null) {
                String dataString = intent.getDataString();
                ClipData clipData = intent.getClipData();
                if (dataString != null) {
                    uriArr = new Uri[]{Uri.parse(dataString)};
                } else if (clipData != null) {
                    uriArr = new Uri[clipData.getItemCount()];
                    for (int i4 = 0; i4 < clipData.getItemCount(); i4++) {
                        uriArr[i4] = clipData.getItemAt(i4).getUri();
                    }
                }
                z4(uriArr);
                return;
            }
            z4(null);
        }
    }

    public final void r4(ExtractResult extractResult, boolean z2) {
        FragmentActivity activity;
        VideoInfo j2 = extractResult.j();
        if (j2 != null && (activity = getActivity()) != null && !activity.isFinishing()) {
            if (j2.isValid()) {
                ExtractResult extractResult2 = new ExtractResult();
                extractResult2.u(j2);
                ib2.b.d(j2.getSource(), extractResult2);
            }
            String d2 = extractResult.d();
            cb2 cb2Var = cb2.a;
            if (cb2Var.d(d2)) {
                if (dy4.j(j2)) {
                    o4(j2.getSource(), this.O);
                    return;
                }
                C4(j2, z2);
            }
            cb2Var.a();
        }
    }

    @Override // o.sr8.b
    public void s(WebView webView, int i2, String str, String str2) {
        if (!isAdded()) {
            return;
        }
        if (i2 == -9 && dy4.c(str2)) {
            j4("https://m.facebook.com/login");
            return;
        }
        WebView webView2 = this.I;
        if (webView2 != null) {
            webView2.setVisibility(8);
        }
        I4(true);
        this.y0 = true;
    }

    @Override // o.j93
    public void s0() {
    }

    @Override // o.sr8.b
    public boolean s2(WebView webView, String str) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return true;
        }
        new c.e(activity).m(R.string.title_confirm_download).f(R.string.msg_confirm_download).c(true).k(R.string.ok, new e(str)).h(R.string.cancel, null).p();
        return false;
    }

    public final void s4(YouTubePlaylist youTubePlaylist) {
        String str;
        if (youTubePlaylist == null || youTubePlaylist.c() == null || youTubePlaylist.c().isEmpty() || !vv7.U(getActivity())) {
            return;
        }
        if (!TextUtils.isEmpty(youTubePlaylist.d())) {
            str = youTubePlaylist.d();
        } else {
            str = "youtube-webview-batch-download";
        }
        BatchDownloadFormatFragment.j3(getActivity().getSupportFragmentManager(), youTubePlaylist, str);
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z2) {
        com.snaptube.premium.batch_download.a aVar;
        super.setUserVisibleHint(z2);
        if (z2) {
            aVar = this;
        } else {
            aVar = null;
        }
        w3(aVar);
    }

    @Override // o.f25
    public void t() {
        sr8 sr8Var = this.E;
        if (sr8Var != null) {
            sr8Var.k();
        }
    }

    public final void t4(String str, boolean z2, boolean z3) {
        com.snaptube.premium.webview.a.d(str, true, !D4(str, z2, z3));
    }

    @Override // o.sr8.b
    public void u(WebView webView, int i2) {
        if (i2 == 100) {
            this.K0 = false;
        }
        String url = webView.getUrl();
        if (!TextUtils.isEmpty(url)) {
            N4(url);
        }
        ProgressBar progressBar = this.D;
        if (progressBar != null) {
            progressBar.setVisibility(0);
            this.D.bringToFront();
            this.D.setProgress(i2);
            if (i2 >= 100) {
                this.D.setVisibility(4);
            }
        }
        qf5 qf5Var = this.T;
        if (qf5Var != null) {
            qf5Var.f1(webView.getTitle(), i2);
        }
        this.U = i2;
    }

    public final void u3(View view) {
        int i2;
        this.M = (EditText) view.findViewById(R.id.address);
        View findViewById = view.findViewById(R.id.address_bar_container);
        if (findViewById != null) {
            if (this.q) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            findViewById.setVisibility(i2);
        }
        InputMethodHelper.h(this, new s());
    }

    public final void u4(String str) {
        com.snaptube.premium.webview.c cVar = this.j;
        if (cVar != null) {
            cVar.p();
        }
        l4(str);
    }

    @Override // o.sr8.b
    public void v(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        List<com.snaptube.premium.webview.f> list = this.h;
        if (list != null) {
            for (com.snaptube.premium.webview.f fVar : list) {
                fVar.v(webView, webResourceRequest, webResourceError);
            }
        }
    }

    @Override // o.sr8.b
    public void v2(WebView webView, String str, Intent intent) {
        if (getActivity() == null) {
            return;
        }
        ResolveInfo resolveActivity = getActivity().getPackageManager().resolveActivity(intent, 0);
        String stringExtra = intent.getStringExtra("browser_fallback_url");
        String str2 = intent.getPackage();
        if (!TextUtils.isEmpty(stringExtra) && (resolveActivity == null || Arrays.asList(U0).contains(str2))) {
            j4(stringExtra);
        } else {
            NavigationManager.q1(getActivity(), intent);
        }
        F4(str, intent);
    }

    public final void v3(View view) {
        if (this.v != 0 && this.I != null) {
            G3(view).setBackgroundColor(this.v);
            this.I.setBackgroundColor(this.v);
        }
    }

    public List v4() {
        ArrayList arrayList = new ArrayList();
        if (GlobalConfig.enableTrackYoutubePlayWebview()) {
            arrayList.add(new mb9(this.O));
        }
        arrayList.add(new PluginForIndividualVideoSites(this.A));
        if (this.i) {
            arrayList.add(new com.snaptube.premium.webview.d(this.A));
        }
        arrayList.add(new com.snaptube.premium.webview.b());
        if (com.snaptube.premium.webview.c.k()) {
            com.snaptube.premium.webview.c cVar = new com.snaptube.premium.webview.c(this.A, this.F0);
            this.j = cVar;
            cVar.s(this.f438o);
            this.j.t(this.H0);
            arrayList.add(this.j);
        }
        if (Config.L3()) {
            arrayList.add(new py5(getActivity()));
        } else {
            arrayList.add(new com.snaptube.premium.webview.e());
        }
        if (Config.K3()) {
            arrayList.add(new qy5(getActivity()));
        }
        if (Config.M3()) {
            arrayList.add(new ry5(getActivity(), this.O));
        }
        arrayList.add(new com.snaptube.premium.webview.a(this.O));
        return arrayList;
    }

    @Override // o.sr8.b
    public WebResourceResponse w(WebView webView, WebResourceRequest webResourceRequest) {
        List<com.snaptube.premium.webview.f> list = this.h;
        if (list != null) {
            for (com.snaptube.premium.webview.f fVar : list) {
                WebResourceResponse w2 = fVar.w(webView, webResourceRequest);
                if (w2 != null) {
                    return w2;
                }
            }
        }
        if (webResourceRequest != null && webResourceRequest.getUrl() != null) {
            String uri = webResourceRequest.getUrl().toString();
            if (webResourceRequest.getRequestHeaders() == null) {
                return lz8.f().l(webView, uri);
            }
            if (P3(uri)) {
                if (this.B0) {
                    return n4(uri, webResourceRequest.getRequestHeaders());
                }
                if (V3(this.A0) || V3(webResourceRequest.getRequestHeaders().get(HttpHeader.KEY_REFERER))) {
                    this.B0 = true;
                    return n4(uri, webResourceRequest.getRequestHeaders());
                }
            }
            return lz8.f().l(webView, uri);
        }
        return null;
    }

    public void w3(com.snaptube.premium.batch_download.a aVar) {
        this.H0.y(getActivity(), aVar);
    }

    public final void w4() {
        FABBatchDownload fABBatchDownload = this.B;
        if (fABBatchDownload != null && fABBatchDownload.getVisibility() == 0) {
            this.B.setProgressVisibility(8);
        }
    }

    @Override // o.sr8.b
    public WebResourceResponse x(WebView webView, String str) {
        WebResourceResponse d2 = this.f.d(webView, str);
        if (d2 != null) {
            return d2;
        }
        List<com.snaptube.premium.webview.f> list = this.h;
        if (list != null) {
            for (com.snaptube.premium.webview.f fVar : list) {
                WebResourceResponse x2 = fVar.x(webView, str);
                if (x2 != null) {
                    return x2;
                }
            }
        }
        return lz8.f().l(webView, str);
    }

    public final void x3() {
        Window window;
        FragmentActivity activity = getActivity();
        if (activity == null || (window = activity.getWindow()) == null) {
            return;
        }
        if (this.s) {
            window.clearFlags(1024);
        } else {
            window.addFlags(1024);
        }
    }

    public final void x4(Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        String optString = jSONObject.optString("url");
        String optString2 = jSONObject.optString("id");
        cb2 cb2Var = cb2.a;
        cb2Var.b(optString2);
        if (cb2Var.c()) {
            return;
        }
        new pn0.a().c(new pn0.c().e(optString).m(this.O)).e(new c()).f(Collections.singletonList(optString), !T3(optString), getActivity());
    }

    @Override // o.f25
    public void y() {
    }

    @Override // o.f25
    public void y1() {
        if (getActivity() != null) {
            SharePopupFragment.t3(getActivity(), I3(), J3(), H3());
        }
    }

    public void y3(o25 o25Var) {
        this.F = o25Var;
    }

    public final void y4(WebView webView, Activity activity) {
        if (!hb9.t(webView.getUrl())) {
            return;
        }
        webView.stopLoading();
        if (!webView.canGoBack()) {
            activity.finish();
        } else {
            webView.goBack();
        }
    }

    @Override // o.f25
    public void z0() {
    }

    public final void z3(DownloadButtonStatus downloadButtonStatus, String str) {
        DownloadButtonStatus V4;
        if (this.B == null) {
            return;
        }
        if (!TextUtils.isEmpty(str) && (V4 = V4(str)) == DownloadButtonStatus.GONE) {
            downloadButtonStatus = V4;
        }
        if (hb9.t(str) && !hb9.p(this.g)) {
            downloadButtonStatus = DownloadButtonStatus.GONE;
        }
        int[] iArr = n.a;
        switch (iArr[downloadButtonStatus.ordinal()]) {
            case 1:
                if (this.B.getVisibility() != 8) {
                    this.B.setDownloadButtonClickListener(this.N0);
                    this.B.setDownloadBackground(R.drawable.bg_batch_download_disable);
                    this.B.setVisibility(0);
                    this.C.setVisibility(8);
                    break;
                }
                break;
            case 2:
                if (this.B.getVisibility() != 8) {
                    if (this.i) {
                        this.B.setDownloadButtonClickListener(this.O0);
                        this.B.setDownloadBackground(R.drawable.bg_batch_download_disable);
                        this.B.setVisibility(0);
                        this.C.setVisibility(8);
                        break;
                    } else {
                        z3(DownloadButtonStatus.GONE, null);
                        break;
                    }
                }
                break;
            case 3:
                this.B.setDownloadButtonClickListener(new u(str));
                this.B.setDownloadBackground(R.drawable.bg_batch_download);
                this.B.setVisibility(0);
                this.C.setVisibility(8);
                break;
            case 4:
                this.B.setDownloadButtonClickListener(new v(str));
                this.B.setDownloadBackground(R.drawable.bg_batch_download);
                this.B.setVisibility(0);
                this.C.setVisibility(8);
                break;
            case 5:
                this.B.setDownloadButtonClickListener(new a());
                this.B.setDownloadBackground(R.drawable.bg_batch_download);
                this.B.setVisibility(0);
                this.C.setVisibility(8);
                break;
            case 6:
                this.B.setDownloadBackground(R.drawable.bg_batch_download);
                this.B.setVisibility(0);
                this.C.setVisibility(8);
                this.B.setDownloadButtonClickListener(new b());
                break;
            case 7:
                this.B.setVisibility(8);
                this.C.setVisibility(0);
                break;
            default:
                this.B.setVisibility(8);
                this.C.setVisibility(8);
                break;
        }
        this.A.removeMessages(2);
        int i2 = iArr[downloadButtonStatus.ordinal()];
        if (i2 == 3 || i2 == 4 || i2 == 5 || i2 == 6) {
            kj.c(Animations.SHAKE).g(1300L).h(new DecelerateInterpolator()).i(this.B);
        }
    }

    public final void z4(Uri[] uriArr) {
        this.m.onReceiveValue(uriArr);
        this.m = null;
    }
}
