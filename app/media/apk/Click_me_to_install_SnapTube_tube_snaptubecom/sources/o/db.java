package o;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.ads.interactivemedia.v3.api.AdEvent;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.ext.ima.ImaAdsLoader;
import com.google.android.exoplayer2.j;
import com.google.android.exoplayer2.source.ads.AdsMediaSource;
import com.google.android.exoplayer2.source.dash.b;
import com.google.android.exoplayer2.source.hls.HlsMediaSource;
import com.google.android.exoplayer2.source.k;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.trackselection.a;
import com.snaptube.ads.view.AdPlayerView;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.ThreadPool;
import java.util.List;
import javax.inject.Inject;
import o.hm7;
/* loaded from: classes3.dex */
public final class db implements so4 {
    public ImaAdsLoader a;
    public com.google.android.exoplayer2.j b;
    @Inject
    com.google.android.exoplayer2.upstream.cache.a c;
    @Inject
    o7 d;
    public Player.c e;
    public AdEvent.AdEventListener f;
    public boolean g = false;
    public Player.b h = new b();

    /* loaded from: classes3.dex */
    public class a implements Runnable {
        public final /* synthetic */ com.google.android.exoplayer2.j a;

        public a(com.google.android.exoplayer2.j jVar) {
            this.a = jVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.a.release();
            } catch (Exception unused) {
            }
        }
    }

    /* loaded from: classes3.dex */
    public class b extends Player.b {
        public b() {
        }

        @Override // com.google.android.exoplayer2.Player.b, com.google.android.exoplayer2.Player.c
        public void onPlayerStateChanged(boolean z, int i) {
            if (db.this.e != null) {
                db.this.e.onPlayerStateChanged(z, i);
            }
        }
    }

    /* loaded from: classes3.dex */
    public interface c {
        void g(db dbVar);
    }

    public db(Context context) {
        ((c) fb1.a(context.getApplicationContext())).g(this);
    }

    @Override // o.so4
    public /* synthetic */ so4 a(List list) {
        return ro4.a(this, list);
    }

    @Override // o.so4
    public com.google.android.exoplayer2.source.g createMediaSource(Uri uri) {
        return d(uri);
    }

    public final com.google.android.exoplayer2.source.g d(Uri uri) {
        int g0 = ni8.g0(uri);
        if (g0 != 0) {
            if (g0 != 1) {
                if (g0 != 2) {
                    if (g0 == 3) {
                        return new k.a(this.c).createMediaSource(uri);
                    }
                    throw new IllegalStateException("Unsupported type: " + g0);
                }
                return new HlsMediaSource.b(this.c).createMediaSource(uri);
            }
            return new hm7.b(this.c).createMediaSource(uri);
        }
        return new b.d(this.c).createMediaSource(uri);
    }

    public com.google.android.exoplayer2.j e() {
        return this.b;
    }

    public void f(Player.c cVar) {
        this.e = cVar;
        com.google.android.exoplayer2.j jVar = this.b;
        if (jVar == null) {
            com.google.android.exoplayer2.j f = g72.f(GlobalConfig.getAppContext(), new DefaultTrackSelector(new a.d(new ef1())));
            this.b = f;
            f.J(this.h);
            return;
        }
        jVar.setPlayWhenReady(false);
        this.b.stop();
    }

    public boolean g() {
        com.google.android.exoplayer2.j jVar = this.b;
        if (jVar == null || jVar.getVolume() <= 0.0f) {
            return true;
        }
        return false;
    }

    @Override // o.so4
    public int[] getSupportedTypes() {
        return new int[]{0, 2, 3};
    }

    public void h(boolean z) {
        com.google.android.exoplayer2.j jVar = this.b;
        if (jVar != null) {
            if (z) {
                jVar.setVolume(0.0f);
            } else {
                jVar.setVolume(1.0f);
            }
        }
    }

    public void i() {
        com.google.android.exoplayer2.j jVar = this.b;
        if (jVar != null) {
            jVar.setPlayWhenReady(false);
        }
    }

    public void j(AdPlayerView adPlayerView, String str, String str2, String str3) {
        com.google.android.exoplayer2.j jVar = this.b;
        if (jVar != null) {
            adPlayerView.setPlayer(jVar);
            ImaAdsLoader imaAdsLoader = this.a;
            if (imaAdsLoader != null) {
                imaAdsLoader.stop();
                this.a.r();
                this.a = null;
            }
            if (!TextUtils.isEmpty(str)) {
                ImaAdsLoader a2 = new ImaAdsLoader.b(adPlayerView.getContext()).b(this.f).a(Uri.parse(str));
                this.a = a2;
                a2.w(this.b);
            }
            if (str2 == null) {
                str2 = "";
            }
            com.google.android.exoplayer2.source.g createMediaSource = new k.a(this.c).createMediaSource(Uri.parse(str2));
            if (this.a != null) {
                createMediaSource = new AdsMediaSource(createMediaSource, this, this.a, adPlayerView);
            }
            this.b.H0(createMediaSource);
            if (wd.v(str3) && !this.g) {
                this.g = true;
                h(true);
            }
            l();
        }
    }

    public void k() {
        this.g = false;
        com.google.android.exoplayer2.j jVar = this.b;
        if (jVar != null) {
            jVar.P0(null);
            this.b.setPlayWhenReady(false);
            this.b.stop();
            com.google.android.exoplayer2.j jVar2 = this.b;
            ImaAdsLoader imaAdsLoader = this.a;
            jVar2.s(this.h);
            this.b = null;
            this.a = null;
            if (imaAdsLoader != null) {
                try {
                    imaAdsLoader.r();
                } catch (Exception unused) {
                }
            }
            ThreadPool.a(new a(jVar2));
        }
    }

    public void l() {
        com.google.android.exoplayer2.j jVar = this.b;
        if (jVar != null) {
            jVar.setPlayWhenReady(true);
        }
    }

    public void m(AdEvent.AdEventListener adEventListener) {
        this.f = adEventListener;
    }

    public void n(j.c cVar) {
        com.google.android.exoplayer2.j jVar = this.b;
        if (jVar != null) {
            jVar.a(cVar);
        }
    }

    @Override // o.so4
    public so4 b(com.google.android.exoplayer2.drm.a aVar) {
        return this;
    }
}
