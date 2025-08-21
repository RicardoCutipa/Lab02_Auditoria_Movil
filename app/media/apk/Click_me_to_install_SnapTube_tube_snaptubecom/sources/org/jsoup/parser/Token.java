package org.jsoup.parser;

import org.jsoup.helper.Validate;
import org.jsoup.nodes.Attributes;
/* loaded from: classes5.dex */
public abstract class Token {
    public TokenType a;

    /* loaded from: classes5.dex */
    public enum TokenType {
        Doctype,
        StartTag,
        EndTag,
        Comment,
        Character,
        EOF
    }

    /* loaded from: classes5.dex */
    public static final class b extends c {
        public b(String str) {
            p(str);
        }

        @Override // org.jsoup.parser.Token.c
        public String toString() {
            return "<![CDATA[" + q() + "]]>";
        }
    }

    /* loaded from: classes5.dex */
    public static class c extends Token {
        public String b;

        public c() {
            super();
            this.a = TokenType.Character;
        }

        @Override // org.jsoup.parser.Token
        public Token m() {
            this.b = null;
            return this;
        }

        public c p(String str) {
            this.b = str;
            return this;
        }

        public String q() {
            return this.b;
        }

        public String toString() {
            return q();
        }
    }

    /* loaded from: classes5.dex */
    public static final class d extends Token {
        public final StringBuilder b;
        public String c;
        public boolean d;

        public d() {
            super();
            this.b = new StringBuilder();
            this.d = false;
            this.a = TokenType.Comment;
        }

        @Override // org.jsoup.parser.Token
        public Token m() {
            Token.n(this.b);
            this.c = null;
            this.d = false;
            return this;
        }

        public final d p(char c) {
            r();
            this.b.append(c);
            return this;
        }

        public final d q(String str) {
            r();
            if (this.b.length() == 0) {
                this.c = str;
            } else {
                this.b.append(str);
            }
            return this;
        }

        public final void r() {
            String str = this.c;
            if (str != null) {
                this.b.append(str);
                this.c = null;
            }
        }

        public String s() {
            String str = this.c;
            if (str == null) {
                return this.b.toString();
            }
            return str;
        }

        public String toString() {
            return "<!--" + s() + "-->";
        }
    }

    /* loaded from: classes5.dex */
    public static final class e extends Token {
        public final StringBuilder b;
        public String c;
        public final StringBuilder d;
        public final StringBuilder e;
        public boolean f;

        public e() {
            super();
            this.b = new StringBuilder();
            this.c = null;
            this.d = new StringBuilder();
            this.e = new StringBuilder();
            this.f = false;
            this.a = TokenType.Doctype;
        }

        @Override // org.jsoup.parser.Token
        public Token m() {
            Token.n(this.b);
            this.c = null;
            Token.n(this.d);
            Token.n(this.e);
            this.f = false;
            return this;
        }

        public String p() {
            return this.b.toString();
        }

        public String q() {
            return this.c;
        }

        public String r() {
            return this.d.toString();
        }

        public String s() {
            return this.e.toString();
        }

        public boolean t() {
            return this.f;
        }

        public String toString() {
            return "<!doctype " + p() + ">";
        }
    }

    /* loaded from: classes5.dex */
    public static final class f extends Token {
        public f() {
            super();
            this.a = TokenType.EOF;
        }

        @Override // org.jsoup.parser.Token
        public Token m() {
            return this;
        }

        public String toString() {
            return "";
        }
    }

    /* loaded from: classes5.dex */
    public static final class g extends i {
        public g() {
            this.a = TokenType.EndTag;
        }

        public String toString() {
            return "</" + I() + ">";
        }
    }

    /* loaded from: classes5.dex */
    public static final class h extends i {
        public h() {
            this.a = TokenType.StartTag;
        }

        @Override // org.jsoup.parser.Token.i, org.jsoup.parser.Token
        /* renamed from: G */
        public i m() {
            super.m();
            this.l = null;
            return this;
        }

        public h J(String str, Attributes attributes) {
            this.b = str;
            this.l = attributes;
            this.c = ParseSettings.a(str);
            return this;
        }

        public String toString() {
            if (A() && this.l.size() > 0) {
                return "<" + I() + " " + this.l.toString() + ">";
            }
            return "<" + I() + ">";
        }
    }

    /* loaded from: classes5.dex */
    public static abstract class i extends Token {
        public String b;
        public String c;
        public final StringBuilder d;
        public String e;
        public boolean f;
        public final StringBuilder g;
        public String h;
        public boolean i;
        public boolean j;
        public boolean k;
        public Attributes l;

        public i() {
            super();
            this.d = new StringBuilder();
            this.f = false;
            this.g = new StringBuilder();
            this.i = false;
            this.j = false;
            this.k = false;
        }

        public final boolean A() {
            if (this.l != null) {
                return true;
            }
            return false;
        }

        public final boolean B() {
            return this.k;
        }

        public final String C() {
            boolean z;
            String str = this.b;
            if (str != null && str.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            Validate.isFalse(z);
            return this.b;
        }

        public final i D(String str) {
            this.b = str;
            this.c = ParseSettings.a(str);
            return this;
        }

        public final void E() {
            String str;
            String str2;
            if (this.l == null) {
                this.l = new Attributes();
            }
            if (this.f && this.l.size() < 512) {
                if (this.d.length() > 0) {
                    str = this.d.toString();
                } else {
                    str = this.e;
                }
                String trim = str.trim();
                if (trim.length() > 0) {
                    if (this.i) {
                        if (this.g.length() > 0) {
                            str2 = this.g.toString();
                        } else {
                            str2 = this.h;
                        }
                    } else if (this.j) {
                        str2 = "";
                    } else {
                        str2 = null;
                    }
                    this.l.add(trim, str2);
                }
            }
            Token.n(this.d);
            this.e = null;
            this.f = false;
            Token.n(this.g);
            this.h = null;
            this.i = false;
            this.j = false;
        }

        public final String F() {
            return this.c;
        }

        @Override // org.jsoup.parser.Token
        /* renamed from: G */
        public i m() {
            this.b = null;
            this.c = null;
            Token.n(this.d);
            this.e = null;
            this.f = false;
            Token.n(this.g);
            this.h = null;
            this.j = false;
            this.i = false;
            this.k = false;
            this.l = null;
            return this;
        }

        public final void H() {
            this.j = true;
        }

        public final String I() {
            String str = this.b;
            if (str == null) {
                return "[unset]";
            }
            return str;
        }

        public final void p(char c) {
            w();
            this.d.append(c);
        }

        public final void q(String str) {
            String replace = str.replace((char) 0, (char) 65533);
            w();
            if (this.d.length() == 0) {
                this.e = replace;
            } else {
                this.d.append(replace);
            }
        }

        public final void r(char c) {
            x();
            this.g.append(c);
        }

        public final void s(String str) {
            x();
            if (this.g.length() == 0) {
                this.h = str;
            } else {
                this.g.append(str);
            }
        }

        public final void t(int[] iArr) {
            x();
            for (int i : iArr) {
                this.g.appendCodePoint(i);
            }
        }

        public final void u(char c) {
            v(String.valueOf(c));
        }

        public final void v(String str) {
            String replace = str.replace((char) 0, (char) 65533);
            String str2 = this.b;
            if (str2 != null) {
                replace = str2.concat(replace);
            }
            this.b = replace;
            this.c = ParseSettings.a(replace);
        }

        public final void w() {
            this.f = true;
            String str = this.e;
            if (str != null) {
                this.d.append(str);
                this.e = null;
            }
        }

        public final void x() {
            this.i = true;
            String str = this.h;
            if (str != null) {
                this.g.append(str);
                this.h = null;
            }
        }

        public final void y() {
            if (this.f) {
                E();
            }
        }

        public final boolean z(String str) {
            Attributes attributes = this.l;
            if (attributes != null && attributes.hasKey(str)) {
                return true;
            }
            return false;
        }
    }

    public static void n(StringBuilder sb) {
        if (sb != null) {
            sb.delete(0, sb.length());
        }
    }

    public final c a() {
        return (c) this;
    }

    public final d b() {
        return (d) this;
    }

    public final e c() {
        return (e) this;
    }

    public final g d() {
        return (g) this;
    }

    public final h e() {
        return (h) this;
    }

    public final boolean f() {
        return this instanceof b;
    }

    public final boolean g() {
        if (this.a == TokenType.Character) {
            return true;
        }
        return false;
    }

    public final boolean h() {
        if (this.a == TokenType.Comment) {
            return true;
        }
        return false;
    }

    public final boolean i() {
        if (this.a == TokenType.Doctype) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        if (this.a == TokenType.EOF) {
            return true;
        }
        return false;
    }

    public final boolean k() {
        if (this.a == TokenType.EndTag) {
            return true;
        }
        return false;
    }

    public final boolean l() {
        if (this.a == TokenType.StartTag) {
            return true;
        }
        return false;
    }

    public abstract Token m();

    public String o() {
        return getClass().getSimpleName();
    }

    public Token() {
    }
}
