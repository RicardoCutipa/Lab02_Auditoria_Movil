package o;
/* loaded from: classes5.dex */
public final class jv3 extends kotlinx.serialization.json.c {
    public final boolean c;
    public final String d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jv3(Object obj, boolean z) {
        super(null);
        cr3.f(obj, "body");
        this.c = z;
        this.d = obj.toString();
    }

    @Override // kotlinx.serialization.json.c
    public String a() {
        return this.d;
    }

    public boolean b() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !cr3.a(ve6.b(jv3.class), ve6.b(obj.getClass()))) {
            return false;
        }
        jv3 jv3Var = (jv3) obj;
        if (b() == jv3Var.b() && cr3.a(a(), jv3Var.a())) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (b54.a(b()) * 31) + a().hashCode();
    }

    @Override // kotlinx.serialization.json.c
    public String toString() {
        if (b()) {
            StringBuilder sb = new StringBuilder();
            iq7.c(sb, a());
            String sb2 = sb.toString();
            cr3.e(sb2, "StringBuilder().apply(builderAction).toString()");
            return sb2;
        }
        return a();
    }
}
