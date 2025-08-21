package org.jsoup.parser;

import java.util.Arrays;
import org.jsoup.helper.Validate;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Entities;
import org.jsoup.parser.Token;
/* loaded from: classes5.dex */
public final class a {
    public static final char[] s;
    public static final int[] t = {8364, 129, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, 352, 8249, 338, org.mozilla.javascript.Token.SETELEM_OP, 381, org.mozilla.javascript.Token.SET_REF_OP, org.mozilla.javascript.Token.DOTDOT, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, org.mozilla.javascript.Token.SETCONSTVAR, 382, 376};
    public final CharacterReader a;
    public final ParseErrorList b;
    public Token d;
    public Token.i i;

    /* renamed from: o  reason: collision with root package name */
    public String f704o;
    public String p;
    public TokeniserState c = TokeniserState.Data;
    public boolean e = false;
    public String f = null;
    public StringBuilder g = new StringBuilder(1024);
    public StringBuilder h = new StringBuilder(1024);
    public Token.h j = new Token.h();
    public Token.g k = new Token.g();
    public Token.c l = new Token.c();
    public Token.e m = new Token.e();
    public Token.d n = new Token.d();
    public final int[] q = new int[1];
    public final int[] r = new int[2];

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        s = cArr;
        Arrays.sort(cArr);
    }

    public a(CharacterReader characterReader, ParseErrorList parseErrorList) {
        this.a = characterReader;
        this.b = parseErrorList;
    }

    public void a(TokeniserState tokeniserState) {
        this.a.advance();
        this.c = tokeniserState;
    }

    public String b() {
        return this.f704o;
    }

    public String c() {
        if (this.p == null) {
            this.p = "</" + this.f704o;
        }
        return this.p;
    }

    public final void d(String str, Object... objArr) {
        if (this.b.canAddError()) {
            ParseErrorList parseErrorList = this.b;
            CharacterReader characterReader = this.a;
            parseErrorList.add(new ParseError(characterReader, String.format("Invalid character reference: " + str, objArr)));
        }
    }

    public int[] e(Character ch, boolean z) {
        String g;
        int i;
        int i2;
        if (this.a.isEmpty()) {
            return null;
        }
        if ((ch != null && ch.charValue() == this.a.current()) || this.a.z(s)) {
            return null;
        }
        int[] iArr = this.q;
        this.a.t();
        if (this.a.u("#")) {
            boolean v = this.a.v("X");
            CharacterReader characterReader = this.a;
            if (v) {
                g = characterReader.h();
            } else {
                g = characterReader.g();
            }
            if (g.length() == 0) {
                d("numeric reference with no numerals", new Object[0]);
                this.a.H();
                return null;
            }
            this.a.K();
            if (!this.a.u(";")) {
                d("missing semicolon on [&#%s]", g);
            }
            if (v) {
                i = 16;
            } else {
                i = 10;
            }
            try {
                i2 = Integer.valueOf(g, i).intValue();
            } catch (NumberFormatException unused) {
                i2 = -1;
            }
            if (i2 != -1 && ((i2 < 55296 || i2 > 57343) && i2 <= 1114111)) {
                if (i2 >= 128) {
                    int[] iArr2 = t;
                    if (i2 < iArr2.length + 128) {
                        d("character [%s] is not a valid unicode code point", Integer.valueOf(i2));
                        i2 = iArr2[i2 - 128];
                    }
                }
                iArr[0] = i2;
            } else {
                d("character [%s] outside of valid range", Integer.valueOf(i2));
                iArr[0] = 65533;
            }
            return iArr;
        }
        String j = this.a.j();
        boolean w = this.a.w(';');
        if (!Entities.isBaseNamedEntity(j) && (!Entities.isNamedEntity(j) || !w)) {
            this.a.H();
            if (w) {
                d("invalid named reference [%s]", j);
            }
            return null;
        } else if (z && (this.a.D() || this.a.B() || this.a.y('=', '-', '_'))) {
            this.a.H();
            return null;
        } else {
            this.a.K();
            if (!this.a.u(";")) {
                d("missing semicolon on [&%s]", j);
            }
            int codepointsForName = Entities.codepointsForName(j, this.r);
            if (codepointsForName == 1) {
                iArr[0] = this.r[0];
                return iArr;
            } else if (codepointsForName == 2) {
                return this.r;
            } else {
                Validate.fail("Unexpected characters returned for " + j);
                return this.r;
            }
        }
    }

    public void f() {
        this.n.m();
        this.n.d = true;
    }

    public void g() {
        this.n.m();
    }

    public void h() {
        this.m.m();
    }

    public Token.i i(boolean z) {
        Token.i m;
        if (z) {
            m = this.j.m();
        } else {
            m = this.k.m();
        }
        this.i = m;
        return m;
    }

    public void j() {
        Token.n(this.h);
    }

    public void k(char c) {
        if (this.f == null) {
            this.f = String.valueOf(c);
            return;
        }
        if (this.g.length() == 0) {
            this.g.append(this.f);
        }
        this.g.append(c);
    }

    public void l(String str) {
        if (this.f == null) {
            this.f = str;
            return;
        }
        if (this.g.length() == 0) {
            this.g.append(this.f);
        }
        this.g.append(str);
    }

    public void m(StringBuilder sb) {
        if (this.f == null) {
            this.f = sb.toString();
            return;
        }
        if (this.g.length() == 0) {
            this.g.append(this.f);
        }
        this.g.append((CharSequence) sb);
    }

    public void n(Token token) {
        Validate.isFalse(this.e);
        this.d = token;
        this.e = true;
        Token.TokenType tokenType = token.a;
        if (tokenType == Token.TokenType.StartTag) {
            this.f704o = ((Token.h) token).b;
            this.p = null;
        } else if (tokenType == Token.TokenType.EndTag) {
            Token.g gVar = (Token.g) token;
            if (gVar.A()) {
                t("Attributes incorrectly present on end tag [/%s]", gVar.F());
            }
        }
    }

    public void o(int[] iArr) {
        l(new String(iArr, 0, iArr.length));
    }

    public void p() {
        n(this.n);
    }

    public void q() {
        n(this.m);
    }

    public void r() {
        this.i.y();
        n(this.i);
    }

    public void s(TokeniserState tokeniserState) {
        if (this.b.canAddError()) {
            this.b.add(new ParseError(this.a, "Unexpectedly reached end of file (EOF) in input state [%s]", tokeniserState));
        }
    }

    public void t(String str, Object... objArr) {
        if (this.b.canAddError()) {
            this.b.add(new ParseError(this.a, str, objArr));
        }
    }

    public void u(TokeniserState tokeniserState) {
        if (this.b.canAddError()) {
            ParseErrorList parseErrorList = this.b;
            CharacterReader characterReader = this.a;
            parseErrorList.add(new ParseError(characterReader, "Unexpected character '%s' in input state [%s]", Character.valueOf(characterReader.current()), tokeniserState));
        }
    }

    public boolean v() {
        if (this.f704o != null && this.i.C().equalsIgnoreCase(this.f704o)) {
            return true;
        }
        return false;
    }

    public Token w() {
        while (!this.e) {
            this.c.read(this, this.a);
        }
        StringBuilder sb = this.g;
        if (sb.length() != 0) {
            String sb2 = sb.toString();
            sb.delete(0, sb.length());
            this.f = null;
            return this.l.p(sb2);
        }
        String str = this.f;
        if (str != null) {
            Token.c p = this.l.p(str);
            this.f = null;
            return p;
        }
        this.e = false;
        return this.d;
    }

    public void x(TokeniserState tokeniserState) {
        this.c = tokeniserState;
    }

    public String y(boolean z) {
        StringBuilder borrowBuilder = StringUtil.borrowBuilder();
        while (!this.a.isEmpty()) {
            borrowBuilder.append(this.a.consumeTo('&'));
            if (this.a.w('&')) {
                this.a.d();
                int[] e = e(null, z);
                if (e != null && e.length != 0) {
                    borrowBuilder.appendCodePoint(e[0]);
                    if (e.length == 2) {
                        borrowBuilder.appendCodePoint(e[1]);
                    }
                } else {
                    borrowBuilder.append('&');
                }
            }
        }
        return StringUtil.releaseBuilder(borrowBuilder);
    }
}
