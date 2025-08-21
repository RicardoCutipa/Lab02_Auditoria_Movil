package com.google.android.exoplayer2.extractor.ts;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseArray;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ts.TsPayloadReader;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import o.ac2;
import o.dm5;
import o.em5;
import o.f96;
import o.g96;
import o.h17;
import o.mb2;
import o.o38;
import o.tb2;
import o.y06;
/* loaded from: classes2.dex */
public final class p implements Extractor {
    public static final ac2 l = new ac2() { // from class: o.h96
        @Override // o.ac2
        public final Extractor[] createExtractors() {
            Extractor[] e;
            e = com.google.android.exoplayer2.extractor.ts.p.e();
            return e;
        }
    };
    public final o38 a;
    public final SparseArray b;
    public final em5 c;
    public final g96 d;
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;
    public f96 i;
    public tb2 j;
    public boolean k;

    /* loaded from: classes2.dex */
    public static final class a {
        public final h a;
        public final o38 b;
        public final dm5 c = new dm5(new byte[64]);
        public boolean d;
        public boolean e;
        public boolean f;
        public int g;
        public long h;

        public a(h hVar, o38 o38Var) {
            this.a = hVar;
            this.b = o38Var;
        }

        public void a(em5 em5Var) {
            em5Var.h(this.c.a, 0, 3);
            this.c.o(0);
            b();
            em5Var.h(this.c.a, 0, this.g);
            this.c.o(0);
            c();
            this.a.d(this.h, 4);
            this.a.b(em5Var);
            this.a.packetFinished();
        }

        public final void b() {
            this.c.q(8);
            this.d = this.c.g();
            this.e = this.c.g();
            this.c.q(6);
            this.g = this.c.h(8);
        }

        public final void c() {
            this.h = 0L;
            if (this.d) {
                this.c.q(4);
                this.c.q(1);
                this.c.q(1);
                long h = (this.c.h(3) << 30) | (this.c.h(15) << 15) | this.c.h(15);
                this.c.q(1);
                if (!this.f && this.e) {
                    this.c.q(4);
                    this.c.q(1);
                    this.c.q(1);
                    this.c.q(1);
                    this.b.b((this.c.h(3) << 30) | (this.c.h(15) << 15) | this.c.h(15));
                    this.f = true;
                }
                this.h = this.b.b(h);
            }
        }

        public void d() {
            this.f = false;
            this.a.seek();
        }
    }

    public p() {
        this(new o38(0L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Extractor[] e() {
        return new Extractor[]{new p()};
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public boolean a(mb2 mb2Var) {
        byte[] bArr = new byte[14];
        mb2Var.peekFully(bArr, 0, 14);
        if (442 != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        mb2Var.advancePeekPosition(bArr[13] & 7);
        mb2Var.peekFully(bArr, 0, 3);
        if (1 != (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
            return false;
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void b(tb2 tb2Var) {
        this.j = tb2Var;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public int d(mb2 mb2Var, y06 y06Var) {
        long j;
        long j2;
        h hVar;
        long length = mb2Var.getLength();
        int i = (length > (-1L) ? 1 : (length == (-1L) ? 0 : -1));
        if (i != 0 && !this.d.e()) {
            return this.d.g(mb2Var, y06Var);
        }
        f(length);
        f96 f96Var = this.i;
        if (f96Var != null && f96Var.d()) {
            return this.i.c(mb2Var, y06Var);
        }
        mb2Var.resetPeekPosition();
        if (i != 0) {
            j = length - mb2Var.getPeekPosition();
        } else {
            j = -1;
        }
        if ((j != -1 && j < 4) || !mb2Var.peekFully(this.c.a, 0, 4, true)) {
            return -1;
        }
        this.c.M(0);
        int k = this.c.k();
        if (k == 441) {
            return -1;
        }
        if (k == 442) {
            mb2Var.peekFully(this.c.a, 0, 10);
            this.c.M(9);
            mb2Var.skipFully((this.c.z() & 7) + 14);
            return 0;
        } else if (k == 443) {
            mb2Var.peekFully(this.c.a, 0, 2);
            this.c.M(0);
            mb2Var.skipFully(this.c.F() + 6);
            return 0;
        } else if (((k & (-256)) >> 8) != 1) {
            mb2Var.skipFully(1);
            return 0;
        } else {
            int i2 = k & 255;
            a aVar = (a) this.b.get(i2);
            if (!this.e) {
                if (aVar == null) {
                    if (i2 == 189) {
                        hVar = new b();
                        this.f = true;
                        this.h = mb2Var.getPosition();
                    } else if ((k & 224) == 192) {
                        hVar = new n();
                        this.f = true;
                        this.h = mb2Var.getPosition();
                    } else if ((k & 240) == 224) {
                        hVar = new i();
                        this.g = true;
                        this.h = mb2Var.getPosition();
                    } else {
                        hVar = null;
                    }
                    if (hVar != null) {
                        hVar.c(this.j, new TsPayloadReader.d(i2, 256));
                        aVar = new a(hVar, this.a);
                        this.b.put(i2, aVar);
                    }
                }
                if (this.f && this.g) {
                    j2 = this.h + PlaybackStateCompat.ACTION_PLAY_FROM_URI;
                } else {
                    j2 = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
                }
                if (mb2Var.getPosition() > j2) {
                    this.e = true;
                    this.j.endTracks();
                }
            }
            mb2Var.peekFully(this.c.a, 0, 2);
            this.c.M(0);
            int F = this.c.F() + 6;
            if (aVar == null) {
                mb2Var.skipFully(F);
            } else {
                this.c.I(F);
                mb2Var.readFully(this.c.a, 0, F);
                this.c.M(6);
                aVar.a(this.c);
                em5 em5Var = this.c;
                em5Var.L(em5Var.b());
            }
            return 0;
        }
    }

    public final void f(long j) {
        if (!this.k) {
            this.k = true;
            if (this.d.c() != C.TIME_UNSET) {
                f96 f96Var = new f96(this.d.d(), this.d.c(), j);
                this.i = f96Var;
                this.j.h(f96Var.b());
                return;
            }
            this.j.h(new h17.b(this.d.c()));
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long j, long j2) {
        if (this.a.e() == C.TIME_UNSET || (this.a.c() != 0 && this.a.c() != j2)) {
            this.a.g();
            this.a.h(j2);
        }
        f96 f96Var = this.i;
        if (f96Var != null) {
            f96Var.h(j2);
        }
        for (int i = 0; i < this.b.size(); i++) {
            ((a) this.b.valueAt(i)).d();
        }
    }

    public p(o38 o38Var) {
        this.a = o38Var;
        this.c = new em5(4096);
        this.b = new SparseArray();
        this.d = new g96();
    }
}
