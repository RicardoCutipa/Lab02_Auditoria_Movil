package com.google.android.exoplayer2.ext.ima;

import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import com.google.ads.interactivemedia.v3.api.Ad;
import com.google.ads.interactivemedia.v3.api.AdDisplayContainer;
import com.google.ads.interactivemedia.v3.api.AdError;
import com.google.ads.interactivemedia.v3.api.AdErrorEvent;
import com.google.ads.interactivemedia.v3.api.AdEvent;
import com.google.ads.interactivemedia.v3.api.AdPodInfo;
import com.google.ads.interactivemedia.v3.api.AdsLoader;
import com.google.ads.interactivemedia.v3.api.AdsManager;
import com.google.ads.interactivemedia.v3.api.AdsManagerLoadedEvent;
import com.google.ads.interactivemedia.v3.api.AdsRenderingSettings;
import com.google.ads.interactivemedia.v3.api.AdsRequest;
import com.google.ads.interactivemedia.v3.api.ImaSdkFactory;
import com.google.ads.interactivemedia.v3.api.ImaSdkSettings;
import com.google.ads.interactivemedia.v3.api.UiElement;
import com.google.ads.interactivemedia.v3.api.player.ContentProgressProvider;
import com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer;
import com.google.ads.interactivemedia.v3.api.player.VideoProgressUpdate;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.k;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.ads.AdPlaybackState;
import com.google.android.exoplayer2.source.ads.AdsMediaSource;
import com.google.android.exoplayer2.source.ads.a;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import o.a78;
import o.c82;
import o.ga4;
import o.it5;
import o.ju;
import o.ni8;
import o.tt5;
/* loaded from: classes2.dex */
public final class ImaAdsLoader implements Player.c, com.google.android.exoplayer2.source.ads.a, VideoAdPlayer, ContentProgressProvider, AdErrorEvent.AdErrorListener, AdsLoader.AdsLoadedListener, AdEvent.AdEventListener {
    public AdPlaybackState A;
    public int B;
    public int C;
    public boolean D;
    public int E;
    public boolean F;
    public boolean G;
    public int H;
    public boolean I;
    public long J;
    public long K;
    public long L;
    public boolean M;
    public final Uri a;
    public final String b;
    public final int c;
    public final int d;
    public final boolean e;
    public final int f;
    public final Set g;
    public final AdEvent.AdEventListener h;
    public final d i;
    public final k.b j;
    public final List k;
    public final AdDisplayContainer l;
    public final AdsLoader m;
    public Player n;

    /* renamed from: o  reason: collision with root package name */
    public Object f185o;
    public List p;
    public a.b q;
    public Player r;
    public VideoProgressUpdate s;
    public VideoProgressUpdate t;
    public int u;
    public AdsManager v;
    public AdsMediaSource.AdLoadException w;
    public k x;
    public long y;
    public int z;

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface ImaAdState {
    }

    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[AdEvent.AdEventType.values().length];
            a = iArr;
            try {
                iArr[AdEvent.AdEventType.LOADED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[AdEvent.AdEventType.CONTENT_PAUSE_REQUESTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[AdEvent.AdEventType.TAPPED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[AdEvent.AdEventType.CLICKED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[AdEvent.AdEventType.CONTENT_RESUME_REQUESTED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[AdEvent.AdEventType.LOG.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[AdEvent.AdEventType.STARTED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[AdEvent.AdEventType.ALL_ADS_COMPLETED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* loaded from: classes2.dex */
    public static final class b {
        public final Context a;
        public ImaSdkSettings b;
        public AdEvent.AdEventListener c;
        public Set d;
        public int e = -1;
        public int f = -1;
        public int g = -1;
        public boolean h = true;
        public d i = new c(null);

        public b(Context context) {
            this.a = (Context) ju.e(context);
        }

        public ImaAdsLoader a(Uri uri) {
            return new ImaAdsLoader(this.a, uri, this.b, null, this.e, this.f, this.g, this.h, this.d, this.c, this.i, null);
        }

        public b b(AdEvent.AdEventListener adEventListener) {
            this.c = (AdEvent.AdEventListener) ju.e(adEventListener);
            return this;
        }
    }

    /* loaded from: classes2.dex */
    public static final class c implements d {
        public c() {
        }

        @Override // com.google.android.exoplayer2.ext.ima.ImaAdsLoader.d
        public AdsLoader a(Context context, ImaSdkSettings imaSdkSettings, AdDisplayContainer adDisplayContainer) {
            return ImaSdkFactory.getInstance().createAdsLoader(context, imaSdkSettings, adDisplayContainer);
        }

        @Override // com.google.android.exoplayer2.ext.ima.ImaAdsLoader.d
        public AdDisplayContainer b() {
            return ImaSdkFactory.getInstance().createAdDisplayContainer();
        }

        @Override // com.google.android.exoplayer2.ext.ima.ImaAdsLoader.d
        public ImaSdkSettings c() {
            return ImaSdkFactory.getInstance().createImaSdkSettings();
        }

        @Override // com.google.android.exoplayer2.ext.ima.ImaAdsLoader.d
        public AdsRenderingSettings d() {
            return ImaSdkFactory.getInstance().createAdsRenderingSettings();
        }

        @Override // com.google.android.exoplayer2.ext.ima.ImaAdsLoader.d
        public AdsRequest e() {
            return ImaSdkFactory.getInstance().createAdsRequest();
        }

        public /* synthetic */ c(a aVar) {
            this();
        }
    }

    /* loaded from: classes2.dex */
    public interface d {
        AdsLoader a(Context context, ImaSdkSettings imaSdkSettings, AdDisplayContainer adDisplayContainer);

        AdDisplayContainer b();

        ImaSdkSettings c();

        AdsRenderingSettings d();

        AdsRequest e();
    }

    static {
        c82.a("goog.exo.ima");
    }

    public /* synthetic */ ImaAdsLoader(Context context, Uri uri, ImaSdkSettings imaSdkSettings, String str, int i, int i2, int i3, boolean z, Set set, AdEvent.AdEventListener adEventListener, d dVar, a aVar) {
        this(context, uri, imaSdkSettings, str, i, i2, i3, z, set, adEventListener, dVar);
    }

    public static long[] h(List list) {
        if (list.isEmpty()) {
            return new long[]{0};
        }
        int size = list.size();
        long[] jArr = new long[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            double floatValue = ((Float) list.get(i2)).floatValue();
            if (floatValue == -1.0d) {
                jArr[size - 1] = Long.MIN_VALUE;
            } else {
                jArr[i] = (long) (floatValue * 1000000.0d);
                i++;
            }
        }
        Arrays.sort(jArr, 0, i);
        return jArr;
    }

    public static boolean m(long[] jArr) {
        int length = jArr.length;
        if (length == 1) {
            long j = jArr[0];
            if (j == 0 || j == Long.MIN_VALUE) {
                return false;
            }
            return true;
        } else if (length == 2 && jArr[0] == 0 && jArr[1] == Long.MIN_VALUE) {
            return false;
        } else {
            return true;
        }
    }

    public static boolean n(AdError adError) {
        if (adError.getErrorCode() != AdError.AdErrorCode.VAST_LINEAR_ASSET_MISMATCH && adError.getErrorCode() != AdError.AdErrorCode.UNKNOWN_ERROR) {
            return false;
        }
        return true;
    }

    public final void A() {
        a.b bVar = this.q;
        if (bVar != null) {
            bVar.a(this.A);
        }
    }

    public final void B() {
        int i;
        boolean z = this.G;
        int i2 = this.H;
        boolean isPlayingAd = this.r.isPlayingAd();
        this.G = isPlayingAd;
        if (isPlayingAd) {
            i = this.r.getCurrentAdIndexInAdGroup();
        } else {
            i = -1;
        }
        this.H = i;
        if (z && i != i2) {
            for (int i3 = 0; i3 < this.k.size(); i3++) {
                ((VideoAdPlayer.VideoAdPlayerCallback) this.k.get(i3)).onEnded();
            }
        }
        if (!this.F && !z && this.G && this.E == 0) {
            int currentAdGroupIndex = this.r.getCurrentAdGroupIndex();
            this.J = SystemClock.elapsedRealtime();
            long b2 = C.b(this.A.b[currentAdGroupIndex]);
            this.K = b2;
            if (b2 == Long.MIN_VALUE) {
                this.K = this.y;
            }
        }
    }

    @Override // com.google.android.exoplayer2.Player.c
    public /* synthetic */ void a(it5 it5Var) {
        tt5.c(this, it5Var);
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
    public void addCallback(VideoAdPlayer.VideoAdPlayerCallback videoAdPlayerCallback) {
        this.k.add(videoAdPlayerCallback);
    }

    @Override // com.google.android.exoplayer2.source.ads.a
    public void b(a.b bVar, a.InterfaceC0215a interfaceC0215a) {
        Player player = this.n;
        if (player == null) {
            return;
        }
        this.r = player;
        this.n = null;
        this.q = bVar;
        this.u = 0;
        this.t = null;
        this.s = null;
        ViewGroup adViewGroup = interfaceC0215a.getAdViewGroup();
        this.l.setAdContainer(adViewGroup);
        for (View view : interfaceC0215a.getAdOverlayViews()) {
            this.l.registerVideoControlsOverlay(view);
        }
        this.r.J(this);
        p();
        AdPlaybackState adPlaybackState = this.A;
        if (adPlaybackState != null) {
            bVar.a(adPlaybackState);
            if (this.D && this.r.getPlayWhenReady()) {
                this.v.resume();
            }
        } else if (this.v != null) {
            x();
        } else {
            t(adViewGroup);
        }
    }

    public final void d() {
        if (this.y != com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET && this.L == com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET && this.r.getContentPosition() + DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS >= this.y && !this.F) {
            this.m.contentComplete();
            this.F = true;
            this.B = this.A.b(C.a(this.y), com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET);
        }
    }

    @Override // com.google.android.exoplayer2.Player.c
    public void e(ExoPlaybackException exoPlaybackException) {
        if (this.E != 0) {
            for (int i = 0; i < this.k.size(); i++) {
                ((VideoAdPlayer.VideoAdPlayerCallback) this.k.get(i)).onError();
            }
        }
    }

    @Override // com.google.android.exoplayer2.Player.c
    public /* synthetic */ void f(int i) {
        tt5.d(this, i);
    }

    @Override // com.google.android.exoplayer2.Player.c
    public /* synthetic */ void g(k kVar, int i) {
        tt5.k(this, kVar, i);
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.AdProgressProvider
    public VideoProgressUpdate getAdProgress() {
        Player player = this.r;
        if (player == null) {
            return this.t;
        }
        if (this.E != 0 && this.G) {
            long duration = player.getDuration();
            if (duration == com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET) {
                return VideoProgressUpdate.VIDEO_TIME_NOT_READY;
            }
            return new VideoProgressUpdate(this.r.getCurrentPosition(), duration);
        }
        return VideoProgressUpdate.VIDEO_TIME_NOT_READY;
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.ContentProgressProvider
    public VideoProgressUpdate getContentProgress() {
        boolean z;
        long j;
        Player player = this.r;
        if (player == null) {
            return this.s;
        }
        if (this.y != com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET) {
            z = true;
        } else {
            z = false;
        }
        long j2 = this.L;
        if (j2 != com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET) {
            this.M = true;
            this.B = this.A.b(C.a(j2), com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET);
        } else if (this.J != com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET) {
            j2 = this.K + (SystemClock.elapsedRealtime() - this.J);
            this.B = this.A.b(C.a(j2), com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET);
        } else if (this.E == 0 && !this.G && z) {
            j2 = player.getCurrentPosition();
            int a2 = this.A.a(C.a(j2), com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET);
            if (a2 != this.B && a2 != -1) {
                long b2 = C.b(this.A.b[a2]);
                if (b2 == Long.MIN_VALUE) {
                    b2 = this.y;
                }
                if (b2 - j2 < 8000) {
                    this.B = a2;
                }
            }
        } else {
            return VideoProgressUpdate.VIDEO_TIME_NOT_READY;
        }
        if (z) {
            j = this.y;
        } else {
            j = -1;
        }
        return new VideoProgressUpdate(j2, j);
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VolumeProvider
    public int getVolume() {
        Player player = this.r;
        if (player == null) {
            return this.u;
        }
        Player.a O = player.O();
        if (O != null) {
            return (int) (O.getVolume() * 100.0f);
        }
        a78 currentTrackSelections = this.r.getCurrentTrackSelections();
        for (int i = 0; i < this.r.getRendererCount() && i < currentTrackSelections.a; i++) {
            if (this.r.getRendererType(i) == 1 && currentTrackSelections.a(i) != null) {
                return 100;
            }
        }
        return 0;
    }

    @Override // com.google.android.exoplayer2.source.ads.a
    public void handlePrepareError(int i, int i2, IOException iOException) {
        if (this.r == null) {
            return;
        }
        try {
            l(i, i2, iOException);
        } catch (Exception e) {
            o("handlePrepareError", e);
        }
    }

    public final int i(int i) {
        int[] iArr = this.A.c[i].c;
        int i2 = 0;
        while (i2 < iArr.length && iArr[i2] != 0) {
            i2++;
        }
        if (i2 == iArr.length) {
            return -1;
        }
        return i2;
    }

    public final void j(AdEvent adEvent) {
        int i;
        Ad ad = adEvent.getAd();
        switch (a.a[adEvent.getType().ordinal()]) {
            case 1:
                AdPodInfo adPodInfo = ad.getAdPodInfo();
                int podIndex = adPodInfo.getPodIndex();
                if (podIndex == -1) {
                    i = this.A.a - 1;
                } else {
                    i = podIndex + this.z;
                }
                this.C = i;
                adPodInfo.getAdPosition();
                int totalAds = adPodInfo.getTotalAds();
                this.v.start();
                AdPlaybackState adPlaybackState = this.A;
                AdPlaybackState.a[] aVarArr = adPlaybackState.c;
                int i2 = this.C;
                int i3 = aVarArr[i2].a;
                if (totalAds != i3) {
                    if (i3 == -1) {
                        this.A = adPlaybackState.d(i2, totalAds);
                        A();
                    } else {
                        ga4.i("ImaAdsLoader", "Unexpected ad count in LOADED, " + totalAds + ", expected " + i3);
                    }
                }
                if (this.C != this.B) {
                    ga4.i("ImaAdsLoader", "Expected ad group index " + this.B + ", actual ad group index " + this.C);
                    this.B = this.C;
                    return;
                }
                return;
            case 2:
                this.D = true;
                q();
                return;
            case 3:
                a.b bVar = this.q;
                if (bVar != null) {
                    bVar.onAdTapped();
                    return;
                }
                return;
            case 4:
                a.b bVar2 = this.q;
                if (bVar2 != null) {
                    bVar2.onAdClicked();
                    return;
                }
                return;
            case 5:
                this.D = false;
                u();
                return;
            case 6:
                Map<String, String> adData = adEvent.getAdData();
                String str = "AdEvent: " + adData;
                ga4.f("ImaAdsLoader", str);
                if ("adLoadError".equals(adData.get("type"))) {
                    k(new IOException(str));
                    return;
                }
                return;
            default:
                return;
        }
    }

    public final void k(Exception exc) {
        int i = this.C;
        if (i == -1) {
            i = this.B;
        }
        if (i == -1) {
            return;
        }
        AdPlaybackState adPlaybackState = this.A;
        AdPlaybackState.a aVar = adPlaybackState.c[i];
        if (aVar.a == -1) {
            AdPlaybackState d2 = adPlaybackState.d(i, Math.max(1, aVar.c.length));
            this.A = d2;
            aVar = d2.c[i];
        }
        for (int i2 = 0; i2 < aVar.a; i2++) {
            if (aVar.c[i2] == 0) {
                this.A = this.A.f(i, i2);
            }
        }
        A();
        if (this.w == null) {
            this.w = AdsMediaSource.AdLoadException.createForAdGroup(exc, i);
        }
        this.L = com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET;
        this.J = com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET;
    }

    public final void l(int i, int i2, Exception exc) {
        if (this.v == null) {
            ga4.i("ImaAdsLoader", "Ignoring ad prepare error after release");
            return;
        }
        if (this.E == 0) {
            this.J = SystemClock.elapsedRealtime();
            long b2 = C.b(this.A.b[i]);
            this.K = b2;
            if (b2 == Long.MIN_VALUE) {
                this.K = this.y;
            }
            this.I = true;
        } else {
            if (i2 > this.H) {
                for (int i3 = 0; i3 < this.k.size(); i3++) {
                    ((VideoAdPlayer.VideoAdPlayerCallback) this.k.get(i3)).onEnded();
                }
            }
            this.H = this.A.c[i].c();
            for (int i4 = 0; i4 < this.k.size(); i4++) {
                ((VideoAdPlayer.VideoAdPlayerCallback) this.k.get(i4)).onError();
            }
        }
        this.A = this.A.f(i, i2);
        A();
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
    public void loadAd(String str) {
        try {
            if (this.v == null) {
                ga4.i("ImaAdsLoader", "Ignoring loadAd after release");
                return;
            }
            if (this.C == -1) {
                ga4.i("ImaAdsLoader", "Unexpected loadAd without LOADED event; assuming ad group index is actually " + this.B);
                this.C = this.B;
                this.v.start();
            }
            int i = i(this.C);
            if (i == -1) {
                ga4.i("ImaAdsLoader", "Unexpected loadAd in an ad group with no remaining unavailable ads");
                return;
            }
            this.A = this.A.h(this.C, i, Uri.parse(str));
            A();
        } catch (Exception e) {
            o("loadAd", e);
        }
    }

    public final void o(String str, Exception exc) {
        String str2 = "Internal error in " + str;
        ga4.d("ImaAdsLoader", str2, exc);
        if (this.A == null) {
            this.A = AdPlaybackState.f;
        } else {
            int i = 0;
            while (true) {
                AdPlaybackState adPlaybackState = this.A;
                if (i >= adPlaybackState.a) {
                    break;
                }
                this.A = adPlaybackState.k(i);
                i++;
            }
        }
        A();
        a.b bVar = this.q;
        if (bVar != null) {
            bVar.b(AdsMediaSource.AdLoadException.createForUnexpected(new RuntimeException(str2, exc)), new DataSpec(this.a));
        }
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdErrorEvent.AdErrorListener
    public void onAdError(AdErrorEvent adErrorEvent) {
        AdError error = adErrorEvent.getError();
        if (this.v == null) {
            this.f185o = null;
            this.A = new AdPlaybackState(new long[0]);
            A();
        } else if (n(error)) {
            try {
                k(error);
            } catch (Exception e) {
                o("onAdError", e);
            }
        }
        if (this.w == null) {
            this.w = AdsMediaSource.AdLoadException.createForAllAds(error);
        }
        p();
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdEvent.AdEventListener
    public void onAdEvent(AdEvent adEvent) {
        adEvent.getType();
        if (this.v == null) {
            ga4.i("ImaAdsLoader", "Ignoring AdEvent after release: " + adEvent);
            return;
        }
        try {
            j(adEvent);
        } catch (Exception e) {
            o("onAdEvent", e);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsLoader.AdsLoadedListener
    public void onAdsManagerLoaded(AdsManagerLoadedEvent adsManagerLoadedEvent) {
        AdsManager adsManager = adsManagerLoadedEvent.getAdsManager();
        if (!ni8.e(this.f185o, adsManagerLoadedEvent.getUserRequestContext())) {
            adsManager.destroy();
            return;
        }
        this.f185o = null;
        this.v = adsManager;
        adsManager.addAdErrorListener(this);
        adsManager.addAdEventListener(this);
        AdEvent.AdEventListener adEventListener = this.h;
        if (adEventListener != null) {
            adsManager.addAdEventListener(adEventListener);
        }
        if (this.r != null) {
            try {
                x();
            } catch (Exception e) {
                o("onAdsManagerLoaded", e);
            }
        }
    }

    @Override // com.google.android.exoplayer2.Player.c
    public /* synthetic */ void onLoadingChanged(boolean z) {
        tt5.b(this, z);
    }

    @Override // com.google.android.exoplayer2.Player.c
    public void onPlayerStateChanged(boolean z, int i) {
        AdsManager adsManager = this.v;
        if (adsManager == null) {
            return;
        }
        int i2 = this.E;
        if (i2 == 1 && !z) {
            adsManager.pause();
        } else if (i2 == 2 && z) {
            adsManager.resume();
        } else if (i2 == 0 && i == 2 && z) {
            d();
        } else if (i2 != 0 && i == 4) {
            for (int i3 = 0; i3 < this.k.size(); i3++) {
                ((VideoAdPlayer.VideoAdPlayerCallback) this.k.get(i3)).onEnded();
            }
        }
    }

    @Override // com.google.android.exoplayer2.Player.c
    public void onPositionDiscontinuity(int i) {
        if (this.v == null) {
            return;
        }
        if (!this.G && !this.r.isPlayingAd()) {
            d();
            int i2 = 0;
            if (!this.F) {
                long currentPosition = this.r.getCurrentPosition();
                this.x.f(0, this.j);
                int e = this.j.e(C.a(currentPosition));
                if (e != -1) {
                    this.M = false;
                    this.L = currentPosition;
                    if (e != this.C) {
                        this.I = false;
                        return;
                    }
                    return;
                }
                return;
            }
            while (true) {
                AdPlaybackState adPlaybackState = this.A;
                if (i2 < adPlaybackState.a) {
                    if (adPlaybackState.b[i2] != Long.MIN_VALUE) {
                        this.A = adPlaybackState.k(i2);
                    }
                    i2++;
                } else {
                    A();
                    return;
                }
            }
        } else {
            B();
        }
    }

    @Override // com.google.android.exoplayer2.Player.c
    public /* synthetic */ void onRepeatModeChanged(int i) {
        tt5.h(this, i);
    }

    @Override // com.google.android.exoplayer2.Player.c
    public /* synthetic */ void onSeekProcessed() {
        tt5.i(this);
    }

    @Override // com.google.android.exoplayer2.Player.c
    public /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
        tt5.j(this, z);
    }

    public final void p() {
        a.b bVar;
        AdsMediaSource.AdLoadException adLoadException = this.w;
        if (adLoadException != null && (bVar = this.q) != null) {
            bVar.b(adLoadException, new DataSpec(this.a));
            this.w = null;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
    public void pauseAd() {
        if (this.E == 0) {
            return;
        }
        this.E = 2;
        for (int i = 0; i < this.k.size(); i++) {
            ((VideoAdPlayer.VideoAdPlayerCallback) this.k.get(i)).onPause();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
    public void playAd() {
        if (this.v == null) {
            ga4.i("ImaAdsLoader", "Ignoring playAd after release");
            return;
        }
        int i = this.E;
        int i2 = 0;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    this.E = 1;
                    while (i2 < this.k.size()) {
                        ((VideoAdPlayer.VideoAdPlayerCallback) this.k.get(i2)).onResume();
                        i2++;
                    }
                } else {
                    throw new IllegalStateException();
                }
            } else {
                ga4.i("ImaAdsLoader", "Unexpected playAd without stopAd");
            }
        } else {
            this.J = com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET;
            this.K = com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET;
            this.E = 1;
            for (int i3 = 0; i3 < this.k.size(); i3++) {
                ((VideoAdPlayer.VideoAdPlayerCallback) this.k.get(i3)).onPlay();
            }
            if (this.I) {
                this.I = false;
                while (i2 < this.k.size()) {
                    ((VideoAdPlayer.VideoAdPlayerCallback) this.k.get(i2)).onError();
                    i2++;
                }
            }
        }
        Player player = this.r;
        if (player == null) {
            ga4.i("ImaAdsLoader", "Unexpected playAd while detached");
        } else if (!player.getPlayWhenReady()) {
            this.v.pause();
        }
    }

    public final void q() {
        this.E = 0;
        if (this.M) {
            this.L = com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET;
            this.M = false;
        }
    }

    public void r() {
        this.f185o = null;
        AdsManager adsManager = this.v;
        if (adsManager != null) {
            AdEvent.AdEventListener adEventListener = this.h;
            if (adEventListener != null) {
                adsManager.removeAdEventListener(adEventListener);
            }
            this.v.destroy();
            this.v = null;
        }
        this.m.removeAdsLoadedListener(this);
        this.m.removeAdErrorListener(this);
        this.D = false;
        this.E = 0;
        this.w = null;
        this.A = AdPlaybackState.f;
        A();
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
    public void removeCallback(VideoAdPlayer.VideoAdPlayerCallback videoAdPlayerCallback) {
        this.k.remove(videoAdPlayerCallback);
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
    public void resumeAd() {
        o("resumeAd", new IllegalStateException("Unexpected call to resumeAd"));
    }

    @Override // com.google.android.exoplayer2.Player.c
    public /* synthetic */ void s(TrackGroupArray trackGroupArray, a78 a78Var) {
        tt5.m(this, trackGroupArray, a78Var);
    }

    @Override // com.google.android.exoplayer2.source.ads.a
    public void setSupportedContentTypes(int... iArr) {
        ArrayList arrayList = new ArrayList();
        for (int i : iArr) {
            if (i == 0) {
                arrayList.add(MimeTypes.APPLICATION_MPD);
            } else if (i == 2) {
                arrayList.add(MimeTypes.APPLICATION_M3U8);
            } else if (i == 3) {
                arrayList.addAll(Arrays.asList(MimeTypes.VIDEO_MP4, MimeTypes.VIDEO_WEBM, MimeTypes.VIDEO_H263, MimeTypes.AUDIO_MP4, MimeTypes.AUDIO_MPEG));
            }
        }
        this.p = Collections.unmodifiableList(arrayList);
    }

    @Override // com.google.android.exoplayer2.source.ads.a
    public void stop() {
        long j;
        Player player = this.r;
        if (player == null) {
            return;
        }
        if (this.v != null && this.D) {
            AdPlaybackState adPlaybackState = this.A;
            if (this.G) {
                j = C.a(player.getCurrentPosition());
            } else {
                j = 0;
            }
            this.A = adPlaybackState.g(j);
            this.v.pause();
        }
        this.u = getVolume();
        this.t = getAdProgress();
        this.s = getContentProgress();
        this.l.unregisterAllVideoControlsOverlays();
        this.r.s(this);
        this.r = null;
        this.q = null;
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
    public void stopAd() {
        if (this.v == null) {
            ga4.i("ImaAdsLoader", "Ignoring stopAd after release");
            return;
        }
        if (this.r == null) {
            ga4.i("ImaAdsLoader", "Unexpected stopAd while detached");
        }
        if (this.E == 0) {
            ga4.i("ImaAdsLoader", "Unexpected stopAd");
            return;
        }
        try {
            z();
        } catch (Exception e) {
            o("stopAd", e);
        }
    }

    public void t(ViewGroup viewGroup) {
        if (this.A == null && this.v == null && this.f185o == null) {
            this.l.setAdContainer(viewGroup);
            this.f185o = new Object();
            AdsRequest e = this.i.e();
            Uri uri = this.a;
            if (uri != null) {
                e.setAdTagUrl(uri.toString());
            } else {
                e.setAdsResponse(this.b);
            }
            int i = this.c;
            if (i != -1) {
                e.setVastLoadTimeout(i);
            }
            e.setContentProgressProvider(this);
            e.setUserRequestContext(this.f185o);
            this.m.requestAds(e);
        }
    }

    public final void u() {
        if (this.E != 0) {
            this.E = 0;
        }
        int i = this.C;
        if (i != -1) {
            this.A = this.A.k(i);
            this.C = -1;
            A();
        }
    }

    @Override // com.google.android.exoplayer2.Player.c
    public void v(k kVar, Object obj, int i) {
        if (kVar.q()) {
            return;
        }
        boolean z = true;
        if (kVar.i() != 1) {
            z = false;
        }
        ju.a(z);
        this.x = kVar;
        long j = kVar.f(0, this.j).d;
        this.y = C.b(j);
        if (j != com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET) {
            this.A = this.A.i(j);
        }
        B();
    }

    public void w(Player player) {
        boolean z;
        if (player == null) {
            return;
        }
        boolean z2 = false;
        if (Looper.getMainLooper() == Looper.myLooper()) {
            z = true;
        } else {
            z = false;
        }
        ju.g(z);
        if (player.E() == Looper.getMainLooper()) {
            z2 = true;
        }
        ju.g(z2);
        this.n = player;
    }

    public final void x() {
        AdsRenderingSettings d2 = this.i.d();
        d2.setEnablePreloading(true);
        d2.setMimeTypes(this.p);
        int i = this.d;
        if (i != -1) {
            d2.setLoadVideoTimeout(i);
        }
        int i2 = this.f;
        if (i2 != -1) {
            d2.setBitrateKbps(i2 / 1000);
        }
        d2.setFocusSkipButtonWhenAvailable(this.e);
        Set<UiElement> set = this.g;
        if (set != null) {
            d2.setUiElements(set);
        }
        long[] h = h(this.v.getAdCuePoints());
        this.A = new AdPlaybackState(h);
        long currentPosition = this.r.getCurrentPosition();
        int b2 = this.A.b(C.a(currentPosition), com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET);
        if (b2 > 0 && b2 != -1) {
            for (int i3 = 0; i3 < b2; i3++) {
                this.A = this.A.k(i3);
            }
            d2.setPlayAdsAfterTime(((h[b2] + h[b2 - 1]) / 2.0d) / 1000000.0d);
        }
        if (b2 == 0 && h[0] == 0) {
            this.z = 0;
        } else if (b2 == -1) {
            this.z = -1;
        } else {
            this.z = b2 - 1;
        }
        if (b2 != -1 && m(h)) {
            this.L = currentPosition;
        }
        this.v.init(d2);
        A();
    }

    @Override // com.google.android.exoplayer2.Player.c
    public /* synthetic */ void y(boolean z) {
        tt5.a(this, z);
    }

    public final void z() {
        this.E = 0;
        this.A = this.A.j(this.C, this.A.c[this.C].c()).g(0L);
        A();
        if (!this.G) {
            this.C = -1;
        }
    }

    public ImaAdsLoader(Context context, Uri uri, ImaSdkSettings imaSdkSettings, String str, int i, int i2, int i3, boolean z, Set set, AdEvent.AdEventListener adEventListener, d dVar) {
        ju.a((uri == null && str == null) ? false : true);
        this.a = uri;
        this.b = str;
        this.c = i;
        this.d = i2;
        this.f = i3;
        this.e = z;
        this.g = set;
        this.h = adEventListener;
        this.i = dVar;
        imaSdkSettings = imaSdkSettings == null ? dVar.c() : imaSdkSettings;
        imaSdkSettings.setPlayerType("google/exo.ext.ima");
        imaSdkSettings.setPlayerVersion("2.11.8");
        this.j = new k.b();
        this.k = new ArrayList(1);
        AdDisplayContainer b2 = dVar.b();
        this.l = b2;
        b2.setPlayer(this);
        AdsLoader a2 = dVar.a(context, imaSdkSettings, b2);
        this.m = a2;
        a2.addAdErrorListener(this);
        a2.addAdsLoadedListener(this);
        this.J = com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET;
        this.K = com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET;
        this.L = com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET;
        this.C = -1;
        this.y = com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET;
    }
}
