package o;

import kotlin.KotlinNothingValueException;
import kotlinx.serialization.SerializationException;
/* loaded from: classes5.dex */
public abstract class g1 {
    public static final Void a(String str, ex3 ex3Var) {
        String str2;
        cr3.f(ex3Var, "baseClass");
        String str3 = "in the scope of '" + ex3Var.d() + '\'';
        if (str == null) {
            str2 = "Class discriminator was missing and no default polymorphic serializers were registered " + str3;
        } else {
            str2 = "Class '" + str + "' is not registered for polymorphic serialization " + str3 + ".\nMark the base class as 'sealed' or register the serializer explicitly.";
        }
        throw new SerializationException(str2);
    }

    public static final Void b(ex3 ex3Var, ex3 ex3Var2) {
        cr3.f(ex3Var, "subClass");
        cr3.f(ex3Var2, "baseClass");
        String d = ex3Var.d();
        if (d == null) {
            d = String.valueOf(ex3Var);
        }
        a(d, ex3Var2);
        throw new KotlinNothingValueException();
    }
}
