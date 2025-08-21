package o;

import java.util.ArrayList;
import kotlin.KotlinNothingValueException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringsKt;
/* loaded from: classes5.dex */
public abstract class m0 {
    public int a;
    public String c;
    public final rv3 b = new rv3();
    public StringBuilder d = new StringBuilder();

    public static /* synthetic */ Void y(m0 m0Var, String str, int i, String str2, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                i = m0Var.a;
            }
            if ((i2 & 4) != 0) {
                str2 = "";
            }
            return m0Var.x(str, i, str2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fail");
    }

    public final void A(String str) {
        cr3.f(str, "key");
        int h0 = StringsKt__StringsKt.h0(J(0, this.a), str, 0, false, 6, null);
        x("Encountered an unknown key '" + str + '\'', h0, "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
        throw new KotlinNothingValueException();
    }

    public final int B(CharSequence charSequence, int i) {
        char charAt = charSequence.charAt(i);
        if ('0' <= charAt && charAt < ':') {
            return charAt - '0';
        }
        if ('a' <= charAt && charAt < 'g') {
            return charAt - 'W';
        }
        if ('A' <= charAt && charAt < 'G') {
            return charAt - '7';
        }
        y(this, "Invalid toHexChar char '" + charAt + "' in unicode escape", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public abstract CharSequence C();

    public final boolean D(char c) {
        boolean z;
        if (c == '}' || c == ']' || c == ':' || c == ',') {
            z = true;
        } else {
            z = false;
        }
        return !z;
    }

    public final byte E() {
        CharSequence C = C();
        int i = this.a;
        while (true) {
            int G = G(i);
            if (G != -1) {
                char charAt = C.charAt(G);
                if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                    this.a = G;
                    return n0.a(charAt);
                }
                i = G + 1;
            } else {
                this.a = G;
                return (byte) 10;
            }
        }
    }

    public final String F(boolean z) {
        String q;
        byte E = E();
        if (z) {
            if (E != 1 && E != 0) {
                return null;
            }
            q = s();
        } else if (E != 1) {
            return null;
        } else {
            q = q();
        }
        this.c = q;
        return q;
    }

    public abstract int G(int i);

    public final void H(boolean z) {
        ArrayList arrayList = new ArrayList();
        byte E = E();
        if (E != 8 && E != 6) {
            s();
            return;
        }
        while (true) {
            byte E2 = E();
            if (E2 == 1) {
                if (z) {
                    s();
                } else {
                    k();
                }
            } else {
                if (E2 == 8 || E2 == 6) {
                    arrayList.add(Byte.valueOf(E2));
                } else if (E2 == 9) {
                    if (((Number) CollectionsKt___CollectionsKt.k0(arrayList)).byteValue() == 8) {
                        av0.G(arrayList);
                    } else {
                        int i = this.a;
                        throw fv3.f(i, "found ] instead of } at path: " + this.b, C());
                    }
                } else if (E2 == 7) {
                    if (((Number) CollectionsKt___CollectionsKt.k0(arrayList)).byteValue() == 6) {
                        av0.G(arrayList);
                    } else {
                        int i2 = this.a;
                        throw fv3.f(i2, "found } instead of ] at path: " + this.b, C());
                    }
                } else if (E2 == 10) {
                    y(this, "Unexpected end of input due to malformed JSON during ignoring unknown keys", 0, null, 6, null);
                    throw new KotlinNothingValueException();
                }
                m();
                if (arrayList.size() == 0) {
                    return;
                }
            }
        }
    }

    public int I() {
        int G;
        char charAt;
        int i = this.a;
        while (true) {
            G = G(i);
            if (G == -1 || !((charAt = C().charAt(G)) == ' ' || charAt == '\n' || charAt == '\r' || charAt == '\t')) {
                break;
            }
            i = G + 1;
        }
        this.a = G;
        return G;
    }

    public String J(int i, int i2) {
        return C().subSequence(i, i2).toString();
    }

    public final String K() {
        String str = this.c;
        cr3.c(str);
        this.c = null;
        return str;
    }

    public abstract boolean L();

    public final boolean M() {
        int G = G(I());
        int length = C().length() - G;
        if (length < 4 || G == -1) {
            return true;
        }
        for (int i = 0; i < 4; i++) {
            if ("null".charAt(i) != C().charAt(G + i)) {
                return true;
            }
        }
        if (length > 4 && n0.a(C().charAt(G + 4)) == 0) {
            return true;
        }
        this.a = G + 4;
        return false;
    }

    public final void N(char c) {
        int i = this.a - 1;
        this.a = i;
        if (i >= 0 && c == '\"' && cr3.a(s(), "null")) {
            x("Expected string literal but 'null' literal was found", this.a - 4, "Use 'coerceInputValues = true' in 'Json {}` builder to coerce nulls to default values.");
            throw new KotlinNothingValueException();
        } else {
            z(n0.a(c));
            throw new KotlinNothingValueException();
        }
    }

    public final boolean O() {
        if (C().charAt(this.a - 1) != '\"') {
            return true;
        }
        return false;
    }

    public final int b(int i) {
        int G = G(i);
        if (G != -1) {
            int i2 = G + 1;
            char charAt = C().charAt(G);
            if (charAt == 'u') {
                return d(C(), i2);
            }
            char b = n0.b(charAt);
            if (b != 0) {
                this.d.append(b);
                return i2;
            }
            y(this, "Invalid escaped char '" + charAt + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        y(this, "Expected escape sequence to continue, got EOF", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public final int c(int i, int i2) {
        e(i, i2);
        return b(i2 + 1);
    }

    public final int d(CharSequence charSequence, int i) {
        int i2 = i + 4;
        if (i2 >= charSequence.length()) {
            this.a = i;
            v();
            if (this.a + 4 < charSequence.length()) {
                return d(charSequence, this.a);
            }
            y(this, "Unexpected EOF during unicode escape", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        this.d.append((char) ((B(charSequence, i) << 12) + (B(charSequence, i + 1) << 8) + (B(charSequence, i + 2) << 4) + B(charSequence, i + 3)));
        return i2;
    }

    public void e(int i, int i2) {
        this.d.append(C(), i, i2);
    }

    public abstract boolean f();

    public final boolean g() {
        return h(I());
    }

    public final boolean h(int i) {
        int G = G(i);
        if (G < C().length() && G != -1) {
            int i2 = G + 1;
            int charAt = C().charAt(G) | ' ';
            if (charAt != 102) {
                if (charAt == 116) {
                    j("rue", i2);
                    return true;
                }
                y(this, "Expected valid boolean literal prefix, but had '" + s() + '\'', 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            j("alse", i2);
            return false;
        }
        y(this, "EOF", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public final boolean i() {
        boolean z;
        int I = I();
        if (I != C().length()) {
            if (C().charAt(I) == '\"') {
                I++;
                z = true;
            } else {
                z = false;
            }
            boolean h = h(I);
            if (z) {
                if (this.a != C().length()) {
                    if (C().charAt(this.a) == '\"') {
                        this.a++;
                    } else {
                        y(this, "Expected closing quotation mark", 0, null, 6, null);
                        throw new KotlinNothingValueException();
                    }
                } else {
                    y(this, "EOF", 0, null, 6, null);
                    throw new KotlinNothingValueException();
                }
            }
            return h;
        }
        y(this, "EOF", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public final void j(String str, int i) {
        if (C().length() - i >= str.length()) {
            int length = str.length();
            for (int i2 = 0; i2 < length; i2++) {
                if (str.charAt(i2) != (C().charAt(i + i2) | ' ')) {
                    y(this, "Expected valid boolean literal prefix, but had '" + s() + '\'', 0, null, 6, null);
                    throw new KotlinNothingValueException();
                }
            }
            this.a = i + str.length();
            return;
        }
        y(this, "Unexpected end of boolean literal", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public abstract String k();

    public abstract String l(String str, boolean z);

    public abstract byte m();

    public final byte n(byte b) {
        byte m = m();
        if (m == b) {
            return m;
        }
        z(b);
        throw new KotlinNothingValueException();
    }

    public void o(char c) {
        v();
        CharSequence C = C();
        int i = this.a;
        while (true) {
            int G = G(i);
            if (G != -1) {
                int i2 = G + 1;
                char charAt = C.charAt(G);
                if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                    this.a = i2;
                    if (charAt == c) {
                        return;
                    }
                    N(c);
                }
                i = i2;
            } else {
                this.a = G;
                N(c);
                return;
            }
        }
    }

    public final long p() {
        boolean z;
        int G = G(I());
        if (G < C().length() && G != -1) {
            if (C().charAt(G) == '\"') {
                G++;
                if (G != C().length()) {
                    z = true;
                } else {
                    y(this, "EOF", 0, null, 6, null);
                    throw new KotlinNothingValueException();
                }
            } else {
                z = false;
            }
            int i = G;
            long j = 0;
            boolean z2 = true;
            boolean z3 = false;
            while (z2) {
                char charAt = C().charAt(i);
                if (charAt == '-') {
                    if (i == G) {
                        i++;
                        z3 = true;
                    } else {
                        y(this, "Unexpected symbol '-' in numeric literal", 0, null, 6, null);
                        throw new KotlinNothingValueException();
                    }
                } else if (n0.a(charAt) != 0) {
                    break;
                } else {
                    i++;
                    if (i != C().length()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    int i2 = charAt - '0';
                    if (i2 >= 0 && i2 < 10) {
                        j = (j * 10) - i2;
                        if (j > 0) {
                            y(this, "Numeric value overflow", 0, null, 6, null);
                            throw new KotlinNothingValueException();
                        }
                    } else {
                        y(this, "Unexpected symbol '" + charAt + "' in numeric literal", 0, null, 6, null);
                        throw new KotlinNothingValueException();
                    }
                }
            }
            if (G != i && (!z3 || G != i - 1)) {
                if (z) {
                    if (z2) {
                        if (C().charAt(i) == '\"') {
                            i++;
                        } else {
                            y(this, "Expected closing quotation mark", 0, null, 6, null);
                            throw new KotlinNothingValueException();
                        }
                    } else {
                        y(this, "EOF", 0, null, 6, null);
                        throw new KotlinNothingValueException();
                    }
                }
                this.a = i;
                if (!z3) {
                    if (j != Long.MIN_VALUE) {
                        return -j;
                    }
                    y(this, "Numeric value overflow", 0, null, 6, null);
                    throw new KotlinNothingValueException();
                }
                return j;
            }
            y(this, "Expected numeric literal", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        y(this, "EOF", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public final String q() {
        if (this.c != null) {
            return K();
        }
        return k();
    }

    public final String r(CharSequence charSequence, int i, int i2) {
        String u;
        int G;
        cr3.f(charSequence, "source");
        char charAt = charSequence.charAt(i2);
        boolean z = false;
        while (charAt != '\"') {
            if (charAt == '\\') {
                G = G(c(i, i2));
                if (G == -1) {
                    y(this, "EOF", G, null, 4, null);
                    throw new KotlinNothingValueException();
                }
            } else {
                i2++;
                if (i2 >= charSequence.length()) {
                    e(i, i2);
                    G = G(i2);
                    if (G == -1) {
                        y(this, "EOF", G, null, 4, null);
                        throw new KotlinNothingValueException();
                    }
                } else {
                    continue;
                    charAt = charSequence.charAt(i2);
                }
            }
            i = G;
            i2 = i;
            z = true;
            charAt = charSequence.charAt(i2);
        }
        if (!z) {
            u = J(i, i2);
        } else {
            u = u(i, i2);
        }
        this.a = i2 + 1;
        return u;
    }

    public final String s() {
        String u;
        if (this.c != null) {
            return K();
        }
        int I = I();
        if (I < C().length() && I != -1) {
            byte a = n0.a(C().charAt(I));
            if (a == 1) {
                return q();
            }
            if (a == 0) {
                boolean z = false;
                while (n0.a(C().charAt(I)) == 0) {
                    I++;
                    if (I >= C().length()) {
                        e(this.a, I);
                        int G = G(I);
                        if (G == -1) {
                            this.a = I;
                            return u(0, 0);
                        }
                        I = G;
                        z = true;
                    }
                }
                if (!z) {
                    u = J(this.a, I);
                } else {
                    u = u(this.a, I);
                }
                this.a = I;
                return u;
            }
            y(this, "Expected beginning of the string, but got " + C().charAt(I), 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        y(this, "EOF", I, null, 4, null);
        throw new KotlinNothingValueException();
    }

    public final String t() {
        String s = s();
        if (cr3.a(s, "null") && O()) {
            y(this, "Unexpected 'null' value instead of string literal", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        return s;
    }

    public String toString() {
        return "JsonReader(source='" + ((Object) C()) + "', currentPosition=" + this.a + ')';
    }

    public final String u(int i, int i2) {
        e(i, i2);
        String sb = this.d.toString();
        cr3.e(sb, "escapedString.toString()");
        this.d.setLength(0);
        return sb;
    }

    public final void w() {
        if (m() == 10) {
            return;
        }
        y(this, "Expected EOF after parsing, but had " + C().charAt(this.a - 1) + " instead", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public final Void x(String str, int i, String str2) {
        String str3;
        cr3.f(str, "message");
        cr3.f(str2, "hint");
        if (str2.length() == 0) {
            str3 = "";
        } else {
            str3 = '\n' + str2;
        }
        throw fv3.f(i, str + " at path: " + this.b.a() + str3, C());
    }

    public final Void z(byte b) {
        String str;
        String str2;
        if (b == 1) {
            str = "quotation mark '\"'";
        } else if (b == 4) {
            str = "comma ','";
        } else if (b == 5) {
            str = "colon ':'";
        } else if (b == 6) {
            str = "start of the object '{'";
        } else if (b == 7) {
            str = "end of the object '}'";
        } else if (b == 8) {
            str = "start of the array '['";
        } else if (b == 9) {
            str = "end of the array ']'";
        } else {
            str = "valid token";
        }
        if (this.a != C().length() && this.a > 0) {
            str2 = String.valueOf(C().charAt(this.a - 1));
        } else {
            str2 = "EOF";
        }
        y(this, "Expected " + str + ", but had '" + str2 + "' instead", this.a - 1, null, 4, null);
        throw new KotlinNothingValueException();
    }

    public void v() {
    }
}
