package o;

import java.util.List;
import java.util.Map;
/* loaded from: classes5.dex */
public final class p37 extends e47 {
    public final Map a;
    public final Map b;
    public final Map c;
    public final Map d;
    public final Map e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p37(Map map, Map map2, Map map3, Map map4, Map map5) {
        super(null);
        cr3.f(map, "class2ContextualFactory");
        cr3.f(map2, "polyBase2Serializers");
        cr3.f(map3, "polyBase2DefaultSerializerProvider");
        cr3.f(map4, "polyBase2NamedSerializers");
        cr3.f(map5, "polyBase2DefaultDeserializerProvider");
        this.a = map;
        this.b = map2;
        this.c = map3;
        this.d = map4;
        this.e = map5;
    }

    @Override // o.e47
    public void a(g47 g47Var) {
        cr3.f(g47Var, "collector");
        for (Map.Entry entry : this.a.entrySet()) {
            ex3 ex3Var = (ex3) entry.getKey();
            j58.a(entry.getValue());
        }
        for (Map.Entry entry2 : this.b.entrySet()) {
            ex3 ex3Var2 = (ex3) entry2.getKey();
            for (Map.Entry entry3 : ((Map) entry2.getValue()).entrySet()) {
                ex3 ex3Var3 = (ex3) entry3.getKey();
                ux3 ux3Var = (ux3) entry3.getValue();
                cr3.d(ex3Var2, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                cr3.d(ex3Var3, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                cr3.d(ux3Var, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
                g47Var.c(ex3Var2, ex3Var3, ux3Var);
            }
        }
        for (Map.Entry entry4 : this.c.entrySet()) {
            ex3 ex3Var4 = (ex3) entry4.getKey();
            vu2 vu2Var = (vu2) entry4.getValue();
            cr3.d(ex3Var4, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
            cr3.d(vu2Var, "null cannot be cast to non-null type kotlin.Function1<@[ParameterName(name = 'value')] kotlin.Any, kotlinx.serialization.SerializationStrategy<kotlin.Any>?>{ kotlinx.serialization.modules.SerializersModuleKt.PolymorphicSerializerProvider<kotlin.Any> }");
            g47Var.b(ex3Var4, (vu2) ma8.e(vu2Var, 1));
        }
        for (Map.Entry entry5 : this.e.entrySet()) {
            ex3 ex3Var5 = (ex3) entry5.getKey();
            vu2 vu2Var2 = (vu2) entry5.getValue();
            cr3.d(ex3Var5, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
            cr3.d(vu2Var2, "null cannot be cast to non-null type kotlin.Function1<@[ParameterName(name = 'className')] kotlin.String?, kotlinx.serialization.DeserializationStrategy<out kotlin.Any>?>{ kotlinx.serialization.modules.SerializersModuleKt.PolymorphicDeserializerProvider<out kotlin.Any> }");
            g47Var.a(ex3Var5, (vu2) ma8.e(vu2Var2, 1));
        }
    }

    @Override // o.e47
    public ux3 b(ex3 ex3Var, List list) {
        cr3.f(ex3Var, "kClass");
        cr3.f(list, "typeArgumentsSerializers");
        j58.a(this.a.get(ex3Var));
        return null;
    }

    @Override // o.e47
    public vk1 d(ex3 ex3Var, String str) {
        ux3 ux3Var;
        vu2 vu2Var;
        cr3.f(ex3Var, "baseClass");
        Map map = (Map) this.d.get(ex3Var);
        if (map != null) {
            ux3Var = (ux3) map.get(str);
        } else {
            ux3Var = null;
        }
        if (!(ux3Var instanceof ux3)) {
            ux3Var = null;
        }
        if (ux3Var != null) {
            return ux3Var;
        }
        Object obj = this.e.get(ex3Var);
        if (ma8.k(obj, 1)) {
            vu2Var = (vu2) obj;
        } else {
            vu2Var = null;
        }
        if (vu2Var == null) {
            return null;
        }
        return (vk1) vu2Var.invoke(str);
    }

    @Override // o.e47
    public t37 e(ex3 ex3Var, Object obj) {
        ux3 ux3Var;
        vu2 vu2Var;
        cr3.f(ex3Var, "baseClass");
        cr3.f(obj, "value");
        if (!hr5.i(obj, ex3Var)) {
            return null;
        }
        Map map = (Map) this.b.get(ex3Var);
        if (map != null) {
            ux3Var = (ux3) map.get(ve6.b(obj.getClass()));
        } else {
            ux3Var = null;
        }
        if (!(ux3Var instanceof t37)) {
            ux3Var = null;
        }
        if (ux3Var != null) {
            return ux3Var;
        }
        Object obj2 = this.c.get(ex3Var);
        if (ma8.k(obj2, 1)) {
            vu2Var = (vu2) obj2;
        } else {
            vu2Var = null;
        }
        if (vu2Var == null) {
            return null;
        }
        return (t37) vu2Var.invoke(obj);
    }
}
