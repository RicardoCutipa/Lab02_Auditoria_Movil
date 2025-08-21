package o;

import android.view.Surface;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.k;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.g;
import com.google.android.exoplayer2.source.h;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import o.a00;
import o.ug;
/* loaded from: classes2.dex */
public class kg implements Player.c, ms4, com.google.android.exoplayer2.audio.a, nq8, com.google.android.exoplayer2.source.h, a00.a, fo8, cw {
    public final ut0 b;
    public Player e;
    public final CopyOnWriteArraySet a = new CopyOnWriteArraySet();
    public final b d = new b();
    public final k.c c = new k.c();

    /* loaded from: classes2.dex */
    public static final class a {
        public final g.a a;
        public final com.google.android.exoplayer2.k b;
        public final int c;

        public a(g.a aVar, com.google.android.exoplayer2.k kVar, int i) {
            this.a = aVar;
            this.b = kVar;
            this.c = i;
        }
    }

    /* loaded from: classes2.dex */
    public static final class b {
        public a d;
        public a e;
        public a f;
        public boolean h;
        public final ArrayList a = new ArrayList();
        public final HashMap b = new HashMap();
        public final k.b c = new k.b();
        public com.google.android.exoplayer2.k g = com.google.android.exoplayer2.k.a;

        public a b() {
            return this.e;
        }

        public a c() {
            if (this.a.isEmpty()) {
                return null;
            }
            ArrayList arrayList = this.a;
            return (a) arrayList.get(arrayList.size() - 1);
        }

        public a d(g.a aVar) {
            return (a) this.b.get(aVar);
        }

        public a e() {
            if (!this.a.isEmpty() && !this.g.q() && !this.h) {
                return (a) this.a.get(0);
            }
            return null;
        }

        public a f() {
            return this.f;
        }

        public boolean g() {
            return this.h;
        }

        public void h(int i, g.a aVar) {
            boolean z;
            com.google.android.exoplayer2.k kVar;
            int b = this.g.b(aVar.a);
            if (b != -1) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                kVar = this.g;
            } else {
                kVar = com.google.android.exoplayer2.k.a;
            }
            if (z) {
                i = this.g.f(b, this.c).c;
            }
            a aVar2 = new a(aVar, kVar, i);
            this.a.add(aVar2);
            this.b.put(aVar, aVar2);
            this.d = (a) this.a.get(0);
            if (this.a.size() == 1 && !this.g.q()) {
                this.e = this.d;
            }
        }

        public boolean i(g.a aVar) {
            a aVar2;
            a aVar3 = (a) this.b.remove(aVar);
            if (aVar3 == null) {
                return false;
            }
            this.a.remove(aVar3);
            a aVar4 = this.f;
            if (aVar4 != null && aVar.equals(aVar4.a)) {
                if (this.a.isEmpty()) {
                    aVar2 = null;
                } else {
                    aVar2 = (a) this.a.get(0);
                }
                this.f = aVar2;
            }
            if (!this.a.isEmpty()) {
                this.d = (a) this.a.get(0);
                return true;
            }
            return true;
        }

        public void j(int i) {
            this.e = this.d;
        }

        public void k(g.a aVar) {
            this.f = (a) this.b.get(aVar);
        }

        public void l() {
            this.h = false;
            this.e = this.d;
        }

        public void m() {
            this.h = true;
        }

        public void n(com.google.android.exoplayer2.k kVar) {
            for (int i = 0; i < this.a.size(); i++) {
                a p = p((a) this.a.get(i), kVar);
                this.a.set(i, p);
                this.b.put(p.a, p);
            }
            a aVar = this.f;
            if (aVar != null) {
                this.f = p(aVar, kVar);
            }
            this.g = kVar;
            this.e = this.d;
        }

        public a o(int i) {
            a aVar = null;
            for (int i2 = 0; i2 < this.a.size(); i2++) {
                a aVar2 = (a) this.a.get(i2);
                int b = this.g.b(aVar2.a.a);
                if (b != -1 && this.g.f(b, this.c).c == i) {
                    if (aVar != null) {
                        return null;
                    }
                    aVar = aVar2;
                }
            }
            return aVar;
        }

        public final a p(a aVar, com.google.android.exoplayer2.k kVar) {
            int b = kVar.b(aVar.a.a);
            if (b == -1) {
                return aVar;
            }
            return new a(aVar.a, kVar, kVar.f(b, this.c).c);
        }
    }

    public kg(ut0 ut0Var) {
        this.b = (ut0) ju.e(ut0Var);
    }

    public ug.a A(com.google.android.exoplayer2.k kVar, int i, g.a aVar) {
        boolean z;
        if (kVar.q()) {
            aVar = null;
        }
        g.a aVar2 = aVar;
        long elapsedRealtime = this.b.elapsedRealtime();
        if (kVar == this.e.getCurrentTimeline() && i == this.e.getCurrentWindowIndex()) {
            z = true;
        } else {
            z = false;
        }
        long j = 0;
        if (aVar2 != null && aVar2.b()) {
            if (z && this.e.getCurrentAdGroupIndex() == aVar2.b && this.e.getCurrentAdIndexInAdGroup() == aVar2.c) {
                j = this.e.getCurrentPosition();
            }
        } else if (z) {
            j = this.e.getContentPosition();
        } else if (!kVar.q()) {
            j = kVar.n(i, this.c).a();
        }
        return new ug.a(elapsedRealtime, kVar, i, aVar2, j, this.e.getCurrentPosition(), this.e.l());
    }

    public final ug.a B(a aVar) {
        ju.e(this.e);
        if (aVar == null) {
            int currentWindowIndex = this.e.getCurrentWindowIndex();
            a o2 = this.d.o(currentWindowIndex);
            if (o2 == null) {
                com.google.android.exoplayer2.k currentTimeline = this.e.getCurrentTimeline();
                if (currentWindowIndex >= currentTimeline.p()) {
                    currentTimeline = com.google.android.exoplayer2.k.a;
                }
                return A(currentTimeline, currentWindowIndex, null);
            }
            aVar = o2;
        }
        return A(aVar.b, aVar.c, aVar.a);
    }

    public final ug.a C() {
        return B(this.d.b());
    }

    public final ug.a D() {
        return B(this.d.c());
    }

    public final ug.a E(int i, g.a aVar) {
        ju.e(this.e);
        if (aVar != null) {
            a d = this.d.d(aVar);
            if (d != null) {
                return B(d);
            }
            return A(com.google.android.exoplayer2.k.a, i, aVar);
        }
        com.google.android.exoplayer2.k currentTimeline = this.e.getCurrentTimeline();
        if (i >= currentTimeline.p()) {
            currentTimeline = com.google.android.exoplayer2.k.a;
        }
        return A(currentTimeline, i, null);
    }

    public final ug.a F() {
        return B(this.d.e());
    }

    public final ug.a G() {
        return B(this.d.f());
    }

    public final void H() {
        if (!this.d.g()) {
            ug.a F = F();
            this.d.m();
            Iterator it2 = this.a.iterator();
            while (it2.hasNext()) {
                ((ug) it2.next()).v(F);
            }
        }
    }

    public void I(ug ugVar) {
        this.a.remove(ugVar);
    }

    public final void J() {
        for (a aVar : new ArrayList(this.d.a)) {
            w(aVar.c, aVar.a);
        }
    }

    public void K(Player player) {
        boolean z;
        if (this.e != null && !this.d.a.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        ju.g(z);
        this.e = (Player) ju.e(player);
    }

    @Override // com.google.android.exoplayer2.Player.c
    public final void a(it5 it5Var) {
        ug.a F = F();
        Iterator it2 = this.a.iterator();
        while (it2.hasNext()) {
            ((ug) it2.next()).z(F, it5Var);
        }
    }

    @Override // com.google.android.exoplayer2.audio.a
    public final void b(ne1 ne1Var) {
        ug.a F = F();
        Iterator it2 = this.a.iterator();
        while (it2.hasNext()) {
            ((ug) it2.next()).B(F, 1, ne1Var);
        }
    }

    @Override // o.ms4
    public final void c(Metadata metadata) {
        ug.a F = F();
        Iterator it2 = this.a.iterator();
        while (it2.hasNext()) {
            ((ug) it2.next()).h(F, metadata);
        }
    }

    @Override // com.google.android.exoplayer2.source.h
    public final void d(int i, g.a aVar, h.c cVar) {
        ug.a E = E(i, aVar);
        Iterator it2 = this.a.iterator();
        while (it2.hasNext()) {
            ((ug) it2.next()).I(E, cVar);
        }
    }

    @Override // com.google.android.exoplayer2.Player.c
    public final void e(ExoPlaybackException exoPlaybackException) {
        ug.a C = C();
        Iterator it2 = this.a.iterator();
        while (it2.hasNext()) {
            ((ug) it2.next()).H(C, exoPlaybackException);
        }
    }

    @Override // com.google.android.exoplayer2.Player.c
    public void f(int i) {
        ug.a F = F();
        Iterator it2 = this.a.iterator();
        while (it2.hasNext()) {
            ((ug) it2.next()).b(F, i);
        }
    }

    @Override // com.google.android.exoplayer2.Player.c
    public final void g(com.google.android.exoplayer2.k kVar, int i) {
        this.d.n(kVar);
        ug.a F = F();
        Iterator it2 = this.a.iterator();
        while (it2.hasNext()) {
            ((ug) it2.next()).D(F, i);
        }
    }

    @Override // com.google.android.exoplayer2.source.h
    public final void h(int i, g.a aVar, h.b bVar, h.c cVar) {
        ug.a E = E(i, aVar);
        Iterator it2 = this.a.iterator();
        while (it2.hasNext()) {
            ((ug) it2.next()).f(E, bVar, cVar);
        }
    }

    @Override // o.nq8
    public final void i(Format format) {
        ug.a G = G();
        Iterator it2 = this.a.iterator();
        while (it2.hasNext()) {
            ((ug) it2.next()).l(G, 2, format);
        }
    }

    @Override // com.google.android.exoplayer2.source.h
    public final void j(int i, g.a aVar) {
        this.d.h(i, aVar);
        ug.a E = E(i, aVar);
        Iterator it2 = this.a.iterator();
        while (it2.hasNext()) {
            ((ug) it2.next()).F(E);
        }
    }

    @Override // com.google.android.exoplayer2.audio.a
    public final void k(ne1 ne1Var) {
        ug.a C = C();
        Iterator it2 = this.a.iterator();
        while (it2.hasNext()) {
            ((ug) it2.next()).u(C, 1, ne1Var);
        }
    }

    @Override // o.nq8
    public final void l(ne1 ne1Var) {
        ug.a F = F();
        Iterator it2 = this.a.iterator();
        while (it2.hasNext()) {
            ((ug) it2.next()).B(F, 2, ne1Var);
        }
    }

    @Override // com.google.android.exoplayer2.source.h
    public final void m(int i, g.a aVar, h.c cVar) {
        ug.a E = E(i, aVar);
        Iterator it2 = this.a.iterator();
        while (it2.hasNext()) {
            ((ug) it2.next()).x(E, cVar);
        }
    }

    @Override // o.fo8
    public void n(int i, int i2) {
        ug.a G = G();
        Iterator it2 = this.a.iterator();
        while (it2.hasNext()) {
            ((ug) it2.next()).a(G, i, i2);
        }
    }

    @Override // com.google.android.exoplayer2.source.h
    public final void o(int i, g.a aVar, h.b bVar, h.c cVar) {
        ug.a E = E(i, aVar);
        Iterator it2 = this.a.iterator();
        while (it2.hasNext()) {
            ((ug) it2.next()).C(E, bVar, cVar);
        }
    }

    @Override // com.google.android.exoplayer2.audio.a
    public final void onAudioDecoderInitialized(String str, long j, long j2) {
        ug.a G = G();
        Iterator it2 = this.a.iterator();
        while (it2.hasNext()) {
            ((ug) it2.next()).k(G, 1, str, j2);
        }
    }

    @Override // com.google.android.exoplayer2.audio.a
    public final void onAudioSessionId(int i) {
        ug.a G = G();
        Iterator it2 = this.a.iterator();
        while (it2.hasNext()) {
            ((ug) it2.next()).G(G, i);
        }
    }

    @Override // com.google.android.exoplayer2.audio.a
    public final void onAudioSinkUnderrun(int i, long j, long j2) {
        ug.a G = G();
        Iterator it2 = this.a.iterator();
        while (it2.hasNext()) {
            ((ug) it2.next()).A(G, i, j, j2);
        }
    }

    @Override // o.a00.a
    public final void onBandwidthSample(int i, long j, long j2) {
        ug.a D = D();
        Iterator it2 = this.a.iterator();
        while (it2.hasNext()) {
            ((ug) it2.next()).E(D, i, j, j2);
        }
    }

    @Override // o.nq8
    public final void onDroppedFrames(int i, long j) {
        ug.a C = C();
        Iterator it2 = this.a.iterator();
        while (it2.hasNext()) {
            ((ug) it2.next()).r(C, i, j);
        }
    }

    @Override // com.google.android.exoplayer2.Player.c
    public final void onLoadingChanged(boolean z) {
        ug.a F = F();
        Iterator it2 = this.a.iterator();
        while (it2.hasNext()) {
            ((ug) it2.next()).c(F, z);
        }
    }

    @Override // com.google.android.exoplayer2.Player.c
    public final void onPlayerStateChanged(boolean z, int i) {
        ug.a F = F();
        Iterator it2 = this.a.iterator();
        while (it2.hasNext()) {
            ((ug) it2.next()).m(F, z, i);
        }
    }

    @Override // com.google.android.exoplayer2.Player.c
    public final void onPositionDiscontinuity(int i) {
        this.d.j(i);
        ug.a F = F();
        Iterator it2 = this.a.iterator();
        while (it2.hasNext()) {
            ((ug) it2.next()).s(F, i);
        }
    }

    @Override // o.nq8
    public final void onRenderedFirstFrame(Surface surface) {
        ug.a G = G();
        Iterator it2 = this.a.iterator();
        while (it2.hasNext()) {
            ((ug) it2.next()).d(G, surface);
        }
    }

    @Override // com.google.android.exoplayer2.Player.c
    public final void onRepeatModeChanged(int i) {
        ug.a F = F();
        Iterator it2 = this.a.iterator();
        while (it2.hasNext()) {
            ((ug) it2.next()).i(F, i);
        }
    }

    @Override // com.google.android.exoplayer2.Player.c
    public final void onSeekProcessed() {
        if (this.d.g()) {
            this.d.l();
            ug.a F = F();
            Iterator it2 = this.a.iterator();
            while (it2.hasNext()) {
                ((ug) it2.next()).n(F);
            }
        }
    }

    @Override // com.google.android.exoplayer2.Player.c
    public final void onShuffleModeEnabledChanged(boolean z) {
        ug.a F = F();
        Iterator it2 = this.a.iterator();
        while (it2.hasNext()) {
            ((ug) it2.next()).g(F, z);
        }
    }

    @Override // o.nq8
    public final void onVideoDecoderInitialized(String str, long j, long j2) {
        ug.a G = G();
        Iterator it2 = this.a.iterator();
        while (it2.hasNext()) {
            ((ug) it2.next()).k(G, 2, str, j2);
        }
    }

    @Override // o.nq8
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        ug.a G = G();
        Iterator it2 = this.a.iterator();
        while (it2.hasNext()) {
            ((ug) it2.next()).w(G, i, i2, i3, f);
        }
    }

    @Override // o.cw
    public void p(float f) {
        ug.a G = G();
        Iterator it2 = this.a.iterator();
        while (it2.hasNext()) {
            ((ug) it2.next()).y(G, f);
        }
    }

    @Override // com.google.android.exoplayer2.source.h
    public final void q(int i, g.a aVar) {
        this.d.k(aVar);
        ug.a E = E(i, aVar);
        Iterator it2 = this.a.iterator();
        while (it2.hasNext()) {
            ((ug) it2.next()).j(E);
        }
    }

    @Override // com.google.android.exoplayer2.source.h
    public final void r(int i, g.a aVar, h.b bVar, h.c cVar) {
        ug.a E = E(i, aVar);
        Iterator it2 = this.a.iterator();
        while (it2.hasNext()) {
            ((ug) it2.next()).p(E, bVar, cVar);
        }
    }

    @Override // com.google.android.exoplayer2.Player.c
    public final void s(TrackGroupArray trackGroupArray, a78 a78Var) {
        ug.a F = F();
        Iterator it2 = this.a.iterator();
        while (it2.hasNext()) {
            ((ug) it2.next()).e(F, trackGroupArray, a78Var);
        }
    }

    @Override // com.google.android.exoplayer2.source.h
    public final void t(int i, g.a aVar, h.b bVar, h.c cVar, IOException iOException, boolean z) {
        ug.a E = E(i, aVar);
        Iterator it2 = this.a.iterator();
        while (it2.hasNext()) {
            ((ug) it2.next()).q(E, bVar, cVar, iOException, z);
        }
    }

    @Override // o.nq8
    public final void u(ne1 ne1Var) {
        ug.a C = C();
        Iterator it2 = this.a.iterator();
        while (it2.hasNext()) {
            ((ug) it2.next()).u(C, 2, ne1Var);
        }
    }

    @Override // com.google.android.exoplayer2.Player.c
    public /* synthetic */ void v(com.google.android.exoplayer2.k kVar, Object obj, int i) {
        tt5.l(this, kVar, obj, i);
    }

    @Override // com.google.android.exoplayer2.source.h
    public final void w(int i, g.a aVar) {
        ug.a E = E(i, aVar);
        if (this.d.i(aVar)) {
            Iterator it2 = this.a.iterator();
            while (it2.hasNext()) {
                ((ug) it2.next()).o(E);
            }
        }
    }

    @Override // com.google.android.exoplayer2.audio.a
    public final void x(Format format) {
        ug.a G = G();
        Iterator it2 = this.a.iterator();
        while (it2.hasNext()) {
            ((ug) it2.next()).l(G, 1, format);
        }
    }

    @Override // com.google.android.exoplayer2.Player.c
    public void y(boolean z) {
        ug.a F = F();
        Iterator it2 = this.a.iterator();
        while (it2.hasNext()) {
            ((ug) it2.next()).t(F, z);
        }
    }

    public void z(ug ugVar) {
        this.a.add(ugVar);
    }

    @Override // o.fo8
    public final void onRenderedFirstFrame() {
    }
}
