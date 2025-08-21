package com.snaptube.premium.playback.detail;

import com.snaptube.dataadapter.IYouTubeDataAdapter;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.util.ProductionEnv;
import javax.inject.Inject;
import net.pubnative.mediation.broadcast.MediationEventBus;
import o.cr3;
import o.dt5;
import o.fb1;
import o.ie3;
import o.j24;
import o.k24;
import o.kb7;
import o.me3;
import o.nf1;
import o.nn1;
import o.zd0;
/* loaded from: classes4.dex */
public final class YoutubePlaybackTracker extends kb7 implements me3 {
    public static final a h = new a(null);
    public final j24 a;
    public final dt5 b;
    @Inject
    public IYouTubeDataAdapter c;
    public float d;
    public float e;
    public long f;
    public String g;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public YoutubePlaybackTracker(j24 j24Var, dt5 dt5Var) {
        cr3.f(j24Var, "lifecycleOwner");
        cr3.f(dt5Var, MediationEventBus.PARAM_PROVIDER);
        this.a = j24Var;
        this.b = dt5Var;
        ((com.snaptube.premium.app.d) fb1.c(PhoenixApplication.y())).L(this);
        this.d = 10000.0f;
    }

    @Override // o.me3
    public void C() {
    }

    @Override // o.kb7, o.ee3
    public void b() {
    }

    @Override // o.me3
    public void c(Exception exc) {
        cr3.f(exc, "error");
    }

    @Override // o.me3
    public void d(VideoInfo videoInfo) {
        me3.a.b(this, videoInfo);
    }

    @Override // o.me3
    public void f(ie3 ie3Var, ie3 ie3Var2) {
        me3.a.a(this, ie3Var, ie3Var2);
    }

    @Override // o.me3
    public void g(boolean z, int i) {
        i(z, i);
    }

    @Override // o.me3
    public void h(long j, long j2) {
        j((int) ((((float) j) / ((float) j2)) * 100), j);
    }

    @Override // o.kb7, o.ee3
    public void i(boolean z, int i) {
        String S = this.b.S();
        if (!cr3.a(S, this.g)) {
            k();
            this.g = S;
        }
        if (i == 4) {
            l(this.e, (((float) this.f) / 1000.0f) + 10);
        }
    }

    @Override // o.kb7, o.ee3
    public void j(int i, long j) {
        float f;
        int i2;
        ProductionEnv.d("YoutubePlaybackTracker", "onProgressChanged: " + i + " " + j);
        if (i == 0 && j == 0) {
            this.e = 0.0f;
            this.d = 10000.0f;
        }
        this.f = j;
        float f2 = (float) j;
        if (f2 >= this.d) {
            float f3 = f2 / 1000.0f;
            l(this.e, f3);
            this.e = f3;
        }
        if (i < 10) {
            f = this.e * 1000;
            i2 = 10000;
        } else {
            f = this.e * 1000;
            i2 = 40000;
        }
        this.d = f + i2;
    }

    public final void k() {
        String S = this.b.S();
        if (S != null) {
            zd0.d(k24.a(this.a), nn1.b(), null, new YoutubePlaybackTracker$doPlaybackTrack$1(this, S, null), 2, null);
        }
    }

    public final void l(float f, float f2) {
        String S = this.b.S();
        if (S != null) {
            zd0.d(k24.a(this.a), nn1.b(), null, new YoutubePlaybackTracker$doWatchTimeTrack$1(this, S, f, f2, null), 2, null);
        }
    }

    public final IYouTubeDataAdapter m() {
        IYouTubeDataAdapter iYouTubeDataAdapter = this.c;
        if (iYouTubeDataAdapter != null) {
            return iYouTubeDataAdapter;
        }
        cr3.w("youtubeDataAdapter");
        return null;
    }

    @Override // o.me3
    public void o() {
    }
}
