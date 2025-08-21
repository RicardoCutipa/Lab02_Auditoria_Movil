package o;

import io.intercom.android.sdk.metrics.MetricTracker;
import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import o.qd0;
import okio.ByteString;
/* loaded from: classes5.dex */
public final class bz8 implements Closeable {
    public final boolean a;
    public final ud0 b;
    public final a c;
    public final boolean d;
    public final boolean e;
    public boolean f;
    public int g;
    public long h;
    public boolean i;
    public boolean j;
    public boolean k;
    public final qd0 l;
    public final qd0 m;
    public hr4 n;

    /* renamed from: o  reason: collision with root package name */
    public final byte[] f538o;
    public final qd0.c p;

    /* loaded from: classes5.dex */
    public interface a {
        void a(ByteString byteString);

        void b(ByteString byteString);

        void c(ByteString byteString);

        void onReadClose(int i, String str);

        void onReadMessage(String str);
    }

    public bz8(boolean z, ud0 ud0Var, a aVar, boolean z2, boolean z3) {
        byte[] bArr;
        cr3.f(ud0Var, "source");
        cr3.f(aVar, "frameCallback");
        this.a = z;
        this.b = ud0Var;
        this.c = aVar;
        this.d = z2;
        this.e = z3;
        this.l = new qd0();
        this.m = new qd0();
        if (z) {
            bArr = null;
        } else {
            bArr = new byte[4];
        }
        this.f538o = bArr;
        this.p = z ? null : new qd0.c();
    }

    public final void a() {
        c();
        if (this.j) {
            b();
        } else {
            f();
        }
    }

    public final void b() {
        short s;
        String str;
        long j = this.h;
        if (j > 0) {
            this.b.h(this.l, j);
            if (!this.a) {
                qd0 qd0Var = this.l;
                qd0.c cVar = this.p;
                cr3.c(cVar);
                qd0Var.u(cVar);
                this.p.d(0L);
                az8 az8Var = az8.a;
                qd0.c cVar2 = this.p;
                byte[] bArr = this.f538o;
                cr3.c(bArr);
                az8Var.b(cVar2, bArr);
                this.p.close();
            }
        }
        switch (this.g) {
            case 8:
                long x = this.l.x();
                if (x != 1) {
                    if (x != 0) {
                        s = this.l.readShort();
                        str = this.l.readUtf8();
                        String a2 = az8.a.a(s);
                        if (a2 != null) {
                            throw new ProtocolException(a2);
                        }
                    } else {
                        s = 1005;
                        str = "";
                    }
                    this.c.onReadClose(s, str);
                    this.f = true;
                    return;
                }
                throw new ProtocolException("Malformed close payload length of 1.");
            case 9:
                this.c.b(this.l.readByteString());
                return;
            case 10:
                this.c.c(this.l.readByteString());
                return;
            default:
                throw new ProtocolException(cr3.o("Unknown control opcode: ", si8.R(this.g)));
        }
    }

    public final void c() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        String str;
        if (!this.f) {
            long h = this.b.timeout().h();
            this.b.timeout().b();
            try {
                int d = si8.d(this.b.readByte(), 255);
                this.b.timeout().g(h, TimeUnit.NANOSECONDS);
                int i = d & 15;
                this.g = i;
                boolean z5 = false;
                if ((d & 128) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                this.i = z;
                if ((d & 8) != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.j = z2;
                if (z2 && !z) {
                    throw new ProtocolException("Control frames must be final.");
                }
                if ((d & 64) != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (i != 1 && i != 2) {
                    if (z3) {
                        throw new ProtocolException("Unexpected rsv1 flag");
                    }
                } else {
                    if (z3) {
                        if (this.d) {
                            z4 = true;
                        } else {
                            throw new ProtocolException("Unexpected rsv1 flag");
                        }
                    } else {
                        z4 = false;
                    }
                    this.k = z4;
                }
                if ((d & 32) == 0) {
                    if ((d & 16) == 0) {
                        int d2 = si8.d(this.b.readByte(), 255);
                        if ((d2 & 128) != 0) {
                            z5 = true;
                        }
                        if (z5 == this.a) {
                            if (this.a) {
                                str = "Server-sent frames must not be masked.";
                            } else {
                                str = "Client-sent frames must be masked.";
                            }
                            throw new ProtocolException(str);
                        }
                        long j = d2 & 127;
                        this.h = j;
                        if (j == 126) {
                            this.h = si8.e(this.b.readShort(), 65535);
                        } else if (j == 127) {
                            long readLong = this.b.readLong();
                            this.h = readLong;
                            if (readLong < 0) {
                                throw new ProtocolException("Frame length 0x" + si8.S(this.h) + " > 0x7FFFFFFFFFFFFFFF");
                            }
                        }
                        if (this.j && this.h > 125) {
                            throw new ProtocolException("Control frame must be less than 125B.");
                        }
                        if (z5) {
                            ud0 ud0Var = this.b;
                            byte[] bArr = this.f538o;
                            cr3.c(bArr);
                            ud0Var.readFully(bArr);
                            return;
                        }
                        return;
                    }
                    throw new ProtocolException("Unexpected rsv3 flag");
                }
                throw new ProtocolException("Unexpected rsv2 flag");
            } catch (Throwable th) {
                this.b.timeout().g(h, TimeUnit.NANOSECONDS);
                throw th;
            }
        }
        throw new IOException(MetricTracker.Action.CLOSED);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        hr4 hr4Var = this.n;
        if (hr4Var != null) {
            hr4Var.close();
        }
    }

    public final void d() {
        while (!this.f) {
            long j = this.h;
            if (j > 0) {
                this.b.h(this.m, j);
                if (!this.a) {
                    qd0 qd0Var = this.m;
                    qd0.c cVar = this.p;
                    cr3.c(cVar);
                    qd0Var.u(cVar);
                    this.p.d(this.m.x() - this.h);
                    az8 az8Var = az8.a;
                    qd0.c cVar2 = this.p;
                    byte[] bArr = this.f538o;
                    cr3.c(bArr);
                    az8Var.b(cVar2, bArr);
                    this.p.close();
                }
            }
            if (this.i) {
                return;
            }
            g();
            if (this.g != 0) {
                throw new ProtocolException(cr3.o("Expected continuation opcode. Got: ", si8.R(this.g)));
            }
        }
        throw new IOException(MetricTracker.Action.CLOSED);
    }

    public final void f() {
        int i = this.g;
        if (i != 1 && i != 2) {
            throw new ProtocolException(cr3.o("Unknown opcode: ", si8.R(i)));
        }
        d();
        if (this.k) {
            hr4 hr4Var = this.n;
            if (hr4Var == null) {
                hr4Var = new hr4(this.e);
                this.n = hr4Var;
            }
            hr4Var.a(this.m);
        }
        if (i == 1) {
            this.c.onReadMessage(this.m.readUtf8());
        } else {
            this.c.a(this.m.readByteString());
        }
    }

    public final void g() {
        while (!this.f) {
            c();
            if (this.j) {
                b();
            } else {
                return;
            }
        }
    }
}
