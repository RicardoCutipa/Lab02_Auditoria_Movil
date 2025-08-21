package o;

import java.util.Arrays;
import java.util.Collections;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference0;
import kotlin.jvm.internal.MutablePropertyReference1;
import kotlin.jvm.internal.PropertyReference0;
import kotlin.jvm.internal.PropertyReference1;
/* loaded from: classes5.dex */
public class ve6 {
    public static final xe6 a;
    public static final ex3[] b;

    static {
        xe6 xe6Var = null;
        try {
            xe6Var = (xe6) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (xe6Var == null) {
            xe6Var = new xe6();
        }
        a = xe6Var;
        b = new ex3[0];
    }

    public static hx3 a(FunctionReference functionReference) {
        return a.a(functionReference);
    }

    public static ex3 b(Class cls) {
        return a.b(cls);
    }

    public static gx3 c(Class cls) {
        return a.c(cls, "");
    }

    public static gx3 d(Class cls, String str) {
        return a.c(cls, str);
    }

    public static vx3 e(vx3 vx3Var) {
        return a.d(vx3Var);
    }

    public static ox3 f(MutablePropertyReference0 mutablePropertyReference0) {
        return a.e(mutablePropertyReference0);
    }

    public static px3 g(MutablePropertyReference1 mutablePropertyReference1) {
        return a.f(mutablePropertyReference1);
    }

    public static sx3 h(PropertyReference0 propertyReference0) {
        return a.g(propertyReference0);
    }

    public static tx3 i(PropertyReference1 propertyReference1) {
        return a.h(propertyReference1);
    }

    public static String j(Lambda lambda) {
        return a.i(lambda);
    }

    public static String k(vv2 vv2Var) {
        return a.j(vv2Var);
    }

    public static vx3 l(Class cls) {
        return a.k(b(cls), Collections.emptyList(), false);
    }

    public static vx3 m(Class cls, wx3 wx3Var) {
        return a.k(b(cls), Collections.singletonList(wx3Var), false);
    }

    public static vx3 n(Class cls, wx3 wx3Var, wx3 wx3Var2) {
        return a.k(b(cls), Arrays.asList(wx3Var, wx3Var2), false);
    }
}
