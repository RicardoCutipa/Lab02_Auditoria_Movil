package o;

import kotlinx.serialization.json.internal.WriteMode;
/* loaded from: classes5.dex */
public abstract class nu3 implements aq7 {
    public static final a d = new a(null);
    public final ru3 a;
    public final e47 b;
    public final uk1 c;

    /* loaded from: classes5.dex */
    public static final class a extends nu3 {
        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }

        public a() {
            super(new ru3(false, false, false, false, false, false, null, false, false, null, false, false, 4095, null), f47.a(), null);
        }
    }

    public /* synthetic */ nu3(ru3 ru3Var, e47 e47Var, nf1 nf1Var) {
        this(ru3Var, e47Var);
    }

    @Override // o.n37
    public e47 a() {
        return this.b;
    }

    @Override // o.aq7
    public final Object b(vk1 vk1Var, String str) {
        cr3.f(vk1Var, "deserializer");
        cr3.f(str, "string");
        bq7 bq7Var = new bq7(str);
        Object C = new tp7(this, WriteMode.OBJ, bq7Var, vk1Var.getDescriptor(), null).C(vk1Var);
        bq7Var.w();
        return C;
    }

    @Override // o.aq7
    public final String c(t37 t37Var, Object obj) {
        cr3.f(t37Var, "serializer");
        ew3 ew3Var = new ew3();
        try {
            dw3.a(this, ew3Var, t37Var, obj);
            return ew3Var.toString();
        } finally {
            ew3Var.g();
        }
    }

    public final Object d(vk1 vk1Var, kotlinx.serialization.json.b bVar) {
        cr3.f(vk1Var, "deserializer");
        cr3.f(bVar, "element");
        return k98.a(this, bVar, vk1Var);
    }

    public final ru3 e() {
        return this.a;
    }

    public final uk1 f() {
        return this.c;
    }

    public nu3(ru3 ru3Var, e47 e47Var) {
        this.a = ru3Var;
        this.b = e47Var;
        this.c = new uk1();
    }
}
