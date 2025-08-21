package o;

import io.intercom.android.sdk.views.holder.AttributeType;
import net.pubnative.library.request.PubnativeRequest;
/* loaded from: classes5.dex */
public abstract class bx3 {
    public static final Class a(ex3 ex3Var) {
        cr3.f(ex3Var, "<this>");
        Class c = ((cp0) ex3Var).c();
        cr3.d(c, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return c;
    }

    public static final Class b(ex3 ex3Var) {
        cr3.f(ex3Var, "<this>");
        Class c = ((cp0) ex3Var).c();
        if (!c.isPrimitive()) {
            cr3.d(c, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
            return c;
        }
        String name = c.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (name.equals("double")) {
                    c = Double.class;
                    break;
                }
                break;
            case 104431:
                if (name.equals("int")) {
                    c = Integer.class;
                    break;
                }
                break;
            case 3039496:
                if (name.equals("byte")) {
                    c = Byte.class;
                    break;
                }
                break;
            case 3052374:
                if (name.equals("char")) {
                    c = Character.class;
                    break;
                }
                break;
            case 3327612:
                if (name.equals(PubnativeRequest.Parameters.LONG)) {
                    c = Long.class;
                    break;
                }
                break;
            case 3625364:
                if (name.equals("void")) {
                    c = Void.class;
                    break;
                }
                break;
            case 64711720:
                if (name.equals(AttributeType.BOOLEAN)) {
                    c = Boolean.class;
                    break;
                }
                break;
            case 97526364:
                if (name.equals(AttributeType.FLOAT)) {
                    c = Float.class;
                    break;
                }
                break;
            case 109413500:
                if (name.equals("short")) {
                    c = Short.class;
                    break;
                }
                break;
        }
        cr3.d(c, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
        return c;
    }

    public static final ex3 c(Class cls) {
        cr3.f(cls, "<this>");
        return ve6.b(cls);
    }
}
