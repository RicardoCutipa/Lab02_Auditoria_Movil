package o;

import kotlinx.serialization.internal.ObjectSerializer;
/* loaded from: classes5.dex */
public final class hd8 implements ux3 {
    public static final hd8 b = new hd8();
    public final /* synthetic */ ObjectSerializer a = new ObjectSerializer("kotlin.Unit", dd8.a);

    public void a(le1 le1Var) {
        cr3.f(le1Var, "decoder");
        this.a.deserialize(le1Var);
    }

    @Override // o.t37
    /* renamed from: b */
    public void serialize(g32 g32Var, dd8 dd8Var) {
        cr3.f(g32Var, "encoder");
        cr3.f(dd8Var, "value");
        this.a.serialize(g32Var, dd8Var);
    }

    @Override // o.vk1
    public /* bridge */ /* synthetic */ Object deserialize(le1 le1Var) {
        a(le1Var);
        return dd8.a;
    }

    @Override // o.ux3, o.t37, o.vk1
    public j37 getDescriptor() {
        return this.a.getDescriptor();
    }
}
