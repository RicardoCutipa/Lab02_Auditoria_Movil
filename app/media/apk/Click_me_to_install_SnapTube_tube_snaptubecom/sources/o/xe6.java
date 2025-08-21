package o;

import java.util.List;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference0;
import kotlin.jvm.internal.MutablePropertyReference1;
import kotlin.jvm.internal.PropertyReference0;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.TypeReference;
/* loaded from: classes5.dex */
public class xe6 {
    public ex3 b(Class cls) {
        return new fp0(cls);
    }

    public gx3 c(Class cls, String str) {
        return new al5(cls, str);
    }

    public vx3 d(vx3 vx3Var) {
        TypeReference typeReference = (TypeReference) vx3Var;
        return new TypeReference(vx3Var.b(), vx3Var.e(), typeReference.j(), typeReference.i() | 2);
    }

    public String i(Lambda lambda) {
        return j(lambda);
    }

    public String j(vv2 vv2Var) {
        String obj = vv2Var.getClass().getGenericInterfaces()[0].toString();
        if (obj.startsWith("kotlin.jvm.functions.")) {
            return obj.substring(21);
        }
        return obj;
    }

    public vx3 k(fx3 fx3Var, List list, boolean z) {
        return new TypeReference(fx3Var, list, z);
    }

    public hx3 a(FunctionReference functionReference) {
        return functionReference;
    }

    public ox3 e(MutablePropertyReference0 mutablePropertyReference0) {
        return mutablePropertyReference0;
    }

    public px3 f(MutablePropertyReference1 mutablePropertyReference1) {
        return mutablePropertyReference1;
    }

    public sx3 g(PropertyReference0 propertyReference0) {
        return propertyReference0;
    }

    public tx3 h(PropertyReference1 propertyReference1) {
        return propertyReference1;
    }
}
