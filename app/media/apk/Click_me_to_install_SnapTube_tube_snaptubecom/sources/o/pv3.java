package o;

import java.util.List;
import java.util.Map;
import kotlinx.serialization.json.JsonElementSerializer;
import kotlinx.serialization.json.JsonObject;
/* loaded from: classes5.dex */
public final class pv3 implements ux3 {
    public static final pv3 a = new pv3();
    public static final j37 b = a.b;

    /* loaded from: classes5.dex */
    public static final class a implements j37 {
        public static final a b = new a();
        public static final String c = "kotlinx.serialization.json.JsonObject";
        public final /* synthetic */ j37 a = ae0.k(ae0.D(zp7.a), JsonElementSerializer.a).getDescriptor();

        @Override // o.j37
        public boolean b() {
            return this.a.b();
        }

        @Override // o.j37
        public int c(String str) {
            cr3.f(str, "name");
            return this.a.c(str);
        }

        @Override // o.j37
        public o37 d() {
            return this.a.d();
        }

        @Override // o.j37
        public int e() {
            return this.a.e();
        }

        @Override // o.j37
        public String f(int i) {
            return this.a.f(i);
        }

        @Override // o.j37
        public List g(int i) {
            return this.a.g(i);
        }

        @Override // o.j37
        public List getAnnotations() {
            return this.a.getAnnotations();
        }

        @Override // o.j37
        public j37 h(int i) {
            return this.a.h(i);
        }

        @Override // o.j37
        public String i() {
            return c;
        }

        @Override // o.j37
        public boolean isInline() {
            return this.a.isInline();
        }

        @Override // o.j37
        public boolean j(int i) {
            return this.a.j(i);
        }
    }

    @Override // o.vk1
    /* renamed from: a */
    public JsonObject deserialize(le1 le1Var) {
        cr3.f(le1Var, "decoder");
        dv3.g(le1Var);
        return new JsonObject((Map) ae0.k(ae0.D(zp7.a), JsonElementSerializer.a).deserialize(le1Var));
    }

    @Override // o.t37
    /* renamed from: b */
    public void serialize(g32 g32Var, JsonObject jsonObject) {
        cr3.f(g32Var, "encoder");
        cr3.f(jsonObject, "value");
        dv3.h(g32Var);
        ae0.k(ae0.D(zp7.a), JsonElementSerializer.a).serialize(g32Var, jsonObject);
    }

    @Override // o.ux3, o.t37, o.vk1
    public j37 getDescriptor() {
        return b;
    }
}
