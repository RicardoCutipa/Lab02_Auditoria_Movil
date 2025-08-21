package o;

import java.util.Arrays;
import java.util.List;
import o.uv8;
/* loaded from: classes.dex */
public final class v78 {
    public static final a e = new a(null);
    public static final v78 f = new v78(0, vu0.j());
    public final int[] a;
    public final List b;
    public final int c;
    public final List d;

    /* loaded from: classes.dex */
    public static final class a {
        public a() {
        }

        public final v78 a() {
            return v78.f;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public v78(int[] iArr, List list, int i, List list2) {
        cr3.f(iArr, "originalPageOffsets");
        cr3.f(list, "data");
        this.a = iArr;
        this.b = list;
        this.c = i;
        this.d = list2;
        boolean z = false;
        if (!(iArr.length == 0)) {
            if ((list2 == null || list2.size() == list.size()) ? true : true) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("If originalIndices (size = ");
            List c = c();
            cr3.c(c);
            sb.append(c.size());
            sb.append(") is provided, it must be same length as data (size = ");
            sb.append(b().size());
            sb.append(')');
            throw new IllegalArgumentException(sb.toString().toString());
        }
        throw new IllegalArgumentException("originalPageOffsets cannot be empty when constructing TransformablePage".toString());
    }

    public final List b() {
        return this.b;
    }

    public final List c() {
        return this.d;
    }

    public final int d() {
        return this.c;
    }

    public final int[] e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            cls = null;
        } else {
            cls = obj.getClass();
        }
        if (!cr3.a(v78.class, cls)) {
            return false;
        }
        if (obj != null) {
            v78 v78Var = (v78) obj;
            if (Arrays.equals(this.a, v78Var.a) && cr3.a(this.b, v78Var.b) && this.c == v78Var.c && cr3.a(this.d, v78Var.d)) {
                return true;
            }
            return false;
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.paging.TransformablePage<*>");
    }

    public final uv8.a f(int i, int i2, int i3, int i4, int i5) {
        pp3 k;
        int i6 = this.c;
        List list = this.d;
        if (list != null && (k = vu0.k(list)) != null && k.i(i)) {
            i = ((Number) this.d.get(i)).intValue();
        }
        return new uv8.a(i6, i, i2, i3, i4, i5);
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = ((((Arrays.hashCode(this.a) * 31) + this.b.hashCode()) * 31) + this.c) * 31;
        List list = this.d;
        if (list == null) {
            hashCode = 0;
        } else {
            hashCode = list.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public String toString() {
        return "TransformablePage(originalPageOffsets=" + Arrays.toString(this.a) + ", data=" + this.b + ", hintOriginalPageOffset=" + this.c + ", hintOriginalIndices=" + this.d + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public v78(int i, List list) {
        this(new int[]{i}, list, i, null);
        cr3.f(list, "data");
    }
}
