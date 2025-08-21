package o;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.trackselection.a;
import com.google.android.exoplayer2.upstream.a;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.snaptube.exoplayer.impl.PlayerType;
import com.snaptube.exoplayer.impl.VideoPlayInfo;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import dagger.Lazy;
import java.util.ArrayList;
import javax.inject.Inject;
import javax.inject.Named;
import o.lg1;
/* loaded from: classes3.dex */
public class uu5 {
    public static final String q = "uu5";
    public static boolean r = false;
    public pe3 a;
    public pe3 b;
    public pe3 c;
    public pe3 d;
    @Inject
    @Named("YouTubePlayer")
    Lazy<pe3> e;
    @Inject
    Lazy<a00> f;
    @Inject
    Lazy<com.google.android.exoplayer2.upstream.cache.a> g;
    @Inject
    Lazy<Cache> h;
    @Inject
    Lazy<er8> i;
    @Inject
    Lazy<bb3> j;
    public Context k;
    public pe3 l;
    public b m;
    public final Runnable n = new Runnable() { // from class: o.ru5
        @Override // java.lang.Runnable
        public final void run() {
            uu5.this.u();
        }
    };

    /* renamed from: o  reason: collision with root package name */
    public final Runnable f667o = new Runnable() { // from class: o.su5
        @Override // java.lang.Runnable
        public final void run() {
            uu5.this.v();
        }
    };
    public final Runnable p = new Runnable() { // from class: o.tu5
        @Override // java.lang.Runnable
        public final void run() {
            uu5.this.w();
        }
    };

    /* loaded from: classes3.dex */
    public interface a {
        void l0(uu5 uu5Var);
    }

    /* loaded from: classes3.dex */
    public interface b {
        void b();
    }

    public uu5(Context context) {
        ((a) fb1.a(context.getApplicationContext())).l0(this);
        this.k = context;
    }

    public static void A() {
        r = true;
    }

    public static void B(Context context, boolean z) {
        C(context, z, false);
    }

    public static void C(Context context, boolean z, boolean z2) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.snaptube.player", 0);
        int i = sharedPreferences.getInt("webview_error_times", 0);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        if (z) {
            edit.putInt("webview_error_times", i + 1);
        } else {
            edit.putInt("webview_error_times", Integer.MAX_VALUE);
        }
        edit.putLong("webview_error_millis", System.currentTimeMillis());
        edit.putInt("exo_play_times", 0);
        if (z2) {
            edit.commit();
        } else {
            edit.apply();
        }
    }

    public static void D(Context context) {
        F();
    }

    public static void F() {
        GlobalConfig.getAppContext().getSharedPreferences("com.snaptube.player", 0).edit().putInt("webview_error_times", 0).apply();
    }

    public static boolean H() {
        return GlobalConfig.getAppContext().getSharedPreferences(fk5.a, 0).getBoolean("backdoor.force_use_webview_player", false);
    }

    public static boolean I() {
        SharedPreferences sharedPreferences = GlobalConfig.getAppContext().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0);
        int i = sharedPreferences.getInt("key.webview_interval_seconds", 604800) * 1000;
        int i2 = sharedPreferences.getInt("key.webview_interval_times", Integer.MAX_VALUE);
        if (i <= 0 || i2 <= 0) {
            return false;
        }
        return true;
    }

    public static boolean J(VideoPlayInfo videoPlayInfo) {
        if (!t()) {
            return true;
        }
        int n = n();
        int o2 = o() * 1000;
        int p = p();
        String str = q;
        ProductionEnv.debugLog(str, "MaxRetryTimes: " + n + ", IntervalMillis: " + o2 + ", IntervalTimes: " + p);
        if (o2 <= 0 || p <= 0) {
            return false;
        }
        if (r) {
            return true;
        }
        if (videoPlayInfo.hasAutoRetry) {
            F();
            return true;
        }
        SharedPreferences sharedPreferences = GlobalConfig.getAppContext().getSharedPreferences("com.snaptube.player", 0);
        int i = sharedPreferences.getInt("webview_error_times", 0);
        ProductionEnv.debugLog(str, "WebView current retry time: " + i);
        if (i <= n) {
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis() - sharedPreferences.getLong("webview_error_millis", 0L);
        ProductionEnv.debugLog(str, "Interval of last error: " + currentTimeMillis + "ms");
        if (currentTimeMillis > o2) {
            F();
            return false;
        }
        int i2 = sharedPreferences.getInt("exo_play_times", 0);
        ProductionEnv.debugLog(str, "ExoPlayer played times: " + i2);
        if (i2 < p) {
            return true;
        }
        F();
        return false;
    }

    public static boolean d(int i, int i2) {
        if (i >= i2) {
            return true;
        }
        return false;
    }

    public static s44 e() {
        bf1 bf1Var = new bf1(true, 65536);
        SharedPreferences sharedPreferences = GlobalConfig.getAppContext().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0);
        int i = 5000;
        int i2 = sharedPreferences.getInt("key.video_min_buffer", 5000);
        int i3 = 10000;
        int i4 = sharedPreferences.getInt("key.video_max_buffer", 10000);
        int g = g();
        int i5 = 2000;
        int i6 = sharedPreferences.getInt("key.video_buffer_for_playback_after_rebuffer", 2000);
        ProductionEnv.debugLog("PlayerProvider", "minBuffer: " + i2 + ", maxBuffer: " + i4 + ", bufferForPlayback: " + g + ", bufferForPlaybackAfterRebuffer: " + i6);
        if (d(g, 0) && d(i6, 0) && d(i2, g) && d(i2, i6) && d(i4, i2)) {
            i5 = i6;
            i = i2;
            i3 = i4;
        } else {
            ReportPropertyBuilder.e().setEventName("Trigger").setAction("CreateLoadControlError").setProperty("arg1", String.valueOf(i2)).setProperty("arg3", String.valueOf(i4)).setProperty("arg4", String.valueOf(g)).setProperty("arg5", String.valueOf(i6)).reportEvent();
            g = 1000;
        }
        return new lg1.a().b(bf1Var).c(i, i3, g, i5).e(-1).d(true).a();
    }

    public static int g() {
        return GlobalConfig.getAppContext().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getInt("key.video_buffer_for_playback", 1000);
    }

    public static int n() {
        return GlobalConfig.getAppContext().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getInt("key.webview_retry_times_limit", 0);
    }

    public static int o() {
        return GlobalConfig.getAppContext().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getInt("key.webview_interval_seconds", 604800);
    }

    public static int p() {
        return GlobalConfig.getAppContext().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getInt("key.webview_interval_times", Integer.MAX_VALUE);
    }

    public static void r(Context context, Throwable th) {
        if (th != null && (th instanceof IllegalStateException)) {
            String message = th.getMessage();
            if (!TextUtils.isEmpty(message) && message.contains("YouTubeServiceEntity")) {
                C(context, true, true);
            }
        }
    }

    public static boolean s() {
        return !t();
    }

    public static boolean t() {
        if (H()) {
            return true;
        }
        return GlobalConfig.getAppContext().getSharedPreferences("pref.switches", 0).getBoolean("key.enable_youtube_sdk", false);
    }

    public static void y(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.snaptube.player", 0);
        sharedPreferences.edit().putInt("exo_play_times", sharedPreferences.getInt("exo_play_times", 0) + 1).apply();
    }

    public synchronized void E(pe3 pe3Var) {
        try {
            if (pe3Var == this.b) {
                this.b = null;
            } else if (pe3Var == this.a) {
                this.a = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void G(b bVar) {
        this.m = bVar;
    }

    public final pe3 f() {
        pe3 pe3Var = this.c;
        if (pe3Var != null) {
            return pe3Var;
        }
        uv5 x = x(new bw((bb3) this.j.get()), PlayerType.TYPE_MINIBAR);
        this.c = x;
        return x;
    }

    public ArrayList h() {
        ArrayList arrayList = new ArrayList();
        pe3 pe3Var = this.a;
        if (pe3Var != null) {
            arrayList.add(pe3Var);
        }
        pe3 pe3Var2 = this.d;
        if (pe3Var2 != null) {
            arrayList.add(pe3Var2);
        }
        return arrayList;
    }

    public final pe3 i() {
        pe3 pe3Var = this.b;
        if (pe3Var != null) {
            return pe3Var;
        }
        b72 b72Var = new b72(this.k, new DefaultTrackSelector(new a.d((a00) this.f.get())), e(), PlayerType.TYPE_LOCAL);
        this.b = b72Var;
        return b72Var;
    }

    public final pe3 j() {
        pe3 pe3Var = this.a;
        if (pe3Var != null) {
            return pe3Var;
        }
        uv5 x = x((bb3) this.j.get(), PlayerType.TYPE_ONLINE);
        this.a = x;
        x.B(rr5.a.a().getSpeed());
        return this.a;
    }

    public pe3 k() {
        return this.l;
    }

    public synchronized pe3 l(VideoPlayInfo videoPlayInfo) {
        pe3 q2;
        try {
            if (videoPlayInfo.fileUrl != null) {
                q2 = i();
            } else if (videoPlayInfo.isAudio()) {
                q2 = f();
            } else if (J(videoPlayInfo)) {
                q2 = j();
            } else {
                String str = videoPlayInfo.videoUrl;
                if (str != null && !hb9.B(str)) {
                    q2 = j();
                } else {
                    q2 = q();
                }
            }
            this.l = q2;
        } catch (Throwable th) {
            throw th;
        }
        return q2;
    }

    public Runnable m(pe3 pe3Var) {
        if (pe3Var == null) {
            return null;
        }
        if (pe3Var == this.b) {
            return this.n;
        }
        if (pe3Var == this.a) {
            return this.f667o;
        }
        if (pe3Var != this.d) {
            return null;
        }
        return this.p;
    }

    public final pe3 q() {
        pe3 pe3Var = this.d;
        if (pe3Var != null) {
            return pe3Var;
        }
        pe3 pe3Var2 = (pe3) this.e.get();
        this.d = pe3Var2;
        return pe3Var2;
    }

    public final /* synthetic */ void u() {
        pe3 pe3Var = this.b;
        if (pe3Var != null && pe3Var.getPlaybackState() == 1) {
            ProductionEnv.d(q, "playerLocal release()");
            this.b.release();
            this.b = null;
        }
    }

    public final /* synthetic */ void v() {
        pe3 pe3Var = this.a;
        if (pe3Var != null && pe3Var.getPlaybackState() == 1) {
            ProductionEnv.d(q, "playerOnline release()");
            this.a.release();
            this.a = null;
        }
    }

    public final /* synthetic */ void w() {
        pe3 pe3Var = this.d;
        if (pe3Var != null && pe3Var.getPlaybackState() == 1) {
            ProductionEnv.d(q, "youtubeWebViewPlayer release()");
            this.d.release();
            this.d = null;
        }
    }

    public final uv5 x(bb3 bb3Var, String str) {
        return new uv5(this.k, (er8) this.i.get(), new DefaultTrackSelector(new a.d((a00) this.f.get())), e(), (a.InterfaceC0227a) this.g.get(), (a00) this.f.get(), (Cache) this.h.get(), bb3Var, str);
    }

    public void z() {
        b bVar = this.m;
        if (bVar != null) {
            bVar.b();
        }
    }
}
