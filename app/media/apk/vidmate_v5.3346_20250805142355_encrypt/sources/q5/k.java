package q5;

import java.io.EOFException;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.logging.Logger;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
/* compiled from: GzipSource.java */
/* loaded from: classes.dex */
public final class k implements w {

    /* renamed from: b  reason: collision with root package name */
    public final r f4148b;

    /* renamed from: c  reason: collision with root package name */
    public final Inflater f4149c;

    /* renamed from: d  reason: collision with root package name */
    public final l f4150d;

    /* renamed from: a  reason: collision with root package name */
    public int f4147a = 0;
    public final CRC32 e = new CRC32();

    public k(w wVar) {
        if (wVar != null) {
            Inflater inflater = new Inflater(true);
            this.f4149c = inflater;
            Logger logger = p.f4160a;
            r rVar = new r(wVar);
            this.f4148b = rVar;
            this.f4150d = new l(rVar, inflater);
            return;
        }
        throw new IllegalArgumentException("source == null");
    }

    public static void a(String str, int i6, int i7) {
        if (i7 == i6) {
            return;
        }
        throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", str, Integer.valueOf(i7), Integer.valueOf(i6)));
    }

    @Override // q5.w
    public final x c() {
        return this.f4148b.c();
    }

    @Override // q5.w, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f4150d.close();
    }

    public final void m(d dVar, long j6, long j7) {
        int i6;
        s sVar = dVar.f4139a;
        while (true) {
            int i7 = sVar.f4169c;
            int i8 = sVar.f4168b;
            if (j6 < i7 - i8) {
                break;
            }
            j6 -= i7 - i8;
            sVar = sVar.f4171f;
        }
        while (j7 > 0) {
            int min = (int) Math.min(sVar.f4169c - i6, j7);
            this.e.update(sVar.f4167a, (int) (sVar.f4168b + j6), min);
            j7 -= min;
            sVar = sVar.f4171f;
            j6 = 0;
        }
    }

    @Override // q5.w
    public final long p(d dVar, long j6) {
        boolean z5;
        long j7;
        int i6 = (j6 > 0L ? 1 : (j6 == 0L ? 0 : -1));
        if (i6 >= 0) {
            if (i6 == 0) {
                return 0L;
            }
            if (this.f4147a == 0) {
                this.f4148b.y(10L);
                byte F = this.f4148b.f4164a.F(3L);
                if (((F >> 1) & 1) == 1) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5) {
                    m(this.f4148b.f4164a, 0L, 10L);
                }
                a("ID1ID2", 8075, this.f4148b.readShort());
                this.f4148b.skip(8L);
                if (((F >> 2) & 1) == 1) {
                    this.f4148b.y(2L);
                    if (z5) {
                        m(this.f4148b.f4164a, 0L, 2L);
                    }
                    short readShort = this.f4148b.f4164a.readShort();
                    Charset charset = y.f4181a;
                    int i7 = readShort & 65535;
                    long j8 = (short) (((i7 & 255) << 8) | ((i7 & 65280) >>> 8));
                    this.f4148b.y(j8);
                    if (z5) {
                        j7 = j8;
                        m(this.f4148b.f4164a, 0L, j8);
                    } else {
                        j7 = j8;
                    }
                    this.f4148b.skip(j7);
                }
                if (((F >> 3) & 1) == 1) {
                    long a6 = this.f4148b.a((byte) 0, 0L, Long.MAX_VALUE);
                    if (a6 != -1) {
                        if (z5) {
                            m(this.f4148b.f4164a, 0L, a6 + 1);
                        }
                        this.f4148b.skip(a6 + 1);
                    } else {
                        throw new EOFException();
                    }
                }
                if (((F >> 4) & 1) == 1) {
                    long a7 = this.f4148b.a((byte) 0, 0L, Long.MAX_VALUE);
                    if (a7 != -1) {
                        if (z5) {
                            m(this.f4148b.f4164a, 0L, a7 + 1);
                        }
                        this.f4148b.skip(a7 + 1);
                    } else {
                        throw new EOFException();
                    }
                }
                if (z5) {
                    r rVar = this.f4148b;
                    rVar.y(2L);
                    short readShort2 = rVar.f4164a.readShort();
                    Charset charset2 = y.f4181a;
                    int i8 = readShort2 & 65535;
                    a("FHCRC", (short) (((i8 & 255) << 8) | ((i8 & 65280) >>> 8)), (short) this.e.getValue());
                    this.e.reset();
                }
                this.f4147a = 1;
            }
            if (this.f4147a == 1) {
                long j9 = dVar.f4140b;
                long p2 = this.f4150d.p(dVar, j6);
                if (p2 != -1) {
                    m(dVar, j9, p2);
                    return p2;
                }
                this.f4147a = 2;
            }
            if (this.f4147a == 2) {
                r rVar2 = this.f4148b;
                rVar2.y(4L);
                int readInt = rVar2.f4164a.readInt();
                Charset charset3 = y.f4181a;
                a("CRC", ((readInt & 255) << 24) | ((readInt & (-16777216)) >>> 24) | ((readInt & 16711680) >>> 8) | ((readInt & 65280) << 8), (int) this.e.getValue());
                r rVar3 = this.f4148b;
                rVar3.y(4L);
                int readInt2 = rVar3.f4164a.readInt();
                a("ISIZE", ((readInt2 & 255) << 24) | ((readInt2 & (-16777216)) >>> 24) | ((readInt2 & 16711680) >>> 8) | ((readInt2 & 65280) << 8), (int) this.f4149c.getBytesWritten());
                this.f4147a = 3;
                if (!this.f4148b.n()) {
                    throw new IOException("gzip finished without exhausting source");
                }
            }
            return -1L;
        }
        throw new IllegalArgumentException(k3.e.d("byteCount < 0: ", j6));
    }
}
