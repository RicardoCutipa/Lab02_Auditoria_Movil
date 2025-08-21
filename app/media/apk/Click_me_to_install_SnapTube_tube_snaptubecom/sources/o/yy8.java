package o;

import kotlin.text.StringsKt__StringsKt;
/* loaded from: classes5.dex */
public final class yy8 {
    public static final a g = new a(null);
    public final boolean a;
    public final Integer b;
    public final boolean c;
    public final Integer d;
    public final boolean e;
    public final boolean f;

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public final yy8 a(b23 b23Var) {
            String str;
            cr3.f(b23Var, "responseHeaders");
            int size = b23Var.size();
            int i = 0;
            boolean z = false;
            Integer num = null;
            boolean z2 = false;
            Integer num2 = null;
            boolean z3 = false;
            boolean z4 = false;
            while (i < size) {
                int i2 = i + 1;
                if (wq7.x(b23Var.b(i), "Sec-WebSocket-Extensions", true)) {
                    String g = b23Var.g(i);
                    int i3 = 0;
                    while (i3 < g.length()) {
                        int r = si8.r(g, ',', i3, 0, 4, null);
                        int p = si8.p(g, ';', i3, r);
                        String Z = si8.Z(g, i3, p);
                        int i4 = p + 1;
                        if (wq7.x(Z, "permessage-deflate", true)) {
                            if (z) {
                                z4 = true;
                            }
                            i3 = i4;
                            while (i3 < r) {
                                int p2 = si8.p(g, ';', i3, r);
                                int p3 = si8.p(g, '=', i3, p2);
                                String Z2 = si8.Z(g, i3, p3);
                                if (p3 < p2) {
                                    str = StringsKt__StringsKt.u0(si8.Z(g, p3 + 1, p2), "\"");
                                } else {
                                    str = null;
                                }
                                i3 = p2 + 1;
                                if (wq7.x(Z2, "client_max_window_bits", true)) {
                                    if (num != null) {
                                        z4 = true;
                                    }
                                    if (str == null) {
                                        num = null;
                                    } else {
                                        num = vq7.m(str);
                                    }
                                    if (num == null) {
                                        z4 = true;
                                    }
                                } else if (wq7.x(Z2, "client_no_context_takeover", true)) {
                                    if (z2) {
                                        z4 = true;
                                    }
                                    if (str != null) {
                                        z4 = true;
                                    }
                                    z2 = true;
                                } else if (wq7.x(Z2, "server_max_window_bits", true)) {
                                    if (num2 != null) {
                                        z4 = true;
                                    }
                                    if (str == null) {
                                        num2 = null;
                                    } else {
                                        num2 = vq7.m(str);
                                    }
                                    if (num2 == null) {
                                        z4 = true;
                                    }
                                } else if (!wq7.x(Z2, "server_no_context_takeover", true)) {
                                    z4 = true;
                                } else {
                                    if (z3) {
                                        z4 = true;
                                    }
                                    if (str != null) {
                                        z4 = true;
                                    }
                                    z3 = true;
                                }
                            }
                            z = true;
                        } else {
                            i3 = i4;
                            z4 = true;
                        }
                    }
                }
                i = i2;
            }
            return new yy8(z, num, z2, num2, z3, z4);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public yy8() {
        this(false, null, false, null, false, false, 63, null);
    }

    public final boolean a(boolean z) {
        if (z) {
            return this.c;
        }
        return this.e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yy8)) {
            return false;
        }
        yy8 yy8Var = (yy8) obj;
        if (this.a == yy8Var.a && cr3.a(this.b, yy8Var.b) && this.c == yy8Var.c && cr3.a(this.d, yy8Var.d) && this.e == yy8Var.e && this.f == yy8Var.f) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r2v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v6, types: [boolean] */
    public int hashCode() {
        int hashCode;
        boolean z = this.a;
        int i = 1;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i2 = r0 * 31;
        Integer num = this.b;
        int i3 = 0;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int i4 = (i2 + hashCode) * 31;
        ?? r2 = this.c;
        int i5 = r2;
        if (r2 != 0) {
            i5 = 1;
        }
        int i6 = (i4 + i5) * 31;
        Integer num2 = this.d;
        if (num2 != null) {
            i3 = num2.hashCode();
        }
        int i7 = (i6 + i3) * 31;
        ?? r22 = this.e;
        int i8 = r22;
        if (r22 != 0) {
            i8 = 1;
        }
        int i9 = (i7 + i8) * 31;
        boolean z2 = this.f;
        if (!z2) {
            i = z2 ? 1 : 0;
        }
        return i9 + i;
    }

    public String toString() {
        return "WebSocketExtensions(perMessageDeflate=" + this.a + ", clientMaxWindowBits=" + this.b + ", clientNoContextTakeover=" + this.c + ", serverMaxWindowBits=" + this.d + ", serverNoContextTakeover=" + this.e + ", unknownValues=" + this.f + ')';
    }

    public yy8(boolean z, Integer num, boolean z2, Integer num2, boolean z3, boolean z4) {
        this.a = z;
        this.b = num;
        this.c = z2;
        this.d = num2;
        this.e = z3;
        this.f = z4;
    }

    public /* synthetic */ yy8(boolean z, Integer num, boolean z2, Integer num2, boolean z3, boolean z4, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? null : num, (i & 4) != 0 ? false : z2, (i & 8) == 0 ? num2 : null, (i & 16) != 0 ? false : z3, (i & 32) != 0 ? false : z4);
    }
}
