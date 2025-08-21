package kotlinx.serialization.internal;

import kotlin.b;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import o.cr3;
import o.cr7;
import o.i14;
import o.j37;
import o.kr5;
import o.l37;
import o.o37;
import o.tu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public final class EnumDescriptor extends PluginGeneratedSerialDescriptor {
    public final o37 m;
    public final i14 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnumDescriptor(final String str, final int i) {
        super(str, null, i, 2, null);
        cr3.f(str, "name");
        this.m = o37.b.a;
        this.n = b.b(new tu2() { // from class: kotlinx.serialization.internal.EnumDescriptor$elementDescriptors$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final j37[] invoke() {
                int i2 = i;
                j37[] j37VarArr = new j37[i2];
                for (int i3 = 0; i3 < i2; i3++) {
                    j37VarArr[i3] = SerialDescriptorsKt.d(str + '.' + this.f(i3), cr7.d.a, new j37[0], null, 8, null);
                }
                return j37VarArr;
            }
        });
    }

    @Override // kotlinx.serialization.internal.PluginGeneratedSerialDescriptor, o.j37
    public o37 d() {
        return this.m;
    }

    @Override // kotlinx.serialization.internal.PluginGeneratedSerialDescriptor
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof j37)) {
            return false;
        }
        j37 j37Var = (j37) obj;
        if (j37Var.d() == o37.b.a && cr3.a(i(), j37Var.i()) && cr3.a(kr5.a(this), kr5.a(j37Var))) {
            return true;
        }
        return false;
    }

    @Override // kotlinx.serialization.internal.PluginGeneratedSerialDescriptor, o.j37
    public j37 h(int i) {
        return r()[i];
    }

    @Override // kotlinx.serialization.internal.PluginGeneratedSerialDescriptor
    public int hashCode() {
        int i;
        int hashCode = i().hashCode();
        int i2 = 1;
        for (String str : l37.b(this)) {
            int i3 = i2 * 31;
            if (str != null) {
                i = str.hashCode();
            } else {
                i = 0;
            }
            i2 = i3 + i;
        }
        return (hashCode * 31) + i2;
    }

    public final j37[] r() {
        return (j37[]) this.n.getValue();
    }

    @Override // kotlinx.serialization.internal.PluginGeneratedSerialDescriptor
    public String toString() {
        Iterable b = l37.b(this);
        return CollectionsKt___CollectionsKt.i0(b, ", ", i() + '(', ")", 0, null, null, 56, null);
    }
}
