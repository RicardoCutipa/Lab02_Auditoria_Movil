package o;

import com.google.android.exoplayer2.ParserException;
import java.io.EOFException;
/* loaded from: classes2.dex */
public final class ae5 {
    public int a;
    public int b;
    public long c;
    public long d;
    public long e;
    public long f;
    public int g;
    public int h;
    public int i;
    public final int[] j = new int[255];
    public final em5 k = new em5(255);

    public boolean a(mb2 mb2Var, boolean z) {
        this.k.H();
        b();
        if ((mb2Var.getLength() != -1 && mb2Var.getLength() - mb2Var.getPeekPosition() < 27) || !mb2Var.peekFully(this.k.a, 0, 27, true)) {
            if (z) {
                return false;
            }
            throw new EOFException();
        } else if (this.k.B() != 1332176723) {
            if (z) {
                return false;
            }
            throw new ParserException("expected OggS capture pattern at begin of page");
        } else {
            int z2 = this.k.z();
            this.a = z2;
            if (z2 != 0) {
                if (z) {
                    return false;
                }
                throw new ParserException("unsupported bit stream revision");
            }
            this.b = this.k.z();
            this.c = this.k.o();
            this.d = this.k.p();
            this.e = this.k.p();
            this.f = this.k.p();
            int z3 = this.k.z();
            this.g = z3;
            this.h = z3 + 27;
            this.k.H();
            mb2Var.peekFully(this.k.a, 0, this.g);
            for (int i = 0; i < this.g; i++) {
                this.j[i] = this.k.z();
                this.i += this.j[i];
            }
            return true;
        }
    }

    public void b() {
        this.a = 0;
        this.b = 0;
        this.c = 0L;
        this.d = 0L;
        this.e = 0L;
        this.f = 0L;
        this.g = 0;
        this.h = 0;
        this.i = 0;
    }
}
