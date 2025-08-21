package o;

import android.os.Looper;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.Renderer;
import com.google.android.exoplayer2.RendererCapabilities;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSession;
/* loaded from: classes2.dex */
public abstract class p60 implements Renderer, RendererCapabilities {
    public final int a;
    public ih6 c;
    public int d;
    public int e;
    public ar6 f;
    public Format[] g;
    public long h;
    public boolean j;
    public boolean k;
    public final yp2 b = new yp2();
    public long i = Long.MIN_VALUE;

    public p60(int i) {
        this.a = i;
    }

    public static boolean w(com.google.android.exoplayer2.drm.a aVar, DrmInitData drmInitData) {
        if (drmInitData == null) {
            return true;
        }
        if (aVar == null) {
            return false;
        }
        return aVar.a(drmInitData);
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void c(ih6 ih6Var, Format[] formatArr, ar6 ar6Var, long j, boolean z, long j2) {
        boolean z2;
        if (this.e == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        ju.g(z2);
        this.c = ih6Var;
        this.e = 1;
        o(z);
        e(formatArr, ar6Var, j2);
        p(j, z);
    }

    @Override // com.google.android.exoplayer2.Renderer
    public /* synthetic */ void d(float f) {
        gh6.a(this, f);
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void disable() {
        boolean z = true;
        if (this.e != 1) {
            z = false;
        }
        ju.g(z);
        this.b.a();
        this.e = 0;
        this.f = null;
        this.g = null;
        this.j = false;
        n();
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void e(Format[] formatArr, ar6 ar6Var, long j) {
        ju.g(!this.j);
        this.f = ar6Var;
        this.i = j;
        this.g = formatArr;
        this.h = j;
        t(formatArr, j);
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final long f() {
        return this.i;
    }

    public final ExoPlaybackException g(Exception exc, Format format) {
        int i;
        if (format != null && !this.k) {
            this.k = true;
            try {
                i = hh6.d(a(format));
            } catch (ExoPlaybackException unused) {
            } finally {
                this.k = false;
            }
            return ExoPlaybackException.createForRenderer(exc, j(), format, i);
        }
        i = 4;
        return ExoPlaybackException.createForRenderer(exc, j(), format, i);
    }

    @Override // com.google.android.exoplayer2.Renderer
    public wk4 getMediaClock() {
        return null;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final int getState() {
        return this.e;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final ar6 getStream() {
        return this.f;
    }

    @Override // com.google.android.exoplayer2.Renderer, com.google.android.exoplayer2.RendererCapabilities
    public final int getTrackType() {
        return this.a;
    }

    public final ih6 h() {
        return this.c;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final boolean hasReadStreamToEnd() {
        if (this.i == Long.MIN_VALUE) {
            return true;
        }
        return false;
    }

    public final yp2 i() {
        this.b.a();
        return this.b;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final boolean isCurrentStreamFinal() {
        return this.j;
    }

    public final int j() {
        return this.d;
    }

    public final Format[] k() {
        return this.g;
    }

    public final DrmSession l(Format format, Format format2, com.google.android.exoplayer2.drm.a aVar, DrmSession drmSession) {
        DrmInitData drmInitData;
        DrmInitData drmInitData2 = format2.l;
        DrmSession drmSession2 = null;
        if (format == null) {
            drmInitData = null;
        } else {
            drmInitData = format.l;
        }
        if (!(!ni8.e(drmInitData2, drmInitData))) {
            return drmSession;
        }
        if (format2.l != null) {
            if (aVar != null) {
                drmSession2 = aVar.d((Looper) ju.e(Looper.myLooper()), format2.l);
            } else {
                throw g(new IllegalStateException("Media requires a DrmSessionManager"), format2);
            }
        }
        if (drmSession != null) {
            drmSession.release();
        }
        return drmSession2;
    }

    public final boolean m() {
        if (hasReadStreamToEnd()) {
            return this.j;
        }
        return this.f.isReady();
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void maybeThrowStreamError() {
        this.f.maybeThrowError();
    }

    public abstract void n();

    public abstract void p(long j, boolean z);

    @Override // com.google.android.exoplayer2.Renderer
    public final void reset() {
        boolean z;
        if (this.e == 0) {
            z = true;
        } else {
            z = false;
        }
        ju.g(z);
        this.b.a();
        q();
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void resetPosition(long j) {
        this.j = false;
        this.i = j;
        p(j, false);
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void setCurrentStreamFinal() {
        this.j = true;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void setIndex(int i) {
        this.d = i;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void start() {
        boolean z = true;
        if (this.e != 1) {
            z = false;
        }
        ju.g(z);
        this.e = 2;
        r();
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void stop() {
        boolean z;
        if (this.e == 2) {
            z = true;
        } else {
            z = false;
        }
        ju.g(z);
        this.e = 1;
        s();
    }

    public int supportsMixedMimeTypeAdaptation() {
        return 0;
    }

    public final int u(yp2 yp2Var, DecoderInputBuffer decoderInputBuffer, boolean z) {
        int c = this.f.c(yp2Var, decoderInputBuffer, z);
        if (c == -4) {
            if (decoderInputBuffer.h()) {
                this.i = Long.MIN_VALUE;
                if (this.j) {
                    return -4;
                }
                return -3;
            }
            long j = decoderInputBuffer.e + this.h;
            decoderInputBuffer.e = j;
            this.i = Math.max(this.i, j);
        } else if (c == -5) {
            Format format = yp2Var.c;
            long j2 = format.m;
            if (j2 != Long.MAX_VALUE) {
                yp2Var.c = format.q(j2 + this.h);
            }
        }
        return c;
    }

    public int v(long j) {
        return this.f.skipData(j - this.h);
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final RendererCapabilities getCapabilities() {
        return this;
    }

    public void q() {
    }

    public void r() {
    }

    public void s() {
    }

    public void o(boolean z) {
    }

    @Override // com.google.android.exoplayer2.i.b
    public void handleMessage(int i, Object obj) {
    }

    public void t(Format[] formatArr, long j) {
    }
}
