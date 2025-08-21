package o;
/* loaded from: classes3.dex */
public class mm1 {
    public static final mm1 c;
    public static final mm1 d;
    public static final mm1 e;
    public static final mm1 f;
    public static final mm1 g;
    public static final mm1 h;
    public static final mm1 i;
    public static final mm1 j;
    public static final mm1 k;
    public static final mm1 l;
    public static final mm1 m;
    public static final mm1 n;

    /* renamed from: o  reason: collision with root package name */
    public static final mm1[] f606o;
    public final int a;
    public final boolean b;

    static {
        mm1 mm1Var = new mm1(0, false);
        c = mm1Var;
        mm1 mm1Var2 = new mm1(1, true);
        d = mm1Var2;
        mm1 mm1Var3 = new mm1(2, false);
        e = mm1Var3;
        mm1 mm1Var4 = new mm1(3, true);
        f = mm1Var4;
        mm1 mm1Var5 = new mm1(4, false);
        g = mm1Var5;
        mm1 mm1Var6 = new mm1(5, true);
        h = mm1Var6;
        mm1 mm1Var7 = new mm1(6, false);
        i = mm1Var7;
        mm1 mm1Var8 = new mm1(7, true);
        j = mm1Var8;
        mm1 mm1Var9 = new mm1(8, false);
        k = mm1Var9;
        mm1 mm1Var10 = new mm1(9, true);
        l = mm1Var10;
        mm1 mm1Var11 = new mm1(10, false);
        m = mm1Var11;
        mm1 mm1Var12 = new mm1(10, true);
        n = mm1Var12;
        f606o = new mm1[]{mm1Var, mm1Var2, mm1Var3, mm1Var4, mm1Var5, mm1Var6, mm1Var7, mm1Var8, mm1Var9, mm1Var10, mm1Var11, mm1Var12};
    }

    public mm1(int i2, boolean z) {
        this.a = i2;
        this.b = z;
    }

    public boolean a(mm1 mm1Var) {
        int i2 = this.a;
        int i3 = mm1Var.a;
        if (i2 >= i3 && ((this.b && l != this) || i2 != i3)) {
            return false;
        }
        return true;
    }

    public mm1 b() {
        if (!this.b) {
            return f606o[this.a + 1];
        }
        return this;
    }

    public mm1 c() {
        if (this.b) {
            mm1 mm1Var = f606o[this.a - 1];
            if (!mm1Var.b) {
                return mm1Var;
            }
            return c;
        }
        return this;
    }
}
