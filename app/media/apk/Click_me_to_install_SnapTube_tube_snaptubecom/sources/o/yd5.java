package o;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.Extractor;
/* loaded from: classes2.dex */
public class yd5 implements Extractor {
    public static final ac2 d = new ac2() { // from class: o.xd5
        @Override // o.ac2
        public final Extractor[] createExtractors() {
            Extractor[] e;
            e = yd5.e();
            return e;
        }
    };
    public tb2 a;
    public qp7 b;
    public boolean c;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Extractor[] e() {
        return new Extractor[]{new yd5()};
    }

    public static em5 f(em5 em5Var) {
        em5Var.M(0);
        return em5Var;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public boolean a(mb2 mb2Var) {
        try {
            return g(mb2Var);
        } catch (ParserException unused) {
            return false;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void b(tb2 tb2Var) {
        this.a = tb2Var;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public int d(mb2 mb2Var, y06 y06Var) {
        if (this.b == null) {
            if (g(mb2Var)) {
                mb2Var.resetPeekPosition();
            } else {
                throw new ParserException("Failed to determine bitstream type");
            }
        }
        if (!this.c) {
            x68 track = this.a.track(0, 1);
            this.a.endTracks();
            this.b.c(this.a, track);
            this.c = true;
        }
        return this.b.f(mb2Var, y06Var);
    }

    public final boolean g(mb2 mb2Var) {
        ae5 ae5Var = new ae5();
        if (ae5Var.a(mb2Var, true) && (ae5Var.b & 2) == 2) {
            int min = Math.min(ae5Var.i, 8);
            em5 em5Var = new em5(min);
            mb2Var.peekFully(em5Var.a, 0, min);
            if (ym2.o(f(em5Var))) {
                this.b = new ym2();
            } else if (yv8.p(f(em5Var))) {
                this.b = new yv8();
            } else if (sj5.n(f(em5Var))) {
                this.b = new sj5();
            }
            return true;
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long j, long j2) {
        qp7 qp7Var = this.b;
        if (qp7Var != null) {
            qp7Var.k(j, j2);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }
}
