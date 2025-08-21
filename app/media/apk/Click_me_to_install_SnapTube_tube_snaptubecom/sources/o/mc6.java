package o;

import android.support.v4.media.session.PlaybackStateCompat;
import io.intercom.android.sdk.metrics.MetricTracker;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import okio.ByteString;
/* loaded from: classes5.dex */
public final class mc6 implements td0 {
    public final zc7 a;
    public final qd0 b;
    public boolean c;

    public mc6(zc7 zc7Var) {
        cr3.f(zc7Var, "sink");
        this.a = zc7Var;
        this.b = new qd0();
    }

    @Override // o.td0
    public qd0 A() {
        return this.b;
    }

    @Override // o.td0
    public long O(bi7 bi7Var) {
        cr3.f(bi7Var, "source");
        long j = 0;
        while (true) {
            long read = bi7Var.read(this.b, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
            if (read == -1) {
                return j;
            }
            j += read;
            emitCompleteSegments();
        }
    }

    @Override // o.td0
    public qd0 buffer() {
        return this.b;
    }

    @Override // o.zc7, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.c) {
            try {
                if (this.b.x() > 0) {
                    zc7 zc7Var = this.a;
                    qd0 qd0Var = this.b;
                    zc7Var.s(qd0Var, qd0Var.x());
                }
                th = null;
            } catch (Throwable th) {
                th = th;
            }
            try {
                this.a.close();
            } catch (Throwable th2) {
                if (th == null) {
                    th = th2;
                }
            }
            this.c = true;
            if (th == null) {
                return;
            }
            throw th;
        }
    }

    @Override // o.td0
    public td0 emit() {
        if (!this.c) {
            long x = this.b.x();
            if (x > 0) {
                this.a.s(this.b, x);
            }
            return this;
        }
        throw new IllegalStateException(MetricTracker.Action.CLOSED.toString());
    }

    @Override // o.td0
    public td0 emitCompleteSegments() {
        if (!this.c) {
            long c = this.b.c();
            if (c > 0) {
                this.a.s(this.b, c);
            }
            return this;
        }
        throw new IllegalStateException(MetricTracker.Action.CLOSED.toString());
    }

    @Override // o.td0, o.zc7, java.io.Flushable
    public void flush() {
        if (!this.c) {
            if (this.b.x() > 0) {
                zc7 zc7Var = this.a;
                qd0 qd0Var = this.b;
                zc7Var.s(qd0Var, qd0Var.x());
            }
            this.a.flush();
            return;
        }
        throw new IllegalStateException(MetricTracker.Action.CLOSED.toString());
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.c;
    }

    @Override // o.td0
    public td0 p0(ByteString byteString) {
        cr3.f(byteString, "byteString");
        if (!this.c) {
            this.b.p0(byteString);
            return emitCompleteSegments();
        }
        throw new IllegalStateException(MetricTracker.Action.CLOSED.toString());
    }

    @Override // o.zc7
    public void s(qd0 qd0Var, long j) {
        cr3.f(qd0Var, "source");
        if (!this.c) {
            this.b.s(qd0Var, j);
            emitCompleteSegments();
            return;
        }
        throw new IllegalStateException(MetricTracker.Action.CLOSED.toString());
    }

    @Override // o.zc7
    public l38 timeout() {
        return this.a.timeout();
    }

    public String toString() {
        return "buffer(" + this.a + ')';
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        cr3.f(byteBuffer, "source");
        if (!this.c) {
            int write = this.b.write(byteBuffer);
            emitCompleteSegments();
            return write;
        }
        throw new IllegalStateException(MetricTracker.Action.CLOSED.toString());
    }

    @Override // o.td0
    public td0 writeByte(int i) {
        if (!this.c) {
            this.b.writeByte(i);
            return emitCompleteSegments();
        }
        throw new IllegalStateException(MetricTracker.Action.CLOSED.toString());
    }

    @Override // o.td0
    public td0 writeDecimalLong(long j) {
        if (!this.c) {
            this.b.writeDecimalLong(j);
            return emitCompleteSegments();
        }
        throw new IllegalStateException(MetricTracker.Action.CLOSED.toString());
    }

    @Override // o.td0
    public td0 writeHexadecimalUnsignedLong(long j) {
        if (!this.c) {
            this.b.writeHexadecimalUnsignedLong(j);
            return emitCompleteSegments();
        }
        throw new IllegalStateException(MetricTracker.Action.CLOSED.toString());
    }

    @Override // o.td0
    public td0 writeInt(int i) {
        if (!this.c) {
            this.b.writeInt(i);
            return emitCompleteSegments();
        }
        throw new IllegalStateException(MetricTracker.Action.CLOSED.toString());
    }

    @Override // o.td0
    public td0 writeIntLe(int i) {
        if (!this.c) {
            this.b.writeIntLe(i);
            return emitCompleteSegments();
        }
        throw new IllegalStateException(MetricTracker.Action.CLOSED.toString());
    }

    @Override // o.td0
    public td0 writeLongLe(long j) {
        if (!this.c) {
            this.b.writeLongLe(j);
            return emitCompleteSegments();
        }
        throw new IllegalStateException(MetricTracker.Action.CLOSED.toString());
    }

    @Override // o.td0
    public td0 writeShort(int i) {
        if (!this.c) {
            this.b.writeShort(i);
            return emitCompleteSegments();
        }
        throw new IllegalStateException(MetricTracker.Action.CLOSED.toString());
    }

    @Override // o.td0
    public td0 writeString(String str, Charset charset) {
        cr3.f(str, "string");
        cr3.f(charset, "charset");
        if (!this.c) {
            this.b.writeString(str, charset);
            return emitCompleteSegments();
        }
        throw new IllegalStateException(MetricTracker.Action.CLOSED.toString());
    }

    @Override // o.td0
    public td0 writeUtf8(String str) {
        cr3.f(str, "string");
        if (!this.c) {
            this.b.writeUtf8(str);
            return emitCompleteSegments();
        }
        throw new IllegalStateException(MetricTracker.Action.CLOSED.toString());
    }

    @Override // o.td0
    public td0 write(byte[] bArr) {
        cr3.f(bArr, "source");
        if (!this.c) {
            this.b.write(bArr);
            return emitCompleteSegments();
        }
        throw new IllegalStateException(MetricTracker.Action.CLOSED.toString());
    }

    @Override // o.td0
    public td0 writeUtf8(String str, int i, int i2) {
        cr3.f(str, "string");
        if (!this.c) {
            this.b.writeUtf8(str, i, i2);
            return emitCompleteSegments();
        }
        throw new IllegalStateException(MetricTracker.Action.CLOSED.toString());
    }

    @Override // o.td0
    public td0 write(byte[] bArr, int i, int i2) {
        cr3.f(bArr, "source");
        if (!this.c) {
            this.b.write(bArr, i, i2);
            return emitCompleteSegments();
        }
        throw new IllegalStateException(MetricTracker.Action.CLOSED.toString());
    }
}
