package o;

import android.media.AudioManager;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import o.qv;
/* loaded from: classes3.dex */
public final class qv {
    public static final a e = new a(null);
    public final b a;
    public int b;
    public final AudioManager c;
    public final c d;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public interface b {
        void o(int i);
    }

    /* loaded from: classes3.dex */
    public static final class c implements AudioManager.OnAudioFocusChangeListener {
        public c() {
        }

        public static final void b(c cVar, int i) {
            cr3.f(cVar, "this$0");
            cVar.c(i);
        }

        public final void c(int i) {
            if (i == -2 || i == -1) {
                if (((kg3) oh4.b("ISplashAdsManager")).e()) {
                    ProductionEnv.debugLog("AudioFocusController", "isCurrentAdActivity = true");
                    return;
                }
                qv.this.b();
            }
            b bVar = qv.this.a;
            if (bVar != null) {
                bVar.o(i);
            }
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(final int i) {
            q18.c(new Runnable() { // from class: o.rv
                @Override // java.lang.Runnable
                public final void run() {
                    qv.c.b(qv.c.this, i);
                }
            });
        }
    }

    public qv() {
        this(null, 1, null);
    }

    public final void b() {
        Integer num;
        if (this.b == 2) {
            AudioManager audioManager = this.c;
            if (audioManager != null) {
                num = Integer.valueOf(audioManager.abandonAudioFocus(this.d));
            } else {
                num = null;
            }
            if (num != null && num.intValue() == 1) {
                this.b = 0;
            }
        }
    }

    public final void c() {
        Integer num;
        if (this.b != 2) {
            AudioManager audioManager = this.c;
            if (audioManager != null) {
                num = Integer.valueOf(audioManager.requestAudioFocus(this.d, 3, 2));
            } else {
                num = null;
            }
            if (num != null && num.intValue() == 1) {
                this.b = 2;
            }
        }
    }

    public qv(b bVar) {
        this.a = bVar;
        Object systemService = GlobalConfig.getAppContext().getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        this.c = systemService instanceof AudioManager ? (AudioManager) systemService : null;
        this.d = new c();
    }

    public /* synthetic */ qv(b bVar, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? null : bVar);
    }
}
