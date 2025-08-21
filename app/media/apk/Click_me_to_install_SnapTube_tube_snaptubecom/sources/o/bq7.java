package o;

import kotlin.KotlinNothingValueException;
import kotlin.text.StringsKt__StringsKt;
/* loaded from: classes5.dex */
public final class bq7 extends m0 {
    public final String e;

    public bq7(String str) {
        cr3.f(str, "source");
        this.e = str;
    }

    @Override // o.m0
    public int G(int i) {
        if (i >= C().length()) {
            return -1;
        }
        return i;
    }

    @Override // o.m0
    public int I() {
        char charAt;
        int i = this.a;
        if (i == -1) {
            return i;
        }
        while (i < C().length() && ((charAt = C().charAt(i)) == ' ' || charAt == '\n' || charAt == '\r' || charAt == '\t')) {
            i++;
        }
        this.a = i;
        return i;
    }

    @Override // o.m0
    public boolean L() {
        int I = I();
        if (I == C().length() || I == -1 || C().charAt(I) != ',') {
            return false;
        }
        this.a++;
        return true;
    }

    @Override // o.m0
    /* renamed from: P */
    public String C() {
        return this.e;
    }

    @Override // o.m0
    public boolean f() {
        int i = this.a;
        if (i == -1) {
            return false;
        }
        while (i < C().length()) {
            char charAt = C().charAt(i);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                this.a = i;
                return D(charAt);
            }
            i++;
        }
        this.a = i;
        return false;
    }

    @Override // o.m0
    public String k() {
        o('\"');
        int i = this.a;
        int b0 = StringsKt__StringsKt.b0(C(), '\"', i, false, 4, null);
        if (b0 != -1) {
            for (int i2 = i; i2 < b0; i2++) {
                if (C().charAt(i2) == '\\') {
                    return r(C(), this.a, i2);
                }
            }
            this.a = b0 + 1;
            String substring = C().substring(i, b0);
            cr3.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            return substring;
        }
        z((byte) 1);
        throw new KotlinNothingValueException();
    }

    @Override // o.m0
    public String l(String str, boolean z) {
        String t;
        String t2;
        cr3.f(str, "keyToMatch");
        int i = this.a;
        try {
            if (m() != 6) {
                this.a = i;
                return null;
            }
            if (z) {
                t = k();
            } else {
                t = t();
            }
            if (cr3.a(t, str)) {
                if (m() != 5) {
                    this.a = i;
                    return null;
                }
                if (z) {
                    t2 = q();
                } else {
                    t2 = t();
                }
                this.a = i;
                return t2;
            }
            this.a = i;
            return null;
        } catch (Throwable th) {
            this.a = i;
            throw th;
        }
    }

    @Override // o.m0
    public byte m() {
        byte a;
        String C = C();
        do {
            int i = this.a;
            if (i != -1 && i < C.length()) {
                int i2 = this.a;
                this.a = i2 + 1;
                a = n0.a(C.charAt(i2));
            } else {
                return (byte) 10;
            }
        } while (a == 3);
        return a;
    }

    @Override // o.m0
    public void o(char c) {
        if (this.a == -1) {
            N(c);
        }
        String C = C();
        while (this.a < C.length()) {
            int i = this.a;
            this.a = i + 1;
            char charAt = C.charAt(i);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                if (charAt == c) {
                    return;
                }
                N(c);
            }
        }
        N(c);
    }
}
