package o;

import com.google.android.exoplayer2.ExoPlaybackException;
/* loaded from: classes3.dex */
public abstract class kb7 implements ee3 {
    @Override // o.ee3
    public void e(ExoPlaybackException exoPlaybackException) {
        cr3.f(exoPlaybackException, "exception");
    }

    @Override // o.ee3
    public /* synthetic */ void j(int i, long j) {
        de3.a(this, i, j);
    }

    @Override // o.ee3
    public /* synthetic */ void onRenderedFirstFrame() {
        de3.b(this);
    }

    @Override // o.ee3
    public void b() {
    }

    @Override // o.ee3
    public void a(int i, int i2) {
    }

    @Override // o.ee3
    public void i(boolean z, int i) {
    }
}
