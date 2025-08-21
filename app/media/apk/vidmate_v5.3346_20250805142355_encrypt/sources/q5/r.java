package q5;

import java.io.EOFException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
/* compiled from: RealBufferedSource.java */
/* loaded from: classes.dex */
public final class r implements f {

    /* renamed from: a  reason: collision with root package name */
    public final d f4164a = new d();

    /* renamed from: b  reason: collision with root package name */
    public final w f4165b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f4166c;

    public r(w wVar) {
        if (wVar != null) {
            this.f4165b = wVar;
            return;
        }
        throw new NullPointerException("source == null");
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0032, code lost:
        if (r1 == 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0049, code lost:
        throw new java.lang.NumberFormatException(java.lang.String.format("Expected leading [0-9a-fA-F] character but was %#x", java.lang.Byte.valueOf(r3)));
     */
    @Override // q5.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long C() {
        /*
            r6 = this;
            r0 = 1
            r6.y(r0)
            r0 = 0
            r1 = 0
        L7:
            int r2 = r1 + 1
            long r3 = (long) r2
            boolean r3 = r6.u(r3)
            if (r3 == 0) goto L4a
            q5.d r3 = r6.f4164a
            long r4 = (long) r1
            byte r3 = r3.F(r4)
            r4 = 48
            if (r3 < r4) goto L1f
            r4 = 57
            if (r3 <= r4) goto L30
        L1f:
            r4 = 97
            if (r3 < r4) goto L27
            r4 = 102(0x66, float:1.43E-43)
            if (r3 <= r4) goto L30
        L27:
            r4 = 65
            if (r3 < r4) goto L32
            r4 = 70
            if (r3 <= r4) goto L30
            goto L32
        L30:
            r1 = r2
            goto L7
        L32:
            if (r1 == 0) goto L35
            goto L4a
        L35:
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            r2 = 1
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.Byte r3 = java.lang.Byte.valueOf(r3)
            r2[r0] = r3
            java.lang.String r0 = "Expected leading [0-9a-fA-F] character but was %#x"
            java.lang.String r0 = java.lang.String.format(r0, r2)
            r1.<init>(r0)
            throw r1
        L4a:
            q5.d r0 = r6.f4164a
            long r0 = r0.C()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: q5.r.C():long");
    }

    @Override // q5.f
    public final boolean D(g gVar) {
        byte[] bArr = gVar.f4142a;
        int length = bArr.length;
        if (!this.f4166c) {
            if (length < 0 || bArr.length - 0 < length) {
                return false;
            }
            for (int i6 = 0; i6 < length; i6++) {
                long j6 = i6 + 0;
                if (!u(1 + j6)) {
                    return false;
                }
                if (this.f4164a.F(j6) != gVar.f4142a[0 + i6]) {
                    return false;
                }
            }
            return true;
        }
        throw new IllegalStateException("closed");
    }

    @Override // q5.f
    public final String E(Charset charset) {
        if (charset != null) {
            this.f4164a.g(this.f4165b);
            return this.f4164a.E(charset);
        }
        throw new IllegalArgumentException("charset == null");
    }

    public final long a(byte b6, long j6, long j7) {
        if (!this.f4166c) {
            long j8 = 0;
            if (j7 >= 0) {
                while (j8 < j7) {
                    long G = this.f4164a.G(b6, j8, j7);
                    if (G != -1) {
                        return G;
                    }
                    d dVar = this.f4164a;
                    long j9 = dVar.f4140b;
                    if (j9 >= j7 || this.f4165b.p(dVar, 8192L) == -1) {
                        break;
                    }
                    j8 = Math.max(j8, j9);
                }
                return -1L;
            }
            throw new IllegalArgumentException(String.format("fromIndex=%s toIndex=%s", 0L, Long.valueOf(j7)));
        }
        throw new IllegalStateException("closed");
    }

    @Override // q5.f, q5.e
    public final d b() {
        return this.f4164a;
    }

    @Override // q5.w
    public final x c() {
        return this.f4165b.c();
    }

    @Override // q5.w, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f4166c) {
            return;
        }
        this.f4166c = true;
        this.f4165b.close();
        this.f4164a.m();
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f4166c;
    }

    @Override // q5.f
    public final g k(long j6) {
        y(j6);
        return this.f4164a.k(j6);
    }

    @Override // q5.f
    public final String l() {
        return s(Long.MAX_VALUE);
    }

    public final void m(byte[] bArr) {
        int i6 = 0;
        try {
            y(bArr.length);
            d dVar = this.f4164a;
            dVar.getClass();
            while (i6 < bArr.length) {
                int read = dVar.read(bArr, i6, bArr.length - i6);
                if (read != -1) {
                    i6 += read;
                } else {
                    throw new EOFException();
                }
            }
        } catch (EOFException e) {
            while (true) {
                d dVar2 = this.f4164a;
                long j6 = dVar2.f4140b;
                if (j6 > 0) {
                    int read2 = dVar2.read(bArr, i6, (int) j6);
                    if (read2 != -1) {
                        i6 += read2;
                    } else {
                        throw new AssertionError();
                    }
                } else {
                    throw e;
                }
            }
        }
    }

    @Override // q5.f
    public final boolean n() {
        if (!this.f4166c) {
            if (this.f4164a.n() && this.f4165b.p(this.f4164a, 8192L) == -1) {
                return true;
            }
            return false;
        }
        throw new IllegalStateException("closed");
    }

    @Override // q5.w
    public final long p(d dVar, long j6) {
        if (dVar != null) {
            if (j6 >= 0) {
                if (!this.f4166c) {
                    d dVar2 = this.f4164a;
                    if (dVar2.f4140b == 0 && this.f4165b.p(dVar2, 8192L) == -1) {
                        return -1L;
                    }
                    return this.f4164a.p(dVar, Math.min(j6, this.f4164a.f4140b));
                }
                throw new IllegalStateException("closed");
            }
            throw new IllegalArgumentException(k3.e.d("byteCount < 0: ", j6));
        }
        throw new IllegalArgumentException("sink == null");
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        d dVar = this.f4164a;
        if (dVar.f4140b == 0 && this.f4165b.p(dVar, 8192L) == -1) {
            return -1;
        }
        return this.f4164a.read(byteBuffer);
    }

    @Override // q5.f
    public final byte readByte() {
        y(1L);
        return this.f4164a.readByte();
    }

    @Override // q5.f
    public final int readInt() {
        y(4L);
        return this.f4164a.readInt();
    }

    @Override // q5.f
    public final short readShort() {
        y(2L);
        return this.f4164a.readShort();
    }

    @Override // q5.f
    public final String s(long j6) {
        long j7;
        if (j6 >= 0) {
            if (j6 == Long.MAX_VALUE) {
                j7 = Long.MAX_VALUE;
            } else {
                j7 = j6 + 1;
            }
            long a6 = a((byte) 10, 0L, j7);
            if (a6 != -1) {
                return this.f4164a.K(a6);
            }
            if (j7 < Long.MAX_VALUE && u(j7) && this.f4164a.F(j7 - 1) == 13 && u(1 + j7) && this.f4164a.F(j7) == 10) {
                return this.f4164a.K(j7);
            }
            d dVar = new d();
            d dVar2 = this.f4164a;
            dVar2.u(dVar, 0L, Math.min(32L, dVar2.f4140b));
            StringBuilder c6 = c.b.c("\\n not found: limit=");
            c6.append(Math.min(this.f4164a.f4140b, j6));
            c6.append(" content=");
            try {
                c6.append(new g(dVar.H(dVar.f4140b)).k());
                c6.append((char) 8230);
                throw new EOFException(c6.toString());
            } catch (EOFException e) {
                throw new AssertionError(e);
            }
        }
        throw new IllegalArgumentException(k3.e.d("limit < 0: ", j6));
    }

    @Override // q5.f
    public final void skip(long j6) {
        if (!this.f4166c) {
            while (j6 > 0) {
                d dVar = this.f4164a;
                if (dVar.f4140b == 0 && this.f4165b.p(dVar, 8192L) == -1) {
                    throw new EOFException();
                }
                long min = Math.min(j6, this.f4164a.f4140b);
                this.f4164a.skip(min);
                j6 -= min;
            }
            return;
        }
        throw new IllegalStateException("closed");
    }

    public final String toString() {
        StringBuilder c6 = c.b.c("buffer(");
        c6.append(this.f4165b);
        c6.append(")");
        return c6.toString();
    }

    public final boolean u(long j6) {
        d dVar;
        if (j6 >= 0) {
            if (!this.f4166c) {
                do {
                    dVar = this.f4164a;
                    if (dVar.f4140b >= j6) {
                        return true;
                    }
                } while (this.f4165b.p(dVar, 8192L) != -1);
                return false;
            }
            throw new IllegalStateException("closed");
        }
        throw new IllegalArgumentException(k3.e.d("byteCount < 0: ", j6));
    }

    @Override // q5.f
    public final void y(long j6) {
        if (u(j6)) {
            return;
        }
        throw new EOFException();
    }
}
