package o;

import java.util.Arrays;
/* loaded from: classes5.dex */
public final class ew3 implements rw3 {
    public char[] a = vk0.a.b();
    public int b;

    @Override // o.rw3
    public void a(char c) {
        e(1);
        char[] cArr = this.a;
        int i = this.b;
        this.b = i + 1;
        cArr[i] = c;
    }

    @Override // o.rw3
    public void b(String str) {
        cr3.f(str, "text");
        e(str.length() + 2);
        char[] cArr = this.a;
        int i = this.b;
        int i2 = i + 1;
        cArr[i] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i2);
        int i3 = length + i2;
        for (int i4 = i2; i4 < i3; i4++) {
            char c = cArr[i4];
            if (c < iq7.a().length && iq7.a()[c] != 0) {
                d(i4 - i2, i4, str);
                return;
            }
        }
        cArr[i3] = '\"';
        this.b = i3 + 1;
    }

    @Override // o.rw3
    public void c(String str) {
        cr3.f(str, "text");
        int length = str.length();
        if (length == 0) {
            return;
        }
        e(length);
        str.getChars(0, str.length(), this.a, this.b);
        this.b += length;
    }

    public final void d(int i, int i2, String str) {
        int i3;
        int length = str.length();
        while (i < length) {
            int f = f(i2, 2);
            char charAt = str.charAt(i);
            if (charAt < iq7.a().length) {
                byte b = iq7.a()[charAt];
                if (b == 0) {
                    i3 = f + 1;
                    this.a[f] = charAt;
                } else {
                    if (b == 1) {
                        String str2 = iq7.b()[charAt];
                        cr3.c(str2);
                        int f2 = f(f, str2.length());
                        str2.getChars(0, str2.length(), this.a, f2);
                        i2 = f2 + str2.length();
                        this.b = i2;
                    } else {
                        char[] cArr = this.a;
                        cArr[f] = '\\';
                        cArr[f + 1] = (char) b;
                        i2 = f + 2;
                        this.b = i2;
                    }
                    i++;
                }
            } else {
                i3 = f + 1;
                this.a[f] = charAt;
            }
            i2 = i3;
            i++;
        }
        int f3 = f(i2, 1);
        this.a[f3] = '\"';
        this.b = f3 + 1;
    }

    public final void e(int i) {
        f(this.b, i);
    }

    public final int f(int i, int i2) {
        int i3 = i2 + i;
        char[] cArr = this.a;
        if (cArr.length <= i3) {
            char[] copyOf = Arrays.copyOf(cArr, tb6.c(i3, i * 2));
            cr3.e(copyOf, "copyOf(this, newSize)");
            this.a = copyOf;
        }
        return i;
    }

    public void g() {
        vk0.a.a(this.a);
    }

    public String toString() {
        return new String(this.a, 0, this.b);
    }

    @Override // o.rw3
    public void writeLong(long j) {
        c(String.valueOf(j));
    }
}
