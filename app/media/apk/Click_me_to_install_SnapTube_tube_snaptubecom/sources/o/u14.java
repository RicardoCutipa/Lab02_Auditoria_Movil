package o;

import com.snaptube.extractor.pluginlib.sites.youtube.ParsingException;
import com.snaptube.extractor.pluginlib.sites.youtube.jsextractor.Token;
import java.util.Stack;
/* loaded from: classes3.dex */
public class u14 {
    public final t48 a;
    public final d b;
    public final Stack c;
    public final Stack d;

    /* loaded from: classes3.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Token.values().length];
            a = iArr;
            try {
                iArr[Token.LP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Token.LC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[Token.RP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[Token.RC.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[Token.CASE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[Token.COLON.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[Token.RETURN.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[Token.YIELD.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[Token.YIELD_STAR.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* loaded from: classes3.dex */
    public static class b {
        public final boolean a;
        public final f b;

        public b(boolean z, f fVar) {
            this.a = z;
            this.b = fVar;
        }
    }

    /* loaded from: classes3.dex */
    public static class c extends e {
        public final b c;

        public c(Token token, int i, b bVar) {
            super(token, i);
            this.c = bVar;
        }
    }

    /* loaded from: classes3.dex */
    public static class d {
        public final e[] a = new e[3];

        public e a() {
            return this.a[0];
        }

        public boolean b(Token token) {
            e eVar = this.a[0];
            if (eVar == null || eVar.a != token) {
                return false;
            }
            return true;
        }

        public void c(e eVar) {
            int i = 0;
            while (i < 3) {
                e[] eVarArr = this.a;
                e eVar2 = eVarArr[i];
                eVarArr[i] = eVar;
                i++;
                eVar = eVar2;
            }
        }

        public e d() {
            return this.a[2];
        }

        public e e() {
            return this.a[1];
        }

        public boolean f(Token token) {
            e eVar = this.a[1];
            if (eVar != null && eVar.a == token) {
                return true;
            }
            return false;
        }
    }

    /* loaded from: classes3.dex */
    public static class e {
        public final Token a;
        public final int b;

        public e(Token token, int i) {
            this.a = token;
            this.b = i;
        }
    }

    /* loaded from: classes3.dex */
    public static class f {
        public final boolean a;
        public final boolean b;

        public f(boolean z, boolean z2) {
            this.a = z;
            this.b = z2;
        }
    }

    /* loaded from: classes3.dex */
    public static class g extends e {
        public final f c;

        public g(Token token, int i, f fVar) {
            super(token, i);
            this.c = fVar;
        }
    }

    /* loaded from: classes3.dex */
    public static class h {
        public final Token a;
        public final int b;
        public final int c;

        public h(Token token, int i, int i2) {
            this.a = token;
            this.b = i;
            this.c = i2;
        }
    }

    public u14(String str, int i) {
        this.a = new t48(str, 0, i);
        this.b = new d();
        this.c = new Stack();
        this.d = new Stack();
    }

    public boolean a(Token token) {
        if (!token.isOp && token != Token.RETURN && token != Token.CASE) {
            return false;
        }
        return true;
    }

    public h b() {
        Token u = this.a.u();
        if ((u == Token.DIV || u == Token.ASSIGN_DIV) && h()) {
            this.a.x(u);
            u = Token.REGEXP;
        }
        t48 t48Var = this.a;
        h hVar = new h(u, t48Var.f655o, t48Var.p);
        i(hVar);
        return hVar;
    }

    public void c(int i) {
        if (!this.c.isEmpty()) {
            this.b.c(new c(Token.RC, this.a.k, (b) this.c.pop()));
            return;
        }
        throw new ParsingException("unmatched closing brace at " + i);
    }

    public void d(int i) {
        if (!this.d.isEmpty()) {
            this.b.c(new g(Token.RP, this.a.k, (f) this.d.pop()));
            return;
        }
        throw new ParsingException("unmached closing paren at " + i);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0042, code lost:
        if (r5.b.e().b != r5.a.k) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0057, code lost:
        if (((o.u14.b) r5.c.lastElement()).a != false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void e() {
        /*
            r5 = this;
            o.u14$d r0 = r5.b
            o.u14$e r0 = r0.a()
            r1 = 1
            if (r0 == 0) goto L5b
            int[] r0 = o.u14.a.a
            o.u14$d r2 = r5.b
            o.u14$e r2 = r2.a()
            com.snaptube.extractor.pluginlib.sites.youtube.jsextractor.Token r2 = r2.a
            int r2 = r2.ordinal()
            r0 = r0[r2]
            r2 = 0
            if (r0 == r1) goto L5a
            r3 = 2
            if (r0 == r3) goto L5a
            switch(r0) {
                case 5: goto L5a;
                case 6: goto L45;
                case 7: goto L2e;
                case 8: goto L2e;
                case 9: goto L2e;
                default: goto L22;
            }
        L22:
            o.u14$d r0 = r5.b
            o.u14$e r0 = r0.a()
            com.snaptube.extractor.pluginlib.sites.youtube.jsextractor.Token r0 = r0.a
            boolean r0 = r0.isOp
            r1 = r1 ^ r0
            goto L5b
        L2e:
            o.u14$d r0 = r5.b
            o.u14$e r0 = r0.e()
            if (r0 == 0) goto L5a
            o.u14$d r0 = r5.b
            o.u14$e r0 = r0.e()
            int r0 = r0.b
            o.t48 r3 = r5.a
            int r3 = r3.k
            if (r0 == r3) goto L5a
            goto L5b
        L45:
            java.util.Stack r0 = r5.c
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L5a
            java.util.Stack r0 = r5.c
            java.lang.Object r0 = r0.lastElement()
            o.u14$b r0 = (o.u14.b) r0
            boolean r0 = r0.a
            if (r0 == 0) goto L5a
            goto L5b
        L5a:
            r1 = 0
        L5b:
            o.u14$d r0 = r5.b
            o.u14$e r0 = r0.a()
            boolean r0 = r0 instanceof o.u14.g
            if (r0 == 0) goto L7c
            o.u14$d r0 = r5.b
            o.u14$e r0 = r0.a()
            com.snaptube.extractor.pluginlib.sites.youtube.jsextractor.Token r0 = r0.a
            com.snaptube.extractor.pluginlib.sites.youtube.jsextractor.Token r2 = com.snaptube.extractor.pluginlib.sites.youtube.jsextractor.Token.RP
            if (r0 != r2) goto L7c
            o.u14$d r0 = r5.b
            o.u14$e r0 = r0.a()
            o.u14$g r0 = (o.u14.g) r0
            o.u14$f r0 = r0.c
            goto L7d
        L7c:
            r0 = 0
        L7d:
            o.u14$b r2 = new o.u14$b
            r2.<init>(r1, r0)
            java.util.Stack r0 = r5.c
            r0.push(r2)
            o.u14$d r0 = r5.b
            o.u14$c r1 = new o.u14$c
            com.snaptube.extractor.pluginlib.sites.youtube.jsextractor.Token r3 = com.snaptube.extractor.pluginlib.sites.youtube.jsextractor.Token.LC
            o.t48 r4 = r5.a
            int r4 = r4.k
            r1.<init>(r3, r4, r2)
            r0.c(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o.u14.e():void");
    }

    public void f() {
        boolean z;
        d dVar = this.b;
        Token token = Token.FUNCTION;
        boolean z2 = true;
        if (!dVar.b(token) ? !(!this.b.f(token) || this.b.d() == null || !a(this.b.d().a)) : !(this.b.e() == null || !a(this.b.e().a))) {
            z = true;
        } else {
            z = false;
        }
        f fVar = new f(z, (this.b.a() == null || !this.b.a().a.isConditional()) ? false : false);
        this.d.push(fVar);
        this.b.c(new g(Token.LP, this.a.k, fVar));
    }

    public boolean g() {
        if (this.c.isEmpty() && this.d.isEmpty()) {
            return true;
        }
        return false;
    }

    public boolean h() {
        if (this.b.a() == null) {
            return true;
        }
        Token token = this.b.a().a;
        if (token.isKeyw) {
            if (token != Token.THIS) {
                return true;
            }
            return false;
        } else if (token == Token.RP && (this.b.a() instanceof g)) {
            return ((g) this.b.a()).c.b;
        } else {
            if (token == Token.RC && (this.b.a() instanceof c)) {
                b bVar = ((c) this.b.a()).c;
                if (!bVar.a) {
                    return false;
                }
                f fVar = bVar.b;
                if (fVar == null) {
                    return true;
                }
                return !fVar.a;
            } else if (token.isPunct && token != Token.RB) {
                return true;
            } else {
                return false;
            }
        }
    }

    public void i(h hVar) {
        Token token = hVar.a;
        if (token.isPunct) {
            int i = a.a[token.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            c(hVar.b);
                            return;
                        }
                    } else {
                        d(hVar.b);
                        return;
                    }
                } else {
                    e();
                    return;
                }
            } else {
                f();
                return;
            }
        }
        Token token2 = hVar.a;
        if (token2 != Token.COMMENT) {
            this.b.c(new e(token2, this.a.k));
        }
    }

    public u14(String str) {
        this(str, 0);
    }
}
