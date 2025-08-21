package m5;

import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.logging.Level;
import java.util.logging.Logger;
import m5.c;
/* compiled from: Http2Writer.java */
/* loaded from: classes.dex */
public final class q implements Closeable {

    /* renamed from: g  reason: collision with root package name */
    public static final Logger f2637g = Logger.getLogger(d.class.getName());

    /* renamed from: a  reason: collision with root package name */
    public final q5.e f2638a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f2639b;

    /* renamed from: c  reason: collision with root package name */
    public final q5.d f2640c;

    /* renamed from: d  reason: collision with root package name */
    public int f2641d;
    public boolean e;

    /* renamed from: f  reason: collision with root package name */
    public final c.b f2642f;

    public q(q5.e eVar, boolean z5) {
        this.f2638a = eVar;
        this.f2639b = z5;
        q5.d dVar = new q5.d();
        this.f2640c = dVar;
        this.f2642f = new c.b(dVar);
        this.f2641d = 16384;
    }

    public final synchronized void F(int i6, int i7, byte[] bArr) {
        if (!this.e) {
            if (k3.e.b(i7) != -1) {
                u(0, bArr.length + 8, (byte) 7, (byte) 0);
                this.f2638a.writeInt(i6);
                this.f2638a.writeInt(k3.e.b(i7));
                if (bArr.length > 0) {
                    this.f2638a.write(bArr);
                }
                this.f2638a.flush();
            } else {
                q5.g gVar = d.f2542a;
                throw new IllegalArgumentException(h5.c.k("errorCode.httpCode == -1", new Object[0]));
            }
        } else {
            throw new IOException("closed");
        }
    }

    public final void G(int i6, ArrayList arrayList, boolean z5) {
        byte b6;
        if (!this.e) {
            this.f2642f.d(arrayList);
            long j6 = this.f2640c.f4140b;
            int min = (int) Math.min(this.f2641d, j6);
            long j7 = min;
            int i7 = (j6 > j7 ? 1 : (j6 == j7 ? 0 : -1));
            if (i7 == 0) {
                b6 = 4;
            } else {
                b6 = 0;
            }
            if (z5) {
                b6 = (byte) (b6 | 1);
            }
            u(i6, min, (byte) 1, b6);
            this.f2638a.d(this.f2640c, j7);
            if (i7 > 0) {
                K(i6, j6 - j7);
                return;
            }
            return;
        }
        throw new IOException("closed");
    }

    public final synchronized void H(int i6, int i7, boolean z5) {
        byte b6;
        if (!this.e) {
            if (z5) {
                b6 = 1;
            } else {
                b6 = 0;
            }
            u(0, 8, (byte) 6, b6);
            this.f2638a.writeInt(i6);
            this.f2638a.writeInt(i7);
            this.f2638a.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void I(int i6, int i7) {
        if (!this.e) {
            if (k3.e.b(i7) != -1) {
                u(i6, 4, (byte) 3, (byte) 0);
                this.f2638a.writeInt(k3.e.b(i7));
                this.f2638a.flush();
            } else {
                throw new IllegalArgumentException();
            }
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void J(int i6, long j6) {
        if (!this.e) {
            if (j6 != 0 && j6 <= 2147483647L) {
                u(i6, 4, (byte) 8, (byte) 0);
                this.f2638a.writeInt((int) j6);
                this.f2638a.flush();
            } else {
                Object[] objArr = {Long.valueOf(j6)};
                q5.g gVar = d.f2542a;
                throw new IllegalArgumentException(h5.c.k("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", objArr));
            }
        } else {
            throw new IOException("closed");
        }
    }

    public final void K(int i6, long j6) {
        byte b6;
        while (j6 > 0) {
            int min = (int) Math.min(this.f2641d, j6);
            long j7 = min;
            j6 -= j7;
            if (j6 == 0) {
                b6 = 4;
            } else {
                b6 = 0;
            }
            u(i6, min, (byte) 9, b6);
            this.f2638a.d(this.f2640c, j7);
        }
    }

    public final synchronized void a(t tVar) {
        int i6;
        int i7;
        if (!this.e) {
            int i8 = this.f2641d;
            int i9 = tVar.f2651a;
            if ((i9 & 32) != 0) {
                i8 = tVar.f2652b[5];
            }
            this.f2641d = i8;
            if ((i9 & 2) != 0) {
                i6 = tVar.f2652b[1];
            } else {
                i6 = -1;
            }
            if (i6 != -1) {
                c.b bVar = this.f2642f;
                if ((i9 & 2) != 0) {
                    i7 = tVar.f2652b[1];
                } else {
                    i7 = -1;
                }
                bVar.getClass();
                int min = Math.min(i7, 16384);
                int i10 = bVar.f2538d;
                if (i10 != min) {
                    if (min < i10) {
                        bVar.f2536b = Math.min(bVar.f2536b, min);
                    }
                    bVar.f2537c = true;
                    bVar.f2538d = min;
                    int i11 = bVar.f2541h;
                    if (min < i11) {
                        if (min == 0) {
                            Arrays.fill(bVar.e, (Object) null);
                            bVar.f2539f = bVar.e.length - 1;
                            bVar.f2540g = 0;
                            bVar.f2541h = 0;
                        } else {
                            bVar.a(i11 - min);
                        }
                    }
                }
            }
            u(0, 0, (byte) 4, (byte) 1);
            this.f2638a.flush();
        } else {
            throw new IOException("closed");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.e = true;
        this.f2638a.close();
    }

    public final synchronized void m(boolean z5, int i6, q5.d dVar, int i7) {
        byte b6;
        if (!this.e) {
            if (z5) {
                b6 = (byte) 1;
            } else {
                b6 = 0;
            }
            u(i6, i7, (byte) 0, b6);
            if (i7 > 0) {
                this.f2638a.d(dVar, i7);
            }
        } else {
            throw new IOException("closed");
        }
    }

    public final void u(int i6, int i7, byte b6, byte b7) {
        Logger logger = f2637g;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(d.a(false, i6, i7, b6, b7));
        }
        int i8 = this.f2641d;
        if (i7 <= i8) {
            if ((Integer.MIN_VALUE & i6) == 0) {
                q5.e eVar = this.f2638a;
                eVar.writeByte((i7 >>> 16) & 255);
                eVar.writeByte((i7 >>> 8) & 255);
                eVar.writeByte(i7 & 255);
                this.f2638a.writeByte(b6 & 255);
                this.f2638a.writeByte(b7 & 255);
                this.f2638a.writeInt(i6 & Integer.MAX_VALUE);
                return;
            }
            Object[] objArr = {Integer.valueOf(i6)};
            q5.g gVar = d.f2542a;
            throw new IllegalArgumentException(h5.c.k("reserved bit set: %s", objArr));
        }
        Object[] objArr2 = {Integer.valueOf(i8), Integer.valueOf(i7)};
        q5.g gVar2 = d.f2542a;
        throw new IllegalArgumentException(h5.c.k("FRAME_SIZE_ERROR length > %d: %d", objArr2));
    }
}
