package k;

import java.io.Writer;
/* compiled from: LogWriter.java */
@Deprecated
/* loaded from: classes.dex */
public final class a extends Writer {

    /* renamed from: a  reason: collision with root package name */
    public StringBuilder f2141a = new StringBuilder(128);

    public final void a() {
        if (this.f2141a.length() > 0) {
            StringBuilder sb = this.f2141a;
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        a();
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() {
        a();
    }

    @Override // java.io.Writer
    public final void write(char[] cArr, int i6, int i7) {
        for (int i8 = 0; i8 < i7; i8++) {
            char c6 = cArr[i6 + i8];
            if (c6 == '\n') {
                a();
            } else {
                this.f2141a.append(c6);
            }
        }
    }
}
