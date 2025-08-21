package kotlinx.serialization.internal;

import kotlin.Pair;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import o.ca8;
import o.cr3;
import o.dd8;
import o.gp0;
import o.j37;
import o.ny3;
import o.ux3;
import o.vu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public final class PairSerializer extends ny3 {
    public final j37 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PairSerializer(final ux3 ux3Var, final ux3 ux3Var2) {
        super(ux3Var, ux3Var2, null);
        cr3.f(ux3Var, "keySerializer");
        cr3.f(ux3Var2, "valueSerializer");
        this.c = SerialDescriptorsKt.b("kotlin.Pair", new j37[0], new vu2() { // from class: kotlinx.serialization.internal.PairSerializer$descriptor$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((gp0) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull gp0 gp0Var) {
                cr3.f(gp0Var, "$this$buildClassSerialDescriptor");
                gp0.b(gp0Var, "first", ux3.this.getDescriptor(), null, false, 12, null);
                gp0.b(gp0Var, "second", ux3Var2.getDescriptor(), null, false, 12, null);
            }
        });
    }

    @Override // o.ny3
    /* renamed from: d */
    public Object a(Pair pair) {
        cr3.f(pair, "<this>");
        return pair.getFirst();
    }

    @Override // o.ny3
    /* renamed from: e */
    public Object b(Pair pair) {
        cr3.f(pair, "<this>");
        return pair.getSecond();
    }

    @Override // o.ny3
    /* renamed from: f */
    public Pair c(Object obj, Object obj2) {
        return ca8.a(obj, obj2);
    }

    @Override // o.ux3, o.t37, o.vk1
    public j37 getDescriptor() {
        return this.c;
    }
}
