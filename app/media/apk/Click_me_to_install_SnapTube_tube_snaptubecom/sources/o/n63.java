package o;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import o.b63;
import okhttp3.internal.http2.ErrorCode;
import okio.ByteString;
/* loaded from: classes5.dex */
public final class n63 implements Closeable {
    public static final a e = new a(null);
    public static final Logger f;
    public final ud0 a;
    public final boolean b;
    public final b c;
    public final b63.a d;

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public final Logger a() {
            return n63.f;
        }

        public final int b(int i, int i2, int i3) {
            if ((i2 & 8) != 0) {
                i--;
            }
            if (i3 <= i) {
                return i - i3;
            }
            throw new IOException("PROTOCOL_ERROR padding " + i3 + " > remaining length " + i);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes5.dex */
    public interface c {
        void a(boolean z, p57 p57Var);

        void ackSettings();

        void b(boolean z, int i, ud0 ud0Var, int i2);

        void c(int i, ErrorCode errorCode);

        void d(int i, ErrorCode errorCode, ByteString byteString);

        void headers(boolean z, int i, int i2, List list);

        void ping(boolean z, int i, int i2);

        void priority(int i, int i2, int i3, boolean z);

        void pushPromise(int i, int i2, List list);

        void windowUpdate(int i, long j);
    }

    static {
        Logger logger = Logger.getLogger(k63.class.getName());
        cr3.e(logger, "getLogger(Http2::class.java.name)");
        f = logger;
    }

    public n63(ud0 ud0Var, boolean z) {
        cr3.f(ud0Var, "source");
        this.a = ud0Var;
        this.b = z;
        b bVar = new b(ud0Var);
        this.c = bVar;
        this.d = new b63.a(bVar, 4096, 0, 4, null);
    }

    public final boolean b(boolean z, c cVar) {
        cr3.f(cVar, "handler");
        try {
            this.a.require(9L);
            int K = si8.K(this.a);
            if (K <= 16384) {
                int d = si8.d(this.a.readByte(), 255);
                int d2 = si8.d(this.a.readByte(), 255);
                int readInt = this.a.readInt() & Integer.MAX_VALUE;
                Logger logger = f;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(k63.a.c(true, readInt, K, d, d2));
                }
                if (z && d != 4) {
                    throw new IOException(cr3.o("Expected a SETTINGS frame but was ", k63.a.b(d)));
                }
                switch (d) {
                    case 0:
                        d(cVar, K, d2, readInt);
                        return true;
                    case 1:
                        k(cVar, K, d2, readInt);
                        return true;
                    case 2:
                        o(cVar, K, d2, readInt);
                        return true;
                    case 3:
                        t(cVar, K, d2, readInt);
                        return true;
                    case 4:
                        u(cVar, K, d2, readInt);
                        return true;
                    case 5:
                        r(cVar, K, d2, readInt);
                        return true;
                    case 6:
                        l(cVar, K, d2, readInt);
                        return true;
                    case 7:
                        f(cVar, K, d2, readInt);
                        return true;
                    case 8:
                        v(cVar, K, d2, readInt);
                        return true;
                    default:
                        this.a.skip(K);
                        return true;
                }
            }
            throw new IOException(cr3.o("FRAME_SIZE_ERROR: ", Integer.valueOf(K)));
        } catch (EOFException unused) {
            return false;
        }
    }

    public final void c(c cVar) {
        cr3.f(cVar, "handler");
        if (this.b) {
            if (!b(true, cVar)) {
                throw new IOException("Required SETTINGS preface not received");
            }
            return;
        }
        ud0 ud0Var = this.a;
        ByteString byteString = k63.b;
        ByteString readByteString = ud0Var.readByteString(byteString.size());
        Logger logger = f;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(si8.t(cr3.o("<< CONNECTION ", readByteString.hex()), new Object[0]));
        }
        if (cr3.a(byteString, readByteString)) {
            return;
        }
        throw new IOException(cr3.o("Expected a connection header but was ", readByteString.utf8()));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.a.close();
    }

    public final void d(c cVar, int i, int i2, int i3) {
        boolean z;
        if (i3 != 0) {
            int i4 = 0;
            if ((i2 & 1) != 0) {
                z = true;
            } else {
                z = false;
            }
            if ((i2 & 32) == 0) {
                if ((i2 & 8) != 0) {
                    i4 = si8.d(this.a.readByte(), 255);
                }
                cVar.b(z, i3, this.a, e.b(i, i2, i4));
                this.a.skip(i4);
                return;
            }
            throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
        }
        throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
    }

    public final void f(c cVar, int i, int i2, int i3) {
        if (i >= 8) {
            if (i3 == 0) {
                int readInt = this.a.readInt();
                int readInt2 = this.a.readInt();
                int i4 = i - 8;
                ErrorCode a2 = ErrorCode.Companion.a(readInt2);
                if (a2 != null) {
                    ByteString byteString = ByteString.EMPTY;
                    if (i4 > 0) {
                        byteString = this.a.readByteString(i4);
                    }
                    cVar.d(readInt, a2, byteString);
                    return;
                }
                throw new IOException(cr3.o("TYPE_GOAWAY unexpected error code: ", Integer.valueOf(readInt2)));
            }
            throw new IOException("TYPE_GOAWAY streamId != 0");
        }
        throw new IOException(cr3.o("TYPE_GOAWAY length < 8: ", Integer.valueOf(i)));
    }

    public final List g(int i, int i2, int i3, int i4) {
        this.c.d(i);
        b bVar = this.c;
        bVar.f(bVar.a());
        this.c.g(i2);
        this.c.c(i3);
        this.c.k(i4);
        this.d.k();
        return this.d.e();
    }

    public final void k(c cVar, int i, int i2, int i3) {
        boolean z;
        if (i3 != 0) {
            int i4 = 0;
            if ((i2 & 1) != 0) {
                z = true;
            } else {
                z = false;
            }
            if ((i2 & 8) != 0) {
                i4 = si8.d(this.a.readByte(), 255);
            }
            if ((i2 & 32) != 0) {
                m(cVar, i3);
                i -= 5;
            }
            cVar.headers(z, i3, -1, g(e.b(i, i2, i4), i4, i2, i3));
            return;
        }
        throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
    }

    public final void l(c cVar, int i, int i2, int i3) {
        if (i == 8) {
            if (i3 == 0) {
                int readInt = this.a.readInt();
                int readInt2 = this.a.readInt();
                boolean z = true;
                if ((i2 & 1) == 0) {
                    z = false;
                }
                cVar.ping(z, readInt, readInt2);
                return;
            }
            throw new IOException("TYPE_PING streamId != 0");
        }
        throw new IOException(cr3.o("TYPE_PING length != 8: ", Integer.valueOf(i)));
    }

    public final void m(c cVar, int i) {
        boolean z;
        int readInt = this.a.readInt();
        if ((Integer.MIN_VALUE & readInt) != 0) {
            z = true;
        } else {
            z = false;
        }
        cVar.priority(i, readInt & Integer.MAX_VALUE, si8.d(this.a.readByte(), 255) + 1, z);
    }

    public final void o(c cVar, int i, int i2, int i3) {
        if (i == 5) {
            if (i3 != 0) {
                m(cVar, i3);
                return;
            }
            throw new IOException("TYPE_PRIORITY streamId == 0");
        }
        throw new IOException("TYPE_PRIORITY length: " + i + " != 5");
    }

    public final void r(c cVar, int i, int i2, int i3) {
        int i4;
        if (i3 != 0) {
            if ((i2 & 8) != 0) {
                i4 = si8.d(this.a.readByte(), 255);
            } else {
                i4 = 0;
            }
            cVar.pushPromise(i3, this.a.readInt() & Integer.MAX_VALUE, g(e.b(i - 4, i2, i4), i4, i2, i3));
            return;
        }
        throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
    }

    public final void t(c cVar, int i, int i2, int i3) {
        if (i == 4) {
            if (i3 != 0) {
                int readInt = this.a.readInt();
                ErrorCode a2 = ErrorCode.Companion.a(readInt);
                if (a2 != null) {
                    cVar.c(i3, a2);
                    return;
                }
                throw new IOException(cr3.o("TYPE_RST_STREAM unexpected error code: ", Integer.valueOf(readInt)));
            }
            throw new IOException("TYPE_RST_STREAM streamId == 0");
        }
        throw new IOException("TYPE_RST_STREAM length: " + i + " != 4");
    }

    public final void u(c cVar, int i, int i2, int i3) {
        int readInt;
        if (i3 == 0) {
            if ((i2 & 1) != 0) {
                if (i == 0) {
                    cVar.ackSettings();
                    return;
                }
                throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
            } else if (i % 6 == 0) {
                p57 p57Var = new p57();
                np3 o2 = tb6.o(tb6.p(0, i), 6);
                int d = o2.d();
                int e2 = o2.e();
                int f2 = o2.f();
                if ((f2 > 0 && d <= e2) || (f2 < 0 && e2 <= d)) {
                    while (true) {
                        int i4 = d + f2;
                        int e3 = si8.e(this.a.readShort(), 65535);
                        readInt = this.a.readInt();
                        if (e3 != 2) {
                            if (e3 != 3) {
                                if (e3 != 4) {
                                    if (e3 == 5 && (readInt < 16384 || readInt > 16777215)) {
                                        break;
                                    }
                                } else if (readInt >= 0) {
                                    e3 = 7;
                                } else {
                                    throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                                }
                            } else {
                                e3 = 4;
                            }
                        } else if (readInt != 0 && readInt != 1) {
                            throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                        }
                        p57Var.h(e3, readInt);
                        if (d == e2) {
                            break;
                        }
                        d = i4;
                    }
                    throw new IOException(cr3.o("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: ", Integer.valueOf(readInt)));
                }
                cVar.a(false, p57Var);
                return;
            } else {
                throw new IOException(cr3.o("TYPE_SETTINGS length % 6 != 0: ", Integer.valueOf(i)));
            }
        }
        throw new IOException("TYPE_SETTINGS streamId != 0");
    }

    public final void v(c cVar, int i, int i2, int i3) {
        if (i == 4) {
            long f2 = si8.f(this.a.readInt(), 2147483647L);
            if (f2 != 0) {
                cVar.windowUpdate(i3, f2);
                return;
            }
            throw new IOException("windowSizeIncrement was 0");
        }
        throw new IOException(cr3.o("TYPE_WINDOW_UPDATE length !=4: ", Integer.valueOf(i)));
    }

    /* loaded from: classes5.dex */
    public static final class b implements bi7 {
        public final ud0 a;
        public int b;
        public int c;
        public int d;
        public int e;
        public int f;

        public b(ud0 ud0Var) {
            cr3.f(ud0Var, "source");
            this.a = ud0Var;
        }

        public final int a() {
            return this.e;
        }

        public final void b() {
            int i = this.d;
            int K = si8.K(this.a);
            this.e = K;
            this.b = K;
            int d = si8.d(this.a.readByte(), 255);
            this.c = si8.d(this.a.readByte(), 255);
            a aVar = n63.e;
            if (aVar.a().isLoggable(Level.FINE)) {
                aVar.a().fine(k63.a.c(true, this.d, this.b, d, this.c));
            }
            int readInt = this.a.readInt() & Integer.MAX_VALUE;
            this.d = readInt;
            if (d == 9) {
                if (readInt == i) {
                    return;
                }
                throw new IOException("TYPE_CONTINUATION streamId changed");
            }
            throw new IOException(d + " != TYPE_CONTINUATION");
        }

        public final void c(int i) {
            this.c = i;
        }

        public final void d(int i) {
            this.e = i;
        }

        public final void f(int i) {
            this.b = i;
        }

        public final void g(int i) {
            this.f = i;
        }

        public final void k(int i) {
            this.d = i;
        }

        @Override // o.bi7
        public long read(qd0 qd0Var, long j) {
            cr3.f(qd0Var, "sink");
            while (true) {
                int i = this.e;
                if (i == 0) {
                    this.a.skip(this.f);
                    this.f = 0;
                    if ((this.c & 4) != 0) {
                        return -1L;
                    }
                    b();
                } else {
                    long read = this.a.read(qd0Var, Math.min(j, i));
                    if (read == -1) {
                        return -1L;
                    }
                    this.e -= (int) read;
                    return read;
                }
            }
        }

        @Override // o.bi7
        public l38 timeout() {
            return this.a.timeout();
        }

        @Override // o.bi7, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }
}
