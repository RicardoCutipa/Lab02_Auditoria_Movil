package kotlinx.serialization.internal;

import java.util.Arrays;
import kotlin.b;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlinx.serialization.SerializationException;
import o.cr3;
import o.g32;
import o.i14;
import o.j37;
import o.le1;
import o.tu2;
import o.ux3;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public final class EnumSerializer implements ux3 {
    public final Enum[] a;
    public j37 b;
    public final i14 c;

    public EnumSerializer(final String str, Enum[] enumArr) {
        cr3.f(str, "serialName");
        cr3.f(enumArr, "values");
        this.a = enumArr;
        this.c = b.b(new tu2() { // from class: kotlinx.serialization.internal.EnumSerializer$descriptor$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final j37 invoke() {
                j37 j37Var;
                j37 c;
                j37Var = EnumSerializer.this.b;
                if (j37Var == null) {
                    c = EnumSerializer.this.c(str);
                    return c;
                }
                return j37Var;
            }
        });
    }

    public final j37 c(String str) {
        EnumDescriptor enumDescriptor = new EnumDescriptor(str, this.a.length);
        for (Enum r4 : this.a) {
            PluginGeneratedSerialDescriptor.m(enumDescriptor, r4.name(), false, 2, null);
        }
        return enumDescriptor;
    }

    @Override // o.vk1
    /* renamed from: d */
    public Enum deserialize(le1 le1Var) {
        cr3.f(le1Var, "decoder");
        int e = le1Var.e(getDescriptor());
        if (e >= 0) {
            Enum[] enumArr = this.a;
            if (e < enumArr.length) {
                return enumArr[e];
            }
        }
        throw new SerializationException(e + " is not among valid " + getDescriptor().i() + " enum values, values size is " + this.a.length);
    }

    @Override // o.t37
    /* renamed from: e */
    public void serialize(g32 g32Var, Enum r4) {
        cr3.f(g32Var, "encoder");
        cr3.f(r4, "value");
        int F = ArraysKt___ArraysKt.F(this.a, r4);
        if (F != -1) {
            g32Var.m(getDescriptor(), F);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(r4);
        sb.append(" is not a valid enum ");
        sb.append(getDescriptor().i());
        sb.append(", must be one of ");
        String arrays = Arrays.toString(this.a);
        cr3.e(arrays, "toString(this)");
        sb.append(arrays);
        throw new SerializationException(sb.toString());
    }

    @Override // o.ux3, o.t37, o.vk1
    public j37 getDescriptor() {
        return (j37) this.c.getValue();
    }

    public String toString() {
        return "kotlinx.serialization.internal.EnumSerializer<" + getDescriptor().i() + '>';
    }
}
