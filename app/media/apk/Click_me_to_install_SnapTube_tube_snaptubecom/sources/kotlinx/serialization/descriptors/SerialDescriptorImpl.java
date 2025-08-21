package kotlinx.serialization.descriptors;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.b;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.d;
import o.ca8;
import o.cr3;
import o.gp0;
import o.i14;
import o.j37;
import o.kr5;
import o.mx5;
import o.o37;
import o.pl3;
import o.pp3;
import o.tb6;
import o.tu2;
import o.vu2;
import o.wu0;
import o.zf0;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public final class SerialDescriptorImpl implements j37, zf0 {
    public final String a;
    public final o37 b;
    public final int c;
    public final List d;
    public final Set e;
    public final String[] f;
    public final j37[] g;
    public final List[] h;
    public final boolean[] i;
    public final Map j;
    public final j37[] k;
    public final i14 l;

    public SerialDescriptorImpl(String str, o37 o37Var, int i, List list, gp0 gp0Var) {
        cr3.f(str, "serialName");
        cr3.f(o37Var, "kind");
        cr3.f(list, "typeParameters");
        cr3.f(gp0Var, "builder");
        this.a = str;
        this.b = o37Var;
        this.c = i;
        this.d = gp0Var.c();
        this.e = CollectionsKt___CollectionsKt.H0(gp0Var.f());
        Object[] array = gp0Var.f().toArray(new String[0]);
        cr3.d(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        String[] strArr = (String[]) array;
        this.f = strArr;
        this.g = kr5.b(gp0Var.e());
        Object[] array2 = gp0Var.d().toArray(new List[0]);
        cr3.d(array2, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        this.h = (List[]) array2;
        this.i = CollectionsKt___CollectionsKt.E0(gp0Var.g());
        Iterable<pl3> X = ArraysKt___ArraysKt.X(strArr);
        ArrayList arrayList = new ArrayList(wu0.t(X, 10));
        for (pl3 pl3Var : X) {
            arrayList.add(ca8.a(pl3Var.b(), Integer.valueOf(pl3Var.a())));
        }
        this.j = d.o(arrayList);
        this.k = kr5.b(list);
        this.l = b.b(new tu2() { // from class: kotlinx.serialization.descriptors.SerialDescriptorImpl$_hashCode$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Integer invoke() {
                j37[] j37VarArr;
                SerialDescriptorImpl serialDescriptorImpl = SerialDescriptorImpl.this;
                j37VarArr = serialDescriptorImpl.k;
                return Integer.valueOf(mx5.a(serialDescriptorImpl, j37VarArr));
            }
        });
    }

    @Override // o.zf0
    public Set a() {
        return this.e;
    }

    @Override // o.j37
    public boolean b() {
        return j37.a.c(this);
    }

    @Override // o.j37
    public int c(String str) {
        cr3.f(str, "name");
        Integer num = (Integer) this.j.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // o.j37
    public o37 d() {
        return this.b;
    }

    @Override // o.j37
    public int e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SerialDescriptorImpl) {
            j37 j37Var = (j37) obj;
            if (cr3.a(i(), j37Var.i()) && Arrays.equals(this.k, ((SerialDescriptorImpl) obj).k) && e() == j37Var.e()) {
                int e = e();
                for (int i = 0; i < e; i++) {
                    if (cr3.a(h(i).i(), j37Var.h(i).i()) && cr3.a(h(i).d(), j37Var.h(i).d())) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // o.j37
    public String f(int i) {
        return this.f[i];
    }

    @Override // o.j37
    public List g(int i) {
        return this.h[i];
    }

    @Override // o.j37
    public List getAnnotations() {
        return this.d;
    }

    @Override // o.j37
    public j37 h(int i) {
        return this.g[i];
    }

    public int hashCode() {
        return l();
    }

    @Override // o.j37
    public String i() {
        return this.a;
    }

    @Override // o.j37
    public boolean isInline() {
        return j37.a.b(this);
    }

    @Override // o.j37
    public boolean j(int i) {
        return this.i[i];
    }

    public final int l() {
        return ((Number) this.l.getValue()).intValue();
    }

    public String toString() {
        pp3 p = tb6.p(0, e());
        return CollectionsKt___CollectionsKt.i0(p, ", ", i() + '(', ")", 0, null, new vu2() { // from class: kotlinx.serialization.descriptors.SerialDescriptorImpl$toString$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }

            @NotNull
            public final CharSequence invoke(int i) {
                return SerialDescriptorImpl.this.f(i) + ": " + SerialDescriptorImpl.this.h(i).i();
            }
        }, 24, null);
    }
}
