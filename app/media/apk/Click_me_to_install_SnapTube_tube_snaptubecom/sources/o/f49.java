package o;

import com.snaptube.playerv2.views.PlaybackControlView;
import com.snaptube.playerv2.views.PlaybackView;
/* loaded from: classes4.dex */
public final class f49 implements PlaybackView.a {
    public final com.snaptube.premium.playback.window.c a;

    public f49(com.snaptube.premium.playback.window.c cVar) {
        cr3.f(cVar, "mController");
        this.a = cVar;
    }

    @Override // com.snaptube.playerv2.views.PlaybackControlView.b
    public void a() {
        PlaybackView.a.C0387a.g(this);
        this.a.n0();
    }

    @Override // com.snaptube.playerv2.views.PlaybackGestureDetectorView.b
    public boolean b() {
        PlaybackView.a.C0387a.d(this);
        this.a.Z();
        return true;
    }

    @Override // com.snaptube.playerv2.views.PlaybackGestureDetectorView.b
    public void c(int i) {
        PlaybackView.a.C0387a.c(this, i);
    }

    @Override // com.snaptube.playerv2.views.PlaybackControlView.b
    public void d(long j) {
        PlaybackView.a.C0387a.q(this, j);
    }

    @Override // com.snaptube.playerv2.views.PlaybackErrorOverlayView.a
    public boolean e() {
        return PlaybackView.a.C0387a.a(this);
    }

    @Override // com.snaptube.playerv2.views.PlaybackGestureDetectorView.b
    public void f(long j) {
        PlaybackView.a.C0387a.p(this, j);
    }

    @Override // com.snaptube.playerv2.views.PlaybackControlView.b
    public void g() {
        PlaybackView.a.C0387a.l(this);
        this.a.q0();
    }

    @Override // com.snaptube.playerv2.views.PlaybackErrorOverlayView.a
    public boolean h() {
        return PlaybackView.a.C0387a.b(this);
    }

    @Override // com.snaptube.playerv2.views.PlaybackTinyControlView.a
    public void i() {
        PlaybackView.a.C0387a.k(this);
    }

    @Override // com.snaptube.playerv2.views.PlaybackControlView.b
    public void j() {
        PlaybackView.a.C0387a.h(this);
        this.a.p0();
    }

    @Override // com.snaptube.playerv2.views.PlaybackControlView.b
    public void k() {
        PlaybackView.a.C0387a.e(this);
    }

    @Override // com.snaptube.playerv2.views.PlaybackControlView.b
    public void l(long j) {
        PlaybackView.a.C0387a.t(this, j);
    }

    @Override // com.snaptube.playerv2.views.PlaybackControlView.b
    public void m(PlaybackControlView.ComponentType componentType) {
        PlaybackView.a.C0387a.m(this, componentType);
    }

    @Override // com.snaptube.playerv2.views.PlaybackGestureDetectorView.b
    public void n(long j) {
        PlaybackView.a.C0387a.s(this, j);
    }

    @Override // com.snaptube.playerv2.views.PlaybackGestureDetectorView.b
    public void o() {
        PlaybackView.a.C0387a.o(this);
    }

    @Override // com.snaptube.playerv2.views.PlaybackControlView.b
    public void p() {
        PlaybackView.a.C0387a.j(this);
        this.a.s0();
    }

    @Override // com.snaptube.playerv2.views.PlaybackControlView.b
    public void q() {
        PlaybackView.a.C0387a.f(this);
    }

    @Override // com.snaptube.playerv2.views.PlaybackControlView.b
    public void r() {
        PlaybackView.a.C0387a.r(this);
    }

    @Override // com.snaptube.playerv2.views.PlaybackControlView.b
    public void s() {
        PlaybackView.a.C0387a.i(this);
        this.a.r0();
    }

    @Override // com.snaptube.playerv2.views.PlaybackControlView.b
    public void t(int i) {
        PlaybackView.a.C0387a.n(this, i);
    }
}
