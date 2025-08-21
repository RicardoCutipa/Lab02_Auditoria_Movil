package kotlin.jvm.internal;

import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.reflect.KVariance;
import o.bx3;
import o.cr3;
import o.ex3;
import o.fx3;
import o.nf1;
import o.vu2;
import o.vx3;
import o.wx3;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public final class TypeReference implements vx3 {
    public static final a e = new a(null);
    public final fx3 a;
    public final List b;
    public final vx3 c;
    public final int d;

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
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

    public TypeReference(fx3 fx3Var, List list, vx3 vx3Var, int i) {
        cr3.f(fx3Var, "classifier");
        cr3.f(list, "arguments");
        this.a = fx3Var;
        this.b = list;
        this.c = vx3Var;
        this.d = i;
    }

    @Override // o.vx3
    public boolean a() {
        if ((this.d & 1) != 0) {
            return true;
        }
        return false;
    }

    @Override // o.vx3
    public fx3 b() {
        return this.a;
    }

    @Override // o.vx3
    public List e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj instanceof TypeReference) {
            TypeReference typeReference = (TypeReference) obj;
            if (cr3.a(b(), typeReference.b()) && cr3.a(e(), typeReference.e()) && cr3.a(this.c, typeReference.c) && this.d == typeReference.d) {
                return true;
            }
        }
        return false;
    }

    public final String f(wx3 wx3Var) {
        TypeReference typeReference;
        String valueOf;
        if (wx3Var.b() == null) {
            return "*";
        }
        vx3 a2 = wx3Var.a();
        if (a2 instanceof TypeReference) {
            typeReference = (TypeReference) a2;
        } else {
            typeReference = null;
        }
        if (typeReference == null || (valueOf = typeReference.g(true)) == null) {
            valueOf = String.valueOf(wx3Var.a());
        }
        int i = b.a[wx3Var.b().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return "out " + valueOf;
                }
                throw new NoWhenBranchMatchedException();
            }
            return "in " + valueOf;
        }
        return valueOf;
    }

    public final String g(boolean z) {
        ex3 ex3Var;
        String name;
        String i0;
        fx3 b2 = b();
        Class cls = null;
        if (b2 instanceof ex3) {
            ex3Var = (ex3) b2;
        } else {
            ex3Var = null;
        }
        if (ex3Var != null) {
            cls = bx3.a(ex3Var);
        }
        if (cls == null) {
            name = b().toString();
        } else if ((this.d & 4) != 0) {
            name = "kotlin.Nothing";
        } else if (cls.isArray()) {
            name = h(cls);
        } else if (z && cls.isPrimitive()) {
            fx3 b3 = b();
            cr3.d(b3, "null cannot be cast to non-null type kotlin.reflect.KClass<*>");
            name = bx3.b((ex3) b3).getName();
        } else {
            name = cls.getName();
        }
        String str = "";
        if (e().isEmpty()) {
            i0 = "";
        } else {
            i0 = CollectionsKt___CollectionsKt.i0(e(), ", ", "<", ">", 0, null, new vu2() { // from class: kotlin.jvm.internal.TypeReference$asString$args$1
                {
                    super(1);
                }

                @Override // o.vu2
                @NotNull
                public final CharSequence invoke(@NotNull wx3 wx3Var) {
                    String f;
                    cr3.f(wx3Var, "it");
                    f = TypeReference.this.f(wx3Var);
                    return f;
                }
            }, 24, null);
        }
        if (a()) {
            str = "?";
        }
        String str2 = name + i0 + str;
        vx3 vx3Var = this.c;
        if (vx3Var instanceof TypeReference) {
            String g = ((TypeReference) vx3Var).g(true);
            if (!cr3.a(g, str2)) {
                if (cr3.a(g, str2 + '?')) {
                    return str2 + '!';
                }
                return '(' + str2 + ".." + g + ')';
            }
            return str2;
        }
        return str2;
    }

    public final String h(Class cls) {
        if (cr3.a(cls, boolean[].class)) {
            return "kotlin.BooleanArray";
        }
        if (cr3.a(cls, char[].class)) {
            return "kotlin.CharArray";
        }
        if (cr3.a(cls, byte[].class)) {
            return "kotlin.ByteArray";
        }
        if (cr3.a(cls, short[].class)) {
            return "kotlin.ShortArray";
        }
        if (cr3.a(cls, int[].class)) {
            return "kotlin.IntArray";
        }
        if (cr3.a(cls, float[].class)) {
            return "kotlin.FloatArray";
        }
        if (cr3.a(cls, long[].class)) {
            return "kotlin.LongArray";
        }
        if (cr3.a(cls, double[].class)) {
            return "kotlin.DoubleArray";
        }
        return "kotlin.Array";
    }

    public int hashCode() {
        return (((b().hashCode() * 31) + e().hashCode()) * 31) + this.d;
    }

    public final int i() {
        return this.d;
    }

    public final vx3 j() {
        return this.c;
    }

    public String toString() {
        return g(false) + " (Kotlin reflection is not available)";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TypeReference(fx3 fx3Var, List list, boolean z) {
        this(fx3Var, list, null, z ? 1 : 0);
        cr3.f(fx3Var, "classifier");
        cr3.f(list, "arguments");
    }
}
