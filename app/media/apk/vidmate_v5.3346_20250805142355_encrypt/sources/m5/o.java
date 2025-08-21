package m5;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import java.util.logging.Logger;
import m5.c;
import m5.g;
import m5.p;
import q5.w;
import q5.x;
/* compiled from: Http2Reader.java */
/* loaded from: classes.dex */
public final class o implements Closeable {
    public static final Logger e = Logger.getLogger(d.class.getName());

    /* renamed from: a  reason: collision with root package name */
    public final q5.f f2608a;

    /* renamed from: b  reason: collision with root package name */
    public final a f2609b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f2610c;

    /* renamed from: d  reason: collision with root package name */
    public final c.a f2611d;

    /* compiled from: Http2Reader.java */
    /* loaded from: classes.dex */
    public static final class a implements w {

        /* renamed from: a  reason: collision with root package name */
        public final q5.f f2612a;

        /* renamed from: b  reason: collision with root package name */
        public int f2613b;

        /* renamed from: c  reason: collision with root package name */
        public byte f2614c;

        /* renamed from: d  reason: collision with root package name */
        public int f2615d;
        public int e;

        /* renamed from: f  reason: collision with root package name */
        public short f2616f;

        public a(q5.f fVar) {
            this.f2612a = fVar;
        }

        @Override // q5.w
        public final x c() {
            return this.f2612a.c();
        }

        @Override // q5.w, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }

        @Override // q5.w
        public final long p(q5.d dVar, long j6) {
            int i6;
            int readInt;
            do {
                int i7 = this.e;
                if (i7 == 0) {
                    this.f2612a.skip(this.f2616f);
                    this.f2616f = (short) 0;
                    if ((this.f2614c & 4) != 0) {
                        return -1L;
                    }
                    i6 = this.f2615d;
                    q5.f fVar = this.f2612a;
                    int readByte = (fVar.readByte() & 255) | ((fVar.readByte() & 255) << 16) | ((fVar.readByte() & 255) << 8);
                    this.e = readByte;
                    this.f2613b = readByte;
                    byte readByte2 = (byte) (this.f2612a.readByte() & 255);
                    this.f2614c = (byte) (this.f2612a.readByte() & 255);
                    Logger logger = o.e;
                    if (logger.isLoggable(Level.FINE)) {
                        logger.fine(d.a(true, this.f2615d, this.f2613b, readByte2, this.f2614c));
                    }
                    readInt = this.f2612a.readInt() & Integer.MAX_VALUE;
                    this.f2615d = readInt;
                    if (readByte2 != 9) {
                        d.b("%s != TYPE_CONTINUATION", Byte.valueOf(readByte2));
                        throw null;
                    }
                } else {
                    long p2 = this.f2612a.p(dVar, Math.min(j6, i7));
                    if (p2 == -1) {
                        return -1L;
                    }
                    this.e = (int) (this.e - p2);
                    return p2;
                }
            } while (readInt == i6);
            d.b("TYPE_CONTINUATION streamId changed", new Object[0]);
            throw null;
        }
    }

    /* compiled from: Http2Reader.java */
    /* loaded from: classes.dex */
    public interface b {
    }

    public o(q5.f fVar, boolean z5) {
        this.f2608a = fVar;
        this.f2610c = z5;
        a aVar = new a(fVar);
        this.f2609b = aVar;
        this.f2611d = new c.a(aVar);
    }

    public static int a(int i6, byte b6, short s6) {
        if ((b6 & 8) != 0) {
            i6--;
        }
        if (s6 <= i6) {
            return (short) (i6 - s6);
        }
        d.b("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s6), Integer.valueOf(i6));
        throw null;
    }

    public final void F(b bVar, int i6, int i7) {
        int i8;
        p[] pVarArr;
        if (i6 >= 8) {
            if (i7 == 0) {
                int readInt = this.f2608a.readInt();
                int readInt2 = this.f2608a.readInt();
                int i9 = i6 - 8;
                int[] _values = k3.e._values();
                int length = _values.length;
                int i10 = 0;
                while (true) {
                    if (i10 < length) {
                        i8 = _values[i10];
                        if (k3.e.b(i8) == readInt2) {
                            break;
                        }
                        i10++;
                    } else {
                        i8 = 0;
                        break;
                    }
                }
                if (i8 != 0) {
                    q5.g gVar = q5.g.e;
                    if (i9 > 0) {
                        gVar = this.f2608a.k(i9);
                    }
                    g.e eVar = (g.e) bVar;
                    eVar.getClass();
                    gVar.o();
                    synchronized (g.this) {
                        pVarArr = (p[]) g.this.f2561c.values().toArray(new p[g.this.f2561c.size()]);
                        g.this.f2564g = true;
                    }
                    for (p pVar : pVarArr) {
                        if (pVar.f2619c > readInt && pVar.e()) {
                            synchronized (pVar) {
                                if (pVar.f2626k == 0) {
                                    pVar.f2626k = 5;
                                    pVar.notifyAll();
                                }
                            }
                            g.this.G(pVar.f2619c);
                        }
                    }
                    return;
                }
                d.b("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(readInt2));
                throw null;
            }
            d.b("TYPE_GOAWAY streamId != 0", new Object[0]);
            throw null;
        }
        d.b("TYPE_GOAWAY length < 8: %s", Integer.valueOf(i6));
        throw null;
    }

    public final ArrayList G(int i6, short s6, byte b6, int i7) {
        a aVar = this.f2609b;
        aVar.e = i6;
        aVar.f2613b = i6;
        aVar.f2616f = s6;
        aVar.f2614c = b6;
        aVar.f2615d = i7;
        c.a aVar2 = this.f2611d;
        while (!aVar2.f2529b.n()) {
            int readByte = aVar2.f2529b.readByte() & 255;
            if (readByte != 128) {
                boolean z5 = false;
                if ((readByte & 128) == 128) {
                    int e6 = aVar2.e(readByte, 127) - 1;
                    if (e6 >= 0 && e6 <= c.f2526a.length - 1) {
                        z5 = true;
                    }
                    if (z5) {
                        aVar2.f2528a.add(c.f2526a[e6]);
                    } else {
                        int length = aVar2.f2532f + 1 + (e6 - c.f2526a.length);
                        if (length >= 0) {
                            m5.b[] bVarArr = aVar2.e;
                            if (length < bVarArr.length) {
                                aVar2.f2528a.add(bVarArr[length]);
                            }
                        }
                        StringBuilder c6 = c.b.c("Header index too large ");
                        c6.append(e6 + 1);
                        throw new IOException(c6.toString());
                    }
                } else if (readByte == 64) {
                    q5.g d2 = aVar2.d();
                    c.a(d2);
                    aVar2.c(new m5.b(d2, aVar2.d()));
                } else if ((readByte & 64) == 64) {
                    aVar2.c(new m5.b(aVar2.b(aVar2.e(readByte, 63) - 1), aVar2.d()));
                } else if ((readByte & 32) == 32) {
                    int e7 = aVar2.e(readByte, 31);
                    aVar2.f2531d = e7;
                    if (e7 >= 0 && e7 <= aVar2.f2530c) {
                        int i8 = aVar2.f2534h;
                        if (e7 < i8) {
                            if (e7 == 0) {
                                Arrays.fill(aVar2.e, (Object) null);
                                aVar2.f2532f = aVar2.e.length - 1;
                                aVar2.f2533g = 0;
                                aVar2.f2534h = 0;
                            } else {
                                aVar2.a(i8 - e7);
                            }
                        }
                    } else {
                        StringBuilder c7 = c.b.c("Invalid dynamic table size update ");
                        c7.append(aVar2.f2531d);
                        throw new IOException(c7.toString());
                    }
                } else if (readByte != 16 && readByte != 0) {
                    aVar2.f2528a.add(new m5.b(aVar2.b(aVar2.e(readByte, 15) - 1), aVar2.d()));
                } else {
                    q5.g d6 = aVar2.d();
                    c.a(d6);
                    aVar2.f2528a.add(new m5.b(d6, aVar2.d()));
                }
            } else {
                throw new IOException("index == 0");
            }
        }
        c.a aVar3 = this.f2611d;
        aVar3.getClass();
        ArrayList arrayList = new ArrayList(aVar3.f2528a);
        aVar3.f2528a.clear();
        return arrayList;
    }

    public final void H(b bVar, int i6, byte b6, int i7) {
        boolean z5;
        if (i6 == 8) {
            if (i7 == 0) {
                int readInt = this.f2608a.readInt();
                int readInt2 = this.f2608a.readInt();
                if ((b6 & 1) != 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                g.e eVar = (g.e) bVar;
                eVar.getClass();
                if (z5) {
                    synchronized (g.this) {
                        g gVar = g.this;
                        gVar.f2568k = false;
                        gVar.notifyAll();
                    }
                    return;
                }
                try {
                    g gVar2 = g.this;
                    gVar2.f2565h.execute(new g.d(true, readInt, readInt2));
                    return;
                } catch (RejectedExecutionException unused) {
                    return;
                }
            }
            d.b("TYPE_PING streamId != 0", new Object[0]);
            throw null;
        }
        d.b("TYPE_PING length != 8: %s", Integer.valueOf(i6));
        throw null;
    }

    public final void I(b bVar, int i6, byte b6, int i7) {
        short s6;
        if (i7 != 0) {
            if ((b6 & 8) != 0) {
                s6 = (short) (this.f2608a.readByte() & 255);
            } else {
                s6 = 0;
            }
            int readInt = this.f2608a.readInt() & Integer.MAX_VALUE;
            ArrayList G = G(a(i6 - 4, b6, s6), s6, b6, i7);
            g gVar = g.this;
            synchronized (gVar) {
                if (gVar.f2577t.contains(Integer.valueOf(readInt))) {
                    gVar.K(readInt, 2);
                    return;
                }
                gVar.f2577t.add(Integer.valueOf(readInt));
                try {
                    gVar.F(new h(gVar, new Object[]{gVar.f2562d, Integer.valueOf(readInt)}, readInt, G));
                    return;
                } catch (RejectedExecutionException unused) {
                    return;
                }
            }
        }
        d.b("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
        throw null;
    }

    public final void J(b bVar, int i6, byte b6, int i7) {
        long j6;
        int i8;
        boolean z5;
        p[] pVarArr = null;
        if (i7 == 0) {
            if ((b6 & 1) != 0) {
                if (i6 == 0) {
                    bVar.getClass();
                    return;
                } else {
                    d.b("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
                    throw null;
                }
            } else if (i6 % 6 == 0) {
                t tVar = new t();
                for (int i9 = 0; i9 < i6; i9 += 6) {
                    int readShort = this.f2608a.readShort() & 65535;
                    int readInt = this.f2608a.readInt();
                    if (readShort != 2) {
                        if (readShort != 3) {
                            if (readShort != 4) {
                                if (readShort == 5 && (readInt < 16384 || readInt > 16777215)) {
                                    d.b("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(readInt));
                                    throw null;
                                }
                            } else {
                                readShort = 7;
                                if (readInt < 0) {
                                    d.b("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                                    throw null;
                                }
                            }
                        } else {
                            readShort = 4;
                        }
                    } else if (readInt != 0 && readInt != 1) {
                        d.b("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                        throw null;
                    }
                    tVar.b(readShort, readInt);
                }
                g.e eVar = (g.e) bVar;
                synchronized (g.this) {
                    int a6 = g.this.f2572o.a();
                    t tVar2 = g.this.f2572o;
                    tVar2.getClass();
                    for (int i10 = 0; i10 < 10; i10++) {
                        if (((1 << i10) & tVar.f2651a) != 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (z5) {
                            tVar2.b(i10, tVar.f2652b[i10]);
                        }
                    }
                    try {
                        g gVar = g.this;
                        gVar.f2565h.execute(new n(eVar, new Object[]{gVar.f2562d}, tVar));
                    } catch (RejectedExecutionException unused) {
                    }
                    int a7 = g.this.f2572o.a();
                    if (a7 != -1 && a7 != a6) {
                        j6 = a7 - a6;
                        g gVar2 = g.this;
                        if (!gVar2.f2573p) {
                            gVar2.f2573p = true;
                        }
                        if (!gVar2.f2561c.isEmpty()) {
                            pVarArr = (p[]) g.this.f2561c.values().toArray(new p[g.this.f2561c.size()]);
                        }
                    } else {
                        j6 = 0;
                    }
                    g.f2558u.execute(new m(eVar, g.this.f2562d));
                }
                if (pVarArr != null && j6 != 0) {
                    for (p pVar : pVarArr) {
                        synchronized (pVar) {
                            pVar.f2618b += j6;
                            if (i8 > 0) {
                                pVar.notifyAll();
                            }
                        }
                    }
                    return;
                }
                return;
            } else {
                d.b("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(i6));
                throw null;
            }
        }
        d.b("TYPE_SETTINGS streamId != 0", new Object[0]);
        throw null;
    }

    public final void K(b bVar, int i6, int i7) {
        if (i6 == 4) {
            long readInt = this.f2608a.readInt() & 2147483647L;
            int i8 = (readInt > 0L ? 1 : (readInt == 0L ? 0 : -1));
            if (i8 != 0) {
                g.e eVar = (g.e) bVar;
                if (i7 == 0) {
                    synchronized (g.this) {
                        g gVar = g.this;
                        gVar.f2570m += readInt;
                        gVar.notifyAll();
                    }
                    return;
                }
                p u5 = g.this.u(i7);
                if (u5 != null) {
                    synchronized (u5) {
                        u5.f2618b += readInt;
                        if (i8 > 0) {
                            u5.notifyAll();
                        }
                    }
                    return;
                }
                return;
            }
            d.b("windowSizeIncrement was 0", Long.valueOf(readInt));
            throw null;
        }
        d.b("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(i6));
        throw null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f2608a.close();
    }

    public final boolean m(boolean z5, b bVar) {
        boolean z6;
        boolean z7;
        short s6;
        boolean z8;
        boolean f6;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        short s7;
        boolean z13;
        boolean f7;
        boolean f8;
        int i6;
        boolean z14;
        try {
            this.f2608a.y(9L);
            q5.f fVar = this.f2608a;
            int readByte = (fVar.readByte() & 255) | ((fVar.readByte() & 255) << 16) | ((fVar.readByte() & 255) << 8);
            if (readByte >= 0 && readByte <= 16384) {
                byte readByte2 = (byte) (this.f2608a.readByte() & 255);
                if (z5 && readByte2 != 4) {
                    d.b("Expected a SETTINGS frame but was %s", Byte.valueOf(readByte2));
                    throw null;
                }
                byte readByte3 = (byte) (this.f2608a.readByte() & 255);
                int readInt = this.f2608a.readInt() & Integer.MAX_VALUE;
                Logger logger = e;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(d.a(true, readInt, readByte, readByte2, readByte3));
                }
                switch (readByte2) {
                    case 0:
                        if (readInt != 0) {
                            if ((readByte3 & 1) != 0) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if ((readByte3 & 32) != 0) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (!z7) {
                                if ((readByte3 & 8) != 0) {
                                    s6 = (short) (this.f2608a.readByte() & 255);
                                } else {
                                    s6 = 0;
                                }
                                int a6 = a(readByte, readByte3, s6);
                                q5.f fVar2 = this.f2608a;
                                g.e eVar = (g.e) bVar;
                                g.this.getClass();
                                if (readInt != 0 && (readInt & 1) == 0) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                if (z8) {
                                    g gVar = g.this;
                                    gVar.getClass();
                                    q5.d dVar = new q5.d();
                                    long j6 = a6;
                                    fVar2.y(j6);
                                    fVar2.p(dVar, j6);
                                    if (dVar.f4140b == j6) {
                                        gVar.F(new j(gVar, new Object[]{gVar.f2562d, Integer.valueOf(readInt)}, readInt, dVar, a6, z6));
                                    } else {
                                        throw new IOException(dVar.f4140b + " != " + a6);
                                    }
                                } else {
                                    p u5 = g.this.u(readInt);
                                    if (u5 == null) {
                                        g.this.K(readInt, 2);
                                        long j7 = a6;
                                        g.this.I(j7);
                                        fVar2.skip(j7);
                                    } else {
                                        p.b bVar2 = u5.f2622g;
                                        long j8 = a6;
                                        while (true) {
                                            if (j8 > 0) {
                                                synchronized (p.this) {
                                                    z9 = bVar2.e;
                                                    if (bVar2.f2632b.f4140b + j8 > bVar2.f2633c) {
                                                        z10 = true;
                                                    } else {
                                                        z10 = false;
                                                    }
                                                }
                                                if (z10) {
                                                    fVar2.skip(j8);
                                                    p pVar = p.this;
                                                    if (pVar.d(4)) {
                                                        pVar.f2620d.K(pVar.f2619c, 4);
                                                    }
                                                } else if (z9) {
                                                    fVar2.skip(j8);
                                                } else {
                                                    long p2 = fVar2.p(bVar2.f2631a, j8);
                                                    if (p2 != -1) {
                                                        j8 -= p2;
                                                        synchronized (p.this) {
                                                            q5.d dVar2 = bVar2.f2632b;
                                                            if (dVar2.f4140b == 0) {
                                                                z11 = true;
                                                            } else {
                                                                z11 = false;
                                                            }
                                                            dVar2.g(bVar2.f2631a);
                                                            if (z11) {
                                                                p.this.notifyAll();
                                                            }
                                                        }
                                                    } else {
                                                        throw new EOFException();
                                                    }
                                                }
                                            } else {
                                                bVar2.getClass();
                                            }
                                        }
                                        if (z6) {
                                            synchronized (u5) {
                                                u5.f2622g.e = true;
                                                f6 = u5.f();
                                                u5.notifyAll();
                                            }
                                            if (!f6) {
                                                u5.f2620d.G(u5.f2619c);
                                            }
                                        }
                                    }
                                }
                                this.f2608a.skip(s6);
                                break;
                            } else {
                                d.b("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
                                throw null;
                            }
                        } else {
                            d.b("PROTOCOL_ERROR: TYPE_DATA streamId == 0", new Object[0]);
                            throw null;
                        }
                        break;
                    case 1:
                        if (readInt != 0) {
                            if ((readByte3 & 1) != 0) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if ((readByte3 & 8) != 0) {
                                s7 = (short) (this.f2608a.readByte() & 255);
                            } else {
                                s7 = 0;
                            }
                            if ((readByte3 & 32) != 0) {
                                this.f2608a.readInt();
                                this.f2608a.readByte();
                                bVar.getClass();
                                readByte -= 5;
                            }
                            ArrayList G = G(a(readByte, readByte3, s7), s7, readByte3, readInt);
                            g.e eVar2 = (g.e) bVar;
                            g.this.getClass();
                            if (readInt != 0 && (readInt & 1) == 0) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            if (z13) {
                                g gVar2 = g.this;
                                gVar2.getClass();
                                try {
                                    gVar2.F(new i(gVar2, new Object[]{gVar2.f2562d, Integer.valueOf(readInt)}, readInt, G, z12));
                                    break;
                                } catch (RejectedExecutionException unused) {
                                    break;
                                }
                            } else {
                                synchronized (g.this) {
                                    try {
                                        p u6 = g.this.u(readInt);
                                        if (u6 == null) {
                                            g gVar3 = g.this;
                                            if (!gVar3.f2564g) {
                                                if (readInt > gVar3.e) {
                                                    if (readInt % 2 != gVar3.f2563f % 2) {
                                                        p pVar2 = new p(readInt, g.this, false, z12, h5.c.u(G));
                                                        g gVar4 = g.this;
                                                        gVar4.e = readInt;
                                                        gVar4.f2561c.put(Integer.valueOf(readInt), pVar2);
                                                        g.f2558u.execute(new l(eVar2, new Object[]{g.this.f2562d, Integer.valueOf(readInt)}, pVar2));
                                                    }
                                                }
                                            }
                                        } else {
                                            synchronized (u6) {
                                                u6.f2621f = true;
                                                u6.e.add(h5.c.u(G));
                                                f7 = u6.f();
                                                u6.notifyAll();
                                            }
                                            if (!f7) {
                                                u6.f2620d.G(u6.f2619c);
                                            }
                                            if (z12) {
                                                synchronized (u6) {
                                                    u6.f2622g.e = true;
                                                    f8 = u6.f();
                                                    u6.notifyAll();
                                                }
                                                if (!f8) {
                                                    u6.f2620d.G(u6.f2619c);
                                                }
                                            }
                                        }
                                    } finally {
                                    }
                                }
                                break;
                            }
                        } else {
                            d.b("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
                            throw null;
                        }
                    case 2:
                        if (readByte == 5) {
                            if (readInt != 0) {
                                this.f2608a.readInt();
                                this.f2608a.readByte();
                                bVar.getClass();
                                break;
                            } else {
                                d.b("TYPE_PRIORITY streamId == 0", new Object[0]);
                                throw null;
                            }
                        } else {
                            d.b("TYPE_PRIORITY length: %d != 5", Integer.valueOf(readByte));
                            throw null;
                        }
                    case 3:
                        if (readByte == 4) {
                            if (readInt != 0) {
                                int readInt2 = this.f2608a.readInt();
                                int[] _values = k3.e._values();
                                int length = _values.length;
                                int i7 = 0;
                                while (true) {
                                    if (i7 < length) {
                                        i6 = _values[i7];
                                        if (k3.e.b(i6) != readInt2) {
                                            i7++;
                                        }
                                    } else {
                                        i6 = 0;
                                    }
                                }
                                if (i6 != 0) {
                                    g.e eVar3 = (g.e) bVar;
                                    g.this.getClass();
                                    if (readInt != 0 && (readInt & 1) == 0) {
                                        z14 = true;
                                    } else {
                                        z14 = false;
                                    }
                                    if (z14) {
                                        g gVar5 = g.this;
                                        gVar5.F(new k(gVar5, new Object[]{gVar5.f2562d, Integer.valueOf(readInt)}, readInt, i6));
                                        break;
                                    } else {
                                        p G2 = g.this.G(readInt);
                                        if (G2 != null) {
                                            synchronized (G2) {
                                                if (G2.f2626k == 0) {
                                                    G2.f2626k = i6;
                                                    G2.notifyAll();
                                                }
                                                break;
                                            }
                                        }
                                    }
                                } else {
                                    d.b("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(readInt2));
                                    throw null;
                                }
                            } else {
                                d.b("TYPE_RST_STREAM streamId == 0", new Object[0]);
                                throw null;
                            }
                        } else {
                            d.b("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(readByte));
                            throw null;
                        }
                        break;
                    case 4:
                        J(bVar, readByte, readByte3, readInt);
                        break;
                    case 5:
                        I(bVar, readByte, readByte3, readInt);
                        break;
                    case 6:
                        H(bVar, readByte, readByte3, readInt);
                        break;
                    case 7:
                        F(bVar, readByte, readInt);
                        break;
                    case 8:
                        K(bVar, readByte, readInt);
                        break;
                    default:
                        this.f2608a.skip(readByte);
                        break;
                }
                return true;
            }
            d.b("FRAME_SIZE_ERROR: %s", Integer.valueOf(readByte));
            throw null;
        } catch (IOException unused2) {
            return false;
        }
    }

    public final void u(b bVar) {
        if (this.f2610c) {
            if (!m(true, bVar)) {
                d.b("Required SETTINGS preface not received", new Object[0]);
                throw null;
            }
            return;
        }
        q5.f fVar = this.f2608a;
        q5.g gVar = d.f2542a;
        q5.g k6 = fVar.k(gVar.f4142a.length);
        Logger logger = e;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(h5.c.k("<< CONNECTION %s", k6.k()));
        }
        if (gVar.equals(k6)) {
            return;
        }
        d.b("Expected a connection header but was %s", k6.r());
        throw null;
    }
}
