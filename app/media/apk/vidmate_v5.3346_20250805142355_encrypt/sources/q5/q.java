package q5;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
/* compiled from: RealBufferedSink.java */
/* loaded from: classes.dex */
public final class q implements e {

    /* renamed from: a  reason: collision with root package name */
    public final d f4161a = new d();

    /* renamed from: b  reason: collision with root package name */
    public final v f4162b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f4163c;

    public q(v vVar) {
        this.f4162b = vVar;
    }

    @Override // q5.e
    public final e A(long j6) {
        if (!this.f4163c) {
            this.f4161a.O(j6);
            q();
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // q5.e
    public final d b() {
        return this.f4161a;
    }

    @Override // q5.v
    public final x c() {
        return this.f4162b.c();
    }

    @Override // q5.v, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f4163c) {
            return;
        }
        Throwable th = null;
        try {
            d dVar = this.f4161a;
            long j6 = dVar.f4140b;
            if (j6 > 0) {
                this.f4162b.d(dVar, j6);
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            this.f4162b.close();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            }
        }
        this.f4163c = true;
        if (th == null) {
            return;
        }
        Charset charset = y.f4181a;
        throw th;
    }

    @Override // q5.v
    public final void d(d dVar, long j6) {
        if (!this.f4163c) {
            this.f4161a.d(dVar, j6);
            q();
            return;
        }
        throw new IllegalStateException("closed");
    }

    @Override // q5.e, q5.v, java.io.Flushable
    public final void flush() {
        if (!this.f4163c) {
            d dVar = this.f4161a;
            long j6 = dVar.f4140b;
            if (j6 > 0) {
                this.f4162b.d(dVar, j6);
            }
            this.f4162b.flush();
            return;
        }
        throw new IllegalStateException("closed");
    }

    @Override // q5.e
    public final long g(w wVar) {
        long j6 = 0;
        while (true) {
            long p2 = ((n) wVar).p(this.f4161a, 8192L);
            if (p2 != -1) {
                j6 += p2;
                q();
            } else {
                return j6;
            }
        }
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f4163c;
    }

    @Override // q5.e
    public final e j(long j6) {
        if (!this.f4163c) {
            this.f4161a.P(j6);
            q();
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // q5.e
    public final e q() {
        int i6;
        if (!this.f4163c) {
            d dVar = this.f4161a;
            long j6 = dVar.f4140b;
            if (j6 == 0) {
                j6 = 0;
            } else {
                s sVar = dVar.f4139a.f4172g;
                if (sVar.f4169c < 8192 && sVar.e) {
                    j6 -= i6 - sVar.f4168b;
                }
            }
            if (j6 > 0) {
                this.f4162b.d(dVar, j6);
            }
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // q5.e
    public final e r(g gVar) {
        if (!this.f4163c) {
            this.f4161a.M(gVar);
            q();
            return this;
        }
        throw new IllegalStateException("closed");
    }

    public final String toString() {
        StringBuilder c6 = c.b.c("buffer(");
        c6.append(this.f4162b);
        c6.append(")");
        return c6.toString();
    }

    @Override // q5.e
    public final e write(byte[] bArr) {
        if (!this.f4163c) {
            d dVar = this.f4161a;
            dVar.getClass();
            if (bArr != null) {
                dVar.m3write(bArr, 0, bArr.length);
                q();
                return this;
            }
            throw new IllegalArgumentException("source == null");
        }
        throw new IllegalStateException("closed");
    }

    @Override // q5.e
    public final e writeByte(int i6) {
        if (!this.f4163c) {
            this.f4161a.N(i6);
            q();
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // q5.e
    public final e writeInt(int i6) {
        if (!this.f4163c) {
            this.f4161a.Q(i6);
            q();
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // q5.e
    public final e writeShort(int i6) {
        if (!this.f4163c) {
            this.f4161a.R(i6);
            q();
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // q5.e
    public final e z(String str) {
        if (!this.f4163c) {
            d dVar = this.f4161a;
            dVar.getClass();
            dVar.S(str, 0, str.length());
            q();
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // q5.e
    public final e write(byte[] bArr, int i6, int i7) {
        if (!this.f4163c) {
            this.f4161a.m3write(bArr, i6, i7);
            q();
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        if (!this.f4163c) {
            int write = this.f4161a.write(byteBuffer);
            q();
            return write;
        }
        throw new IllegalStateException("closed");
    }
}
