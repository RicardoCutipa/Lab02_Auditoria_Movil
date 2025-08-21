package com.google.android.exoplayer2;

import o.it5;
import o.rm7;
import o.ut0;
import o.wk4;
/* loaded from: classes2.dex */
public final class d implements wk4 {
    public final rm7 a;
    public final a b;
    public Renderer c;
    public wk4 d;
    public boolean e = true;
    public boolean f;

    /* loaded from: classes2.dex */
    public interface a {
        void a(it5 it5Var);
    }

    public d(a aVar, ut0 ut0Var) {
        this.b = aVar;
        this.a = new rm7(ut0Var);
    }

    public void a(Renderer renderer) {
        if (renderer == this.c) {
            this.d = null;
            this.c = null;
            this.e = true;
        }
    }

    @Override // o.wk4
    public void b(it5 it5Var) {
        wk4 wk4Var = this.d;
        if (wk4Var != null) {
            wk4Var.b(it5Var);
            it5Var = this.d.getPlaybackParameters();
        }
        this.a.b(it5Var);
    }

    public void c(Renderer renderer) {
        wk4 wk4Var;
        wk4 mediaClock = renderer.getMediaClock();
        if (mediaClock != null && mediaClock != (wk4Var = this.d)) {
            if (wk4Var == null) {
                this.d = mediaClock;
                this.c = renderer;
                mediaClock.b(this.a.getPlaybackParameters());
                return;
            }
            throw ExoPlaybackException.createForUnexpected(new IllegalStateException("Multiple renderer media clocks enabled."));
        }
    }

    public void d(long j) {
        this.a.a(j);
    }

    public final boolean e(boolean z) {
        Renderer renderer = this.c;
        if (renderer != null && !renderer.isEnded() && (this.c.isReady() || (!z && !this.c.hasReadStreamToEnd()))) {
            return false;
        }
        return true;
    }

    public void f() {
        this.f = true;
        this.a.c();
    }

    public void g() {
        this.f = false;
        this.a.d();
    }

    @Override // o.wk4
    public it5 getPlaybackParameters() {
        wk4 wk4Var = this.d;
        if (wk4Var != null) {
            return wk4Var.getPlaybackParameters();
        }
        return this.a.getPlaybackParameters();
    }

    @Override // o.wk4
    public long getPositionUs() {
        if (this.e) {
            return this.a.getPositionUs();
        }
        return this.d.getPositionUs();
    }

    public long h(boolean z) {
        i(z);
        return getPositionUs();
    }

    public final void i(boolean z) {
        if (e(z)) {
            this.e = true;
            if (this.f) {
                this.a.c();
                return;
            }
            return;
        }
        long positionUs = this.d.getPositionUs();
        if (this.e) {
            if (positionUs < this.a.getPositionUs()) {
                this.a.d();
                return;
            }
            this.e = false;
            if (this.f) {
                this.a.c();
            }
        }
        this.a.a(positionUs);
        it5 playbackParameters = this.d.getPlaybackParameters();
        if (!playbackParameters.equals(this.a.getPlaybackParameters())) {
            this.a.b(playbackParameters);
            this.b.a(playbackParameters);
        }
    }
}
