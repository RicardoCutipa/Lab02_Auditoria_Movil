package o;

import java.util.Arrays;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
/* loaded from: classes5.dex */
public final class hm3 extends PluginGeneratedSerialDescriptor {
    public final boolean m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hm3(String str, zw2 zw2Var) {
        super(str, zw2Var, 1);
        cr3.f(str, "name");
        cr3.f(zw2Var, "generatedSerializer");
        this.m = true;
    }

    @Override // kotlinx.serialization.internal.PluginGeneratedSerialDescriptor
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof hm3) {
            j37 j37Var = (j37) obj;
            if (cr3.a(i(), j37Var.i())) {
                hm3 hm3Var = (hm3) obj;
                if (hm3Var.isInline() && Arrays.equals(p(), hm3Var.p()) && e() == j37Var.e()) {
                    int e = e();
                    for (int i = 0; i < e; i++) {
                        if (cr3.a(h(i).i(), j37Var.h(i).i()) && cr3.a(h(i).d(), j37Var.h(i).d())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // kotlinx.serialization.internal.PluginGeneratedSerialDescriptor
    public int hashCode() {
        return super.hashCode() * 31;
    }

    @Override // kotlinx.serialization.internal.PluginGeneratedSerialDescriptor, o.j37
    public boolean isInline() {
        return this.m;
    }
}
