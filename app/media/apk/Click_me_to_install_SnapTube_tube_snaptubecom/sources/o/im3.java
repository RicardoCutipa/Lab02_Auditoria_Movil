package o;

import o.zw2;
/* loaded from: classes5.dex */
public abstract class im3 {

    /* loaded from: classes5.dex */
    public static final class a implements zw2 {
        public final /* synthetic */ ux3 a;

        public a(ux3 ux3Var) {
            this.a = ux3Var;
        }

        @Override // o.zw2
        public ux3[] childSerializers() {
            return new ux3[]{this.a};
        }

        @Override // o.vk1
        public Object deserialize(le1 le1Var) {
            cr3.f(le1Var, "decoder");
            throw new IllegalStateException("unsupported".toString());
        }

        @Override // o.ux3, o.t37, o.vk1
        public j37 getDescriptor() {
            throw new IllegalStateException("unsupported".toString());
        }

        @Override // o.t37
        public void serialize(g32 g32Var, Object obj) {
            cr3.f(g32Var, "encoder");
            throw new IllegalStateException("unsupported".toString());
        }

        @Override // o.zw2
        public ux3[] typeParametersSerializers() {
            return zw2.a.a(this);
        }
    }

    public static final j37 a(String str, ux3 ux3Var) {
        cr3.f(str, "name");
        cr3.f(ux3Var, "primitiveSerializer");
        return new hm3(str, new a(ux3Var));
    }
}
