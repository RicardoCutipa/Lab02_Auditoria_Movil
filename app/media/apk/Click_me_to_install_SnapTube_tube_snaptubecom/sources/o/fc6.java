package o;

import java.io.BufferedReader;
import java.io.Reader;
import java.nio.CharBuffer;
/* loaded from: classes4.dex */
public class fc6 extends Reader {
    public final Reader a;
    public final char[] b = new char[1];
    public CharBuffer c;

    public fc6(Reader reader) {
        this.a = new BufferedReader(reader, 1024);
    }

    public final void a(char[] cArr) {
        CharBuffer charBuffer = this.c;
        if (charBuffer != null && charBuffer.remaining() > 0) {
            throw new IllegalStateException("Secondary buffer should be empty");
        }
        int length = cArr.length * 6;
        CharBuffer charBuffer2 = this.c;
        if (charBuffer2 != null && charBuffer2.capacity() >= length) {
            this.c.clear();
        } else {
            this.c = CharBuffer.allocate(length);
        }
        for (char c : cArr) {
            this.c.put('\\');
            this.c.put('u');
            this.c.put(String.format("%04x", Integer.valueOf(c)));
        }
        this.c.flip();
    }

    public final void b(char... cArr) {
        CharBuffer charBuffer = this.c;
        if (charBuffer != null && charBuffer.remaining() > 0) {
            throw new IllegalStateException("Secondary buffer should be empty");
        }
        int length = cArr.length;
        CharBuffer charBuffer2 = this.c;
        if (charBuffer2 != null && charBuffer2.capacity() >= length) {
            this.c.clear();
        } else {
            this.c = CharBuffer.allocate(length);
        }
        this.c.put(cArr);
        this.c.flip();
    }

    public final int c(char[] cArr) {
        return this.a.read(cArr, 0, 1);
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.a.close();
    }

    public final int d(char[] cArr, int i, int i2) {
        CharBuffer charBuffer = this.c;
        if (charBuffer != null && charBuffer.remaining() > 0) {
            int min = Math.min(i2, this.c.remaining());
            this.c.get(cArr, i, min);
            return min;
        }
        return 0;
    }

    public final char[] f() {
        int i;
        int i2 = 0;
        for (int i3 = 0; i3 < 8; i3++) {
            int i4 = i2 << 4;
            if (this.a.read(this.b, 0, 1) > 0) {
                char c = this.b[0];
                if (c >= '0' && c <= '9') {
                    i = c - '0';
                } else if (c >= 'a' && c <= 'f') {
                    i = c - 'W';
                } else if (c < 'A' || c > 'F') {
                    throw new NumberFormatException("Invalid escape sequence, not a hex char");
                } else {
                    i = c - '7';
                }
                i2 = i4 + i;
            } else {
                throw new NumberFormatException("Invalid escape sequence, expect 8 chars, but only got " + i3);
            }
        }
        return Character.toChars(i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0051, code lost:
        if (r2 > r8) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0053, code lost:
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:?, code lost:
        return r3;
     */
    @Override // java.io.Reader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int read(char[] r7, int r8, int r9) {
        /*
            r6 = this;
            r0 = 1
            r1 = 0
            r2 = r8
        L3:
            int r3 = r2 - r8
            if (r3 >= r9) goto L51
            int r4 = r9 - r3
            int r4 = r6.d(r7, r2, r4)
            if (r4 <= 0) goto L11
            int r2 = r2 + r4
            goto L3
        L11:
            char[] r4 = r6.b
            int r4 = r6.c(r4)
            if (r4 > 0) goto L1a
            goto L51
        L1a:
            char[] r3 = r6.b
            char r4 = r3[r1]
            r5 = 92
            if (r4 == r5) goto L28
            int r3 = r2 + 1
            r7[r2] = r4
            r2 = r3
            goto L3
        L28:
            int r3 = r6.c(r3)
            if (r3 <= 0) goto L49
            char[] r3 = r6.b
            char r3 = r3[r1]
            r4 = 85
            if (r3 == r4) goto L41
            r4 = 2
            char[] r4 = new char[r4]
            r4[r1] = r5
            r4[r0] = r3
            r6.b(r4)
            goto L3
        L41:
            char[] r3 = r6.f()
            r6.a(r3)
            goto L3
        L49:
            java.lang.NumberFormatException r7 = new java.lang.NumberFormatException
            java.lang.String r8 = "Invalid escape sequence"
            r7.<init>(r8)
            throw r7
        L51:
            if (r2 > r8) goto L54
            r3 = -1
        L54:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: o.fc6.read(char[], int, int):int");
    }
}
