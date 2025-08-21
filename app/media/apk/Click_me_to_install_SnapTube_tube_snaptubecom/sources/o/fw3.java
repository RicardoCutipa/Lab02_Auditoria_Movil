package o;

import kotlinx.serialization.json.internal.TreeJsonEncoderKt;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public abstract class fw3 implements ux3 {
    @NotNull
    private final ux3 tSerializer;

    public fw3(ux3 ux3Var) {
        cr3.f(ux3Var, "tSerializer");
        this.tSerializer = ux3Var;
    }

    @Override // o.vk1
    @NotNull
    public final Object deserialize(@NotNull le1 le1Var) {
        cr3.f(le1Var, "decoder");
        wu3 d = dv3.d(le1Var);
        return d.d().d(this.tSerializer, transformDeserialize(d.f()));
    }

    @Override // o.ux3, o.t37, o.vk1
    @NotNull
    public j37 getDescriptor() {
        return this.tSerializer.getDescriptor();
    }

    @Override // o.t37
    public final void serialize(@NotNull g32 g32Var, @NotNull Object obj) {
        cr3.f(g32Var, "encoder");
        cr3.f(obj, "value");
        ev3 e = dv3.e(g32Var);
        e.B(transformSerialize(TreeJsonEncoderKt.c(e.d(), obj, this.tSerializer)));
    }

    public abstract kotlinx.serialization.json.b transformDeserialize(kotlinx.serialization.json.b bVar);

    @NotNull
    public kotlinx.serialization.json.b transformSerialize(@NotNull kotlinx.serialization.json.b bVar) {
        cr3.f(bVar, "element");
        return bVar;
    }
}
