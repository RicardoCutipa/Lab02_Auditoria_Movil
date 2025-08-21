package kotlinx.serialization.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.LazyThreadSafetyMode;
import kotlin.b;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.d;
import o.cr3;
import o.cr7;
import o.i14;
import o.j37;
import o.kr5;
import o.mx5;
import o.nf1;
import o.o37;
import o.pp3;
import o.px5;
import o.tb6;
import o.tu2;
import o.ux3;
import o.vu0;
import o.vu2;
import o.zf0;
import o.zw2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public class PluginGeneratedSerialDescriptor implements j37, zf0 {
    public final String a;
    public final zw2 b;
    public final int c;
    public int d;
    public final String[] e;
    public final List[] f;
    public List g;
    public final boolean[] h;
    public Map i;
    public final i14 j;
    public final i14 k;
    public final i14 l;

    public PluginGeneratedSerialDescriptor(String str, zw2 zw2Var, int i) {
        cr3.f(str, "serialName");
        this.a = str;
        this.b = zw2Var;
        this.c = i;
        this.d = -1;
        String[] strArr = new String[i];
        for (int i2 = 0; i2 < i; i2++) {
            strArr[i2] = "[UNINITIALIZED]";
        }
        this.e = strArr;
        int i3 = this.c;
        this.f = new List[i3];
        this.h = new boolean[i3];
        this.i = d.g();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.j = b.a(lazyThreadSafetyMode, new tu2() { // from class: kotlinx.serialization.internal.PluginGeneratedSerialDescriptor$childSerializers$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final ux3[] invoke() {
                zw2 zw2Var2;
                ux3[] childSerializers;
                zw2Var2 = PluginGeneratedSerialDescriptor.this.b;
                return (zw2Var2 == null || (childSerializers = zw2Var2.childSerializers()) == null) ? px5.a : childSerializers;
            }
        });
        this.k = b.a(lazyThreadSafetyMode, new tu2() { // from class: kotlinx.serialization.internal.PluginGeneratedSerialDescriptor$typeParameterDescriptors$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final j37[] invoke() {
                zw2 zw2Var2;
                ArrayList arrayList;
                ux3[] typeParametersSerializers;
                zw2Var2 = PluginGeneratedSerialDescriptor.this.b;
                if (zw2Var2 == null || (typeParametersSerializers = zw2Var2.typeParametersSerializers()) == null) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(typeParametersSerializers.length);
                    for (ux3 ux3Var : typeParametersSerializers) {
                        arrayList.add(ux3Var.getDescriptor());
                    }
                }
                return kr5.b(arrayList);
            }
        });
        this.l = b.a(lazyThreadSafetyMode, new tu2() { // from class: kotlinx.serialization.internal.PluginGeneratedSerialDescriptor$_hashCode$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Integer invoke() {
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = PluginGeneratedSerialDescriptor.this;
                return Integer.valueOf(mx5.a(pluginGeneratedSerialDescriptor, pluginGeneratedSerialDescriptor.p()));
            }
        });
    }

    public static /* synthetic */ void m(PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor, String str, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                z = false;
            }
            pluginGeneratedSerialDescriptor.l(str, z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addElement");
    }

    private final int q() {
        return ((Number) this.l.getValue()).intValue();
    }

    @Override // o.zf0
    public Set a() {
        return this.i.keySet();
    }

    @Override // o.j37
    public boolean b() {
        return j37.a.c(this);
    }

    @Override // o.j37
    public int c(String str) {
        cr3.f(str, "name");
        Integer num = (Integer) this.i.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // o.j37
    public o37 d() {
        return cr7.a.a;
    }

    @Override // o.j37
    public final int e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PluginGeneratedSerialDescriptor) {
            j37 j37Var = (j37) obj;
            if (cr3.a(i(), j37Var.i()) && Arrays.equals(p(), ((PluginGeneratedSerialDescriptor) obj).p()) && e() == j37Var.e()) {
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
        return this.e[i];
    }

    @Override // o.j37
    public List g(int i) {
        List list = this.f[i];
        if (list == null) {
            return vu0.j();
        }
        return list;
    }

    @Override // o.j37
    public List getAnnotations() {
        List list = this.g;
        if (list == null) {
            return vu0.j();
        }
        return list;
    }

    @Override // o.j37
    public j37 h(int i) {
        return o()[i].getDescriptor();
    }

    public int hashCode() {
        return q();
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
        return this.h[i];
    }

    public final void l(String str, boolean z) {
        cr3.f(str, "name");
        String[] strArr = this.e;
        int i = this.d + 1;
        this.d = i;
        strArr[i] = str;
        this.h[i] = z;
        this.f[i] = null;
        if (i == this.c - 1) {
            this.i = n();
        }
    }

    public final Map n() {
        HashMap hashMap = new HashMap();
        int length = this.e.length;
        for (int i = 0; i < length; i++) {
            hashMap.put(this.e[i], Integer.valueOf(i));
        }
        return hashMap;
    }

    public final ux3[] o() {
        return (ux3[]) this.j.getValue();
    }

    public final j37[] p() {
        return (j37[]) this.k.getValue();
    }

    public String toString() {
        pp3 p = tb6.p(0, this.c);
        return CollectionsKt___CollectionsKt.i0(p, ", ", i() + '(', ")", 0, null, new vu2() { // from class: kotlinx.serialization.internal.PluginGeneratedSerialDescriptor$toString$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }

            @NotNull
            public final CharSequence invoke(int i) {
                return PluginGeneratedSerialDescriptor.this.f(i) + ": " + PluginGeneratedSerialDescriptor.this.h(i).i();
            }
        }, 24, null);
    }

    public /* synthetic */ PluginGeneratedSerialDescriptor(String str, zw2 zw2Var, int i, int i2, nf1 nf1Var) {
        this(str, (i2 & 2) != 0 ? null : zw2Var, i);
    }
}
