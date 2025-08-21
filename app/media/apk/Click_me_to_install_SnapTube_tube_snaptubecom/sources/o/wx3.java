package o;

import kotlin.NoWhenBranchMatchedException;
import kotlin.reflect.KVariance;
/* loaded from: classes5.dex */
public final class wx3 {
    public static final a c = new a(null);
    public static final wx3 d = new wx3(null, null);
    public final KVariance a;
    public final vx3 b;

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public final wx3 a(vx3 vx3Var) {
            cr3.f(vx3Var, "type");
            return new wx3(KVariance.INVARIANT, vx3Var);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes5.dex */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[KVariance.values().length];
            try {
                iArr[KVariance.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KVariance.IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KVariance.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public wx3(KVariance kVariance, vx3 vx3Var) {
        boolean z;
        String str;
        this.a = kVariance;
        this.b = vx3Var;
        if (kVariance == null) {
            z = true;
        } else {
            z = false;
        }
        if (z == (vx3Var == null)) {
            return;
        }
        if (kVariance == null) {
            str = "Star projection must have no type specified.";
        } else {
            str = "The projection variance " + kVariance + " requires type to be specified.";
        }
        throw new IllegalArgumentException(str.toString());
    }

    public final vx3 a() {
        return this.b;
    }

    public final KVariance b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wx3)) {
            return false;
        }
        wx3 wx3Var = (wx3) obj;
        if (this.a == wx3Var.a && cr3.a(this.b, wx3Var.b)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        KVariance kVariance = this.a;
        int i = 0;
        if (kVariance == null) {
            hashCode = 0;
        } else {
            hashCode = kVariance.hashCode();
        }
        int i2 = hashCode * 31;
        vx3 vx3Var = this.b;
        if (vx3Var != null) {
            i = vx3Var.hashCode();
        }
        return i2 + i;
    }

    public String toString() {
        int i;
        KVariance kVariance = this.a;
        if (kVariance == null) {
            i = -1;
        } else {
            i = b.a[kVariance.ordinal()];
        }
        if (i != -1) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        return "out " + this.b;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return "in " + this.b;
            }
            return String.valueOf(this.b);
        }
        return "*";
    }
}
