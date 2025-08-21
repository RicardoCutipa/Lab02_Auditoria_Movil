package com.pierfrancescosoffritti.youtubeplayer;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import com.bykv.vk.openvk.preload.falconx.statistic.StatisticData;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.pierfrancescosoffritti.youtubeplayer.YouTubePlayer;
/* loaded from: classes3.dex */
public class b {
    public final YouTubePlayer a;
    public final Handler b = new Handler(Looper.getMainLooper());

    /* loaded from: classes3.dex */
    public class a implements Runnable {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str;
            try {
                if (TextUtils.isEmpty(this.a)) {
                    str = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                } else {
                    str = this.a;
                }
                float parseFloat = Float.parseFloat(str);
                for (YouTubePlayer.g gVar : b.this.a.getListeners()) {
                    gVar.m(parseFloat);
                }
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: com.pierfrancescosoffritti.youtubeplayer.b$b  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public class RunnableC0350b implements Runnable {
        public final /* synthetic */ String a;

        public RunnableC0350b(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (YouTubePlayer.g gVar : b.this.a.getListeners()) {
                gVar.b(this.a);
            }
        }
    }

    /* loaded from: classes3.dex */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            for (YouTubePlayer.g gVar : b.this.a.getListeners()) {
                gVar.onReady();
            }
        }
    }

    /* loaded from: classes3.dex */
    public class d implements Runnable {
        public final /* synthetic */ String a;

        public d(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (YouTubePlayer.g gVar : b.this.a.getListeners()) {
                if ("UNSTARTED".equalsIgnoreCase(this.a)) {
                    gVar.r(-1);
                } else if ("ENDED".equalsIgnoreCase(this.a)) {
                    gVar.r(0);
                } else if ("PLAYING".equalsIgnoreCase(this.a)) {
                    gVar.r(1);
                } else if ("PAUSED".equalsIgnoreCase(this.a)) {
                    gVar.r(2);
                } else if ("BUFFERING".equalsIgnoreCase(this.a)) {
                    gVar.r(3);
                } else if ("CUED".equalsIgnoreCase(this.a)) {
                    gVar.r(5);
                }
            }
        }
    }

    /* loaded from: classes3.dex */
    public class e implements Runnable {
        public final /* synthetic */ String a;

        public e(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (YouTubePlayer.g gVar : b.this.a.getListeners()) {
                if ("small".equalsIgnoreCase(this.a)) {
                    gVar.e(0);
                } else if ("medium".equalsIgnoreCase(this.a)) {
                    gVar.e(1);
                } else if ("large".equalsIgnoreCase(this.a)) {
                    gVar.e(2);
                } else if ("hd720".equalsIgnoreCase(this.a)) {
                    gVar.e(3);
                } else if ("hd1080".equalsIgnoreCase(this.a)) {
                    gVar.e(4);
                } else if ("highres".equalsIgnoreCase(this.a)) {
                    gVar.e(5);
                } else if ("default".equalsIgnoreCase(this.a)) {
                    gVar.e(-1);
                }
            }
        }
    }

    /* loaded from: classes3.dex */
    public class f implements Runnable {
        public final /* synthetic */ String a;

        public f(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                double parseDouble = Double.parseDouble(this.a);
                for (YouTubePlayer.g gVar : b.this.a.getListeners()) {
                    gVar.a(parseDouble);
                }
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }
    }

    /* loaded from: classes3.dex */
    public class g implements Runnable {
        public final /* synthetic */ String a;

        public g(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (YouTubePlayer.g gVar : b.this.a.getListeners()) {
                if (MBridgeConstans.API_REUQEST_CATEGORY_APP.equalsIgnoreCase(this.a)) {
                    gVar.onError(0);
                } else if (CampaignEx.CLICKMODE_ON.equalsIgnoreCase(this.a)) {
                    gVar.onError(1);
                } else if (StatisticData.ERROR_CODE_NOT_FOUND.equalsIgnoreCase(this.a)) {
                    gVar.onError(2);
                } else if (StatisticData.ERROR_CODE_IO_ERROR.equalsIgnoreCase(this.a)) {
                    gVar.onError(3);
                } else if ("150".equalsIgnoreCase(this.a)) {
                    gVar.onError(3);
                }
            }
        }
    }

    /* loaded from: classes3.dex */
    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            for (YouTubePlayer.g gVar : b.this.a.getListeners()) {
                gVar.n();
            }
        }
    }

    /* loaded from: classes3.dex */
    public class i implements Runnable {
        public final /* synthetic */ float a;

        public i(float f) {
            this.a = f;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (YouTubePlayer.g gVar : b.this.a.getListeners()) {
                gVar.v(this.a);
            }
        }
    }

    /* loaded from: classes3.dex */
    public class j implements Runnable {
        public final /* synthetic */ String a;

        public j(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (YouTubePlayer.g gVar : b.this.a.getListeners()) {
                gVar.p(this.a);
            }
        }
    }

    /* loaded from: classes3.dex */
    public class k implements Runnable {
        public final /* synthetic */ String a;

        public k(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (YouTubePlayer.g gVar : b.this.a.getListeners()) {
                gVar.k(this.a);
            }
        }
    }

    public b(YouTubePlayer youTubePlayer) {
        this.a = youTubePlayer;
    }

    @JavascriptInterface
    public void currentSeconds(String str) {
        try {
            this.b.post(new i(Float.parseFloat(str)));
        } catch (NumberFormatException e2) {
            e2.printStackTrace();
        }
    }

    @JavascriptInterface
    public void onApiChange() {
        this.b.post(new h());
    }

    @JavascriptInterface
    public void onError(String str) {
        this.b.post(new g(str));
    }

    @JavascriptInterface
    public void onLog(String str) {
        this.b.post(new RunnableC0350b(str));
    }

    @JavascriptInterface
    public void onPlaybackQualityChange(String str) {
        this.b.post(new e(str));
    }

    @JavascriptInterface
    public void onPlaybackRateChange(String str) {
        this.b.post(new f(str));
    }

    @JavascriptInterface
    public void onReady() {
        this.b.post(new c());
    }

    @JavascriptInterface
    public void onStateChange(String str) {
        this.b.post(new d(str));
    }

    @JavascriptInterface
    public void onVideoDuration(String str) {
        this.b.post(new a(str));
    }

    @JavascriptInterface
    public void onVideoId(String str) {
        this.b.post(new k(str));
    }

    @JavascriptInterface
    public void onVideoTitle(String str) {
        this.b.post(new j(str));
    }
}
