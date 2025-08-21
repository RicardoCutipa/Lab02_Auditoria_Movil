package o;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.mkv.EbmlProcessor;
import java.util.ArrayDeque;
/* loaded from: classes2.dex */
public final class tf1 implements o02 {
    public final byte[] a = new byte[8];
    public final ArrayDeque b = new ArrayDeque();
    public final bk8 c = new bk8();
    public EbmlProcessor d;
    public int e;
    public int f;
    public long g;

    /* loaded from: classes2.dex */
    public static final class b {
        public final int a;
        public final long b;

        public b(int i, long j) {
            this.a = i;
            this.b = j;
        }
    }

    @Override // o.o02
    public boolean a(mb2 mb2Var) {
        ju.e(this.d);
        while (true) {
            if (!this.b.isEmpty() && mb2Var.getPosition() >= ((b) this.b.peek()).b) {
                this.d.endMasterElement(((b) this.b.pop()).a);
                return true;
            }
            if (this.e == 0) {
                long d = this.c.d(mb2Var, true, false, 4);
                if (d == -2) {
                    d = c(mb2Var);
                }
                if (d == -1) {
                    return false;
                }
                this.f = (int) d;
                this.e = 1;
            }
            if (this.e == 1) {
                this.g = this.c.d(mb2Var, false, true, 8);
                this.e = 2;
            }
            int elementType = this.d.getElementType(this.f);
            if (elementType != 0) {
                if (elementType != 1) {
                    if (elementType != 2) {
                        if (elementType != 3) {
                            if (elementType != 4) {
                                if (elementType == 5) {
                                    long j = this.g;
                                    if (j != 4 && j != 8) {
                                        throw new ParserException("Invalid float size: " + this.g);
                                    }
                                    this.d.floatElement(this.f, d(mb2Var, (int) j));
                                    this.e = 0;
                                    return true;
                                }
                                throw new ParserException("Invalid element type " + elementType);
                            }
                            this.d.a(this.f, (int) this.g, mb2Var);
                            this.e = 0;
                            return true;
                        }
                        long j2 = this.g;
                        if (j2 <= 2147483647L) {
                            this.d.stringElement(this.f, f(mb2Var, (int) j2));
                            this.e = 0;
                            return true;
                        }
                        throw new ParserException("String element size: " + this.g);
                    }
                    long j3 = this.g;
                    if (j3 <= 8) {
                        this.d.integerElement(this.f, e(mb2Var, (int) j3));
                        this.e = 0;
                        return true;
                    }
                    throw new ParserException("Invalid integer size: " + this.g);
                }
                long position = mb2Var.getPosition();
                this.b.push(new b(this.f, this.g + position));
                this.d.startMasterElement(this.f, position, this.g);
                this.e = 0;
                return true;
            }
            mb2Var.skipFully((int) this.g);
            this.e = 0;
        }
    }

    @Override // o.o02
    public void b(EbmlProcessor ebmlProcessor) {
        this.d = ebmlProcessor;
    }

    public final long c(mb2 mb2Var) {
        mb2Var.resetPeekPosition();
        while (true) {
            mb2Var.peekFully(this.a, 0, 4);
            int c = bk8.c(this.a[0]);
            if (c != -1 && c <= 4) {
                int a2 = (int) bk8.a(this.a, c, false);
                if (this.d.isLevel1Element(a2)) {
                    mb2Var.skipFully(c);
                    return a2;
                }
            }
            mb2Var.skipFully(1);
        }
    }

    public final double d(mb2 mb2Var, int i) {
        long e = e(mb2Var, i);
        if (i == 4) {
            return Float.intBitsToFloat((int) e);
        }
        return Double.longBitsToDouble(e);
    }

    public final long e(mb2 mb2Var, int i) {
        mb2Var.readFully(this.a, 0, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | (this.a[i2] & 255);
        }
        return j;
    }

    public final String f(mb2 mb2Var, int i) {
        if (i == 0) {
            return "";
        }
        byte[] bArr = new byte[i];
        mb2Var.readFully(bArr, 0, i);
        while (i > 0 && bArr[i - 1] == 0) {
            i--;
        }
        return new String(bArr, 0, i);
    }

    @Override // o.o02
    public void reset() {
        this.e = 0;
        this.b.clear();
        this.c.e();
    }
}
