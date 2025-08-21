package o;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import io.intercom.android.sdk.metrics.MetricTracker;
import java.io.Closeable;
import java.io.IOException;
import java.util.Random;
import o.qd0;
import okio.ByteString;
/* loaded from: classes5.dex */
public final class cz8 implements Closeable {
    public final boolean a;
    public final td0 b;
    public final Random c;
    public final boolean d;
    public final boolean e;
    public final long f;
    public final qd0 g;
    public final qd0 h;
    public boolean i;
    public er4 j;
    public final byte[] k;
    public final qd0.c l;

    public cz8(boolean z, td0 td0Var, Random random, boolean z2, boolean z3, long j) {
        byte[] bArr;
        cr3.f(td0Var, "sink");
        cr3.f(random, "random");
        this.a = z;
        this.b = td0Var;
        this.c = random;
        this.d = z2;
        this.e = z3;
        this.f = j;
        this.g = new qd0();
        this.h = td0Var.A();
        if (z) {
            bArr = new byte[4];
        } else {
            bArr = null;
        }
        this.k = bArr;
        this.l = z ? new qd0.c() : null;
    }

    public final void a(int i, ByteString byteString) {
        ByteString byteString2 = ByteString.EMPTY;
        if (i != 0 || byteString != null) {
            if (i != 0) {
                az8.a.c(i);
            }
            qd0 qd0Var = new qd0();
            qd0Var.writeShort(i);
            if (byteString != null) {
                qd0Var.p0(byteString);
            }
            byteString2 = qd0Var.readByteString();
        }
        try {
            b(8, byteString2);
        } finally {
            this.i = true;
        }
    }

    public final void b(int i, ByteString byteString) {
        if (!this.i) {
            int size = byteString.size();
            if (size <= 125) {
                this.h.writeByte(i | 128);
                if (this.a) {
                    this.h.writeByte(size | 128);
                    Random random = this.c;
                    byte[] bArr = this.k;
                    cr3.c(bArr);
                    random.nextBytes(bArr);
                    this.h.write(this.k);
                    if (size > 0) {
                        long x = this.h.x();
                        this.h.p0(byteString);
                        qd0 qd0Var = this.h;
                        qd0.c cVar = this.l;
                        cr3.c(cVar);
                        qd0Var.u(cVar);
                        this.l.d(x);
                        az8.a.b(this.l, this.k);
                        this.l.close();
                    }
                } else {
                    this.h.writeByte(size);
                    this.h.p0(byteString);
                }
                this.b.flush();
                return;
            }
            throw new IllegalArgumentException("Payload size must be less than or equal to 125".toString());
        }
        throw new IOException(MetricTracker.Action.CLOSED);
    }

    public final void c(int i, ByteString byteString) {
        int i2;
        cr3.f(byteString, "data");
        if (!this.i) {
            this.g.p0(byteString);
            int i3 = i | 128;
            if (this.d && byteString.size() >= this.f) {
                er4 er4Var = this.j;
                if (er4Var == null) {
                    er4Var = new er4(this.e);
                    this.j = er4Var;
                }
                er4Var.a(this.g);
                i3 = i | PsExtractor.AUDIO_STREAM;
            }
            long x = this.g.x();
            this.h.writeByte(i3);
            if (this.a) {
                i2 = 128;
            } else {
                i2 = 0;
            }
            if (x <= 125) {
                this.h.writeByte(i2 | ((int) x));
            } else if (x <= 65535) {
                this.h.writeByte(i2 | 126);
                this.h.writeShort((int) x);
            } else {
                this.h.writeByte(i2 | 127);
                this.h.r0(x);
            }
            if (this.a) {
                Random random = this.c;
                byte[] bArr = this.k;
                cr3.c(bArr);
                random.nextBytes(bArr);
                this.h.write(this.k);
                if (x > 0) {
                    qd0 qd0Var = this.g;
                    qd0.c cVar = this.l;
                    cr3.c(cVar);
                    qd0Var.u(cVar);
                    this.l.d(0L);
                    az8.a.b(this.l, this.k);
                    this.l.close();
                }
            }
            this.h.s(this.g, x);
            this.b.emit();
            return;
        }
        throw new IOException(MetricTracker.Action.CLOSED);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        er4 er4Var = this.j;
        if (er4Var != null) {
            er4Var.close();
        }
    }

    public final void d(ByteString byteString) {
        cr3.f(byteString, "payload");
        b(9, byteString);
    }

    public final void f(ByteString byteString) {
        cr3.f(byteString, "payload");
        b(10, byteString);
    }
}
