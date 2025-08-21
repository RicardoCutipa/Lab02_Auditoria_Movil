package o;

import o.cr7;
import o.o37;
/* loaded from: classes5.dex */
public final class a06 implements g47 {
    public final boolean a;
    public final String b;

    public a06(boolean z, String str) {
        cr3.f(str, "discriminator");
        this.a = z;
        this.b = str;
    }

    @Override // o.g47
    public void a(ex3 ex3Var, vu2 vu2Var) {
        cr3.f(ex3Var, "baseClass");
        cr3.f(vu2Var, "defaultDeserializerProvider");
    }

    @Override // o.g47
    public void b(ex3 ex3Var, vu2 vu2Var) {
        cr3.f(ex3Var, "baseClass");
        cr3.f(vu2Var, "defaultSerializerProvider");
    }

    @Override // o.g47
    public void c(ex3 ex3Var, ex3 ex3Var2, ux3 ux3Var) {
        cr3.f(ex3Var, "baseClass");
        cr3.f(ex3Var2, "actualClass");
        cr3.f(ux3Var, "actualSerializer");
        j37 descriptor = ux3Var.getDescriptor();
        e(descriptor, ex3Var2);
        if (!this.a) {
            d(descriptor, ex3Var2);
        }
    }

    public final void d(j37 j37Var, ex3 ex3Var) {
        int e = j37Var.e();
        for (int i = 0; i < e; i++) {
            String f = j37Var.f(i);
            if (cr3.a(f, this.b)) {
                throw new IllegalArgumentException("Polymorphic serializer for " + ex3Var + " has property '" + f + "' that conflicts with JSON class discriminator. You can either change class discriminator in JsonConfiguration, rename property with @SerialName annotation or fall back to array polymorphism");
            }
        }
    }

    public final void e(j37 j37Var, ex3 ex3Var) {
        o37 d = j37Var.d();
        if (!(d instanceof xz5) && !cr3.a(d, o37.a.a)) {
            if (this.a) {
                return;
            }
            if (!cr3.a(d, cr7.b.a) && !cr3.a(d, cr7.c.a) && !(d instanceof r36) && !(d instanceof o37.b)) {
                return;
            }
            throw new IllegalArgumentException("Serializer for " + ex3Var.d() + " of kind " + d + " cannot be serialized polymorphically with class discriminator.");
        }
        throw new IllegalArgumentException("Serializer for " + ex3Var.d() + " can't be registered as a subclass for polymorphic serialization because its kind " + d + " is not concrete. To work with multiple hierarchies, register it as a base class.");
    }
}
