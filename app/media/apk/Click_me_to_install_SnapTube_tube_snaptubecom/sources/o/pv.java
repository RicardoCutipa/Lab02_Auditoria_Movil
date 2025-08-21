package o;

import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import com.google.android.exoplayer2.Player;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.exoplayer.impl.PlayerType;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.base.utils.ThreadPool;
import java.util.concurrent.TimeUnit;
/* loaded from: classes3.dex */
public class pv {
    public Player d;
    public String e;
    public e f;
    public qr7 a = null;
    public int b = 0;
    public final AudioManager.OnAudioFocusChangeListener g = new d();
    public AudioManager c = (AudioManager) GlobalConfig.getAppContext().getSystemService(MimeTypes.BASE_TYPE_AUDIO);

    /* loaded from: classes3.dex */
    public class a implements w3 {
        public a() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(RxBus.d dVar) {
            if (dVar.a == 1240) {
                pv.this.m(false);
                pv.this.d.setPlayWhenReady(false);
            }
        }
    }

    /* loaded from: classes3.dex */
    public class b implements w3 {
        public b() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            ProductionEnv.throwExceptForDebugging(th);
        }
    }

    /* loaded from: classes3.dex */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (pv.this.b != 2 && pv.this.r() == 1) {
                pv.this.b = 2;
            }
        }
    }

    /* loaded from: classes3.dex */
    public class d implements AudioManager.OnAudioFocusChangeListener {

        /* loaded from: classes3.dex */
        public class a implements Runnable {
            public final /* synthetic */ int a;

            public a(int i) {
                this.a = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (!((kg3) oh4.b("ISplashAdsManager")).e()) {
                    d.this.b(this.a);
                } else {
                    ProductionEnv.debugLog("AudioFocusController", "isCurrentAdActivity = true");
                }
            }
        }

        public d() {
        }

        public final void b(int i) {
            if (i != -3) {
                if (i == -2) {
                    pv.this.b = 3;
                    pv.this.d.setPlayWhenReady(false);
                    pv.this.v();
                } else if (i != -1) {
                    if (i == 1 && (pv.this.d instanceof pe3)) {
                        pv.this.s();
                    }
                } else {
                    pv.this.m(false);
                    pv.this.p();
                    pv.this.d.setPlayWhenReady(false);
                    pv.this.v();
                }
            } else if (pv.this.d instanceof pe3) {
                ((pe3) pv.this.d).setVolume(0.2f);
            }
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int i) {
            q18.c(new a(i));
        }
    }

    /* loaded from: classes3.dex */
    public interface e {
        void v();
    }

    public pv(Player player, String str) {
        this.d = player;
        this.e = str;
        q(str);
    }

    public static /* synthetic */ Double n(Long l) {
        return Double.valueOf(l.longValue() * 0.1d);
    }

    public final double j(double d2) {
        return (d2 * 0.4000000059604645d) + 0.20000000298023224d;
    }

    public final int k() {
        if (!PlayerType.TYPE_ONLINE.equals(this.e) && !PlayerType.TYPE_VIDEO_BGM.equals(this.e)) {
            return 1;
        }
        return 2;
    }

    public String l() {
        return this.e;
    }

    public void m(boolean z) {
        if (!z && this.b == 2 && this.c.abandonAudioFocus(this.g) == 1) {
            this.b = 0;
        }
    }

    public final /* synthetic */ void o(Double d2) {
        Player player = this.d;
        if (player instanceof pe3) {
            ((pe3) player).setVolume((float) j(d2.doubleValue()));
        }
    }

    public final void p() {
        e eVar = this.f;
        if (eVar == null) {
            return;
        }
        eVar.v();
    }

    public final void q(String str) {
        if (!vv7.b0()) {
            return;
        }
        if (!PlayerType.TYPE_MINIBAR.equals(str) && !PlayerType.TYPE_LOCAL.equals(str)) {
            return;
        }
        RxBus.d().c(1240).g(RxBus.f).s0(new a(), new b());
    }

    public final int r() {
        AudioFocusRequest.Builder audioAttributes;
        AudioFocusRequest.Builder acceptsDelayedFocusGain;
        AudioFocusRequest.Builder onAudioFocusChangeListener;
        AudioFocusRequest build;
        int requestAudioFocus;
        int k = k();
        if (Build.VERSION.SDK_INT >= 26) {
            AudioManager audioManager = this.c;
            audioAttributes = sv.a(k).setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(2).build());
            acceptsDelayedFocusGain = audioAttributes.setAcceptsDelayedFocusGain(true);
            onAudioFocusChangeListener = acceptsDelayedFocusGain.setOnAudioFocusChangeListener(this.g);
            build = onAudioFocusChangeListener.build();
            requestAudioFocus = audioManager.requestAudioFocus(build);
            return requestAudioFocus;
        }
        return this.c.requestAudioFocus(this.g, 3, k);
    }

    public final void s() {
        this.a = rx.c.M(0L, 100L, TimeUnit.MILLISECONDS).A0(21).S(new pu2() { // from class: o.nv
            @Override // o.pu2
            public final Object call(Object obj) {
                Double n;
                n = pv.n((Long) obj);
                return n;
            }
        }).x0(pu6.d()).b0().W(yh.c()).r0(new w3() { // from class: o.ov
            @Override // o.w3
            public final void call(Object obj) {
                pv.this.o((Double) obj);
            }
        });
    }

    public void t(e eVar) {
        this.f = eVar;
    }

    public void u() {
        ThreadPool.a(new c());
    }

    public final void v() {
        qr7 qr7Var = this.a;
        if (qr7Var != null && !qr7Var.isUnsubscribed()) {
            this.a.unsubscribe();
        }
    }
}
