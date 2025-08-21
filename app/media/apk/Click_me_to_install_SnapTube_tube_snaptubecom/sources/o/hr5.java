package o;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.KotlinNothingValueException;
import kotlinx.serialization.Polymorphic;
import kotlinx.serialization.PolymorphicSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.internal.EnumSerializer;
/* loaded from: classes5.dex */
public abstract class hr5 {
    public static final Object a(Class cls) {
        try {
            Field declaredField = cls.getDeclaredField("Companion");
            declaredField.setAccessible(true);
            return declaredField.get(null);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final ux3 b(ex3 ex3Var) {
        cr3.f(ex3Var, "<this>");
        return d(ex3Var, new ux3[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0083 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final o.ux3 c(java.lang.Class r8, o.ux3... r9) {
        /*
            java.lang.String r0 = "<this>"
            o.cr3.f(r8, r0)
            java.lang.String r0 = "args"
            o.cr3.f(r9, r0)
            boolean r0 = r8.isEnum()
            if (r0 == 0) goto L1b
            boolean r0 = j(r8)
            if (r0 == 0) goto L1b
            o.ux3 r8 = e(r8)
            return r8
        L1b:
            boolean r0 = r8.isInterface()
            if (r0 == 0) goto L28
            o.ux3 r0 = g(r8)
            if (r0 == 0) goto L28
            return r0
        L28:
            int r0 = r9.length
            java.lang.Object[] r9 = java.util.Arrays.copyOf(r9, r0)
            o.ux3[] r9 = (o.ux3[]) r9
            o.ux3 r9 = h(r8, r9)
            if (r9 == 0) goto L36
            return r9
        L36:
            o.ux3 r9 = f(r8)
            if (r9 == 0) goto L3d
            return r9
        L3d:
            r9 = 0
            java.lang.Class[] r0 = r8.getDeclaredClasses()     // Catch: java.lang.NoSuchFieldException -> L64
            java.lang.String r1 = "declaredClasses"
            o.cr3.e(r0, r1)     // Catch: java.lang.NoSuchFieldException -> L64
            int r1 = r0.length     // Catch: java.lang.NoSuchFieldException -> L64
            r2 = 0
            r4 = r9
            r3 = 0
        L4b:
            if (r2 >= r1) goto L66
            r5 = r0[r2]     // Catch: java.lang.NoSuchFieldException -> L64
            java.lang.String r6 = r5.getSimpleName()     // Catch: java.lang.NoSuchFieldException -> L64
            java.lang.String r7 = "$serializer"
            boolean r6 = o.cr3.a(r6, r7)     // Catch: java.lang.NoSuchFieldException -> L64
            if (r6 == 0) goto L61
            if (r3 == 0) goto L5f
        L5d:
            r4 = r9
            goto L69
        L5f:
            r3 = 1
            r4 = r5
        L61:
            int r2 = r2 + 1
            goto L4b
        L64:
            goto L80
        L66:
            if (r3 != 0) goto L69
            goto L5d
        L69:
            if (r4 == 0) goto L78
            java.lang.String r0 = "INSTANCE"
            java.lang.reflect.Field r0 = r4.getField(r0)     // Catch: java.lang.NoSuchFieldException -> L64
            if (r0 == 0) goto L78
            java.lang.Object r0 = r0.get(r9)     // Catch: java.lang.NoSuchFieldException -> L64
            goto L79
        L78:
            r0 = r9
        L79:
            boolean r1 = r0 instanceof o.ux3     // Catch: java.lang.NoSuchFieldException -> L64
            if (r1 == 0) goto L80
            o.ux3 r0 = (o.ux3) r0     // Catch: java.lang.NoSuchFieldException -> L64
            goto L81
        L80:
            r0 = r9
        L81:
            if (r0 == 0) goto L84
            return r0
        L84:
            boolean r0 = k(r8)
            if (r0 == 0) goto L93
            kotlinx.serialization.PolymorphicSerializer r9 = new kotlinx.serialization.PolymorphicSerializer
            o.ex3 r8 = o.bx3.c(r8)
            r9.<init>(r8)
        L93:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: o.hr5.c(java.lang.Class, o.ux3[]):o.ux3");
    }

    public static final ux3 d(ex3 ex3Var, ux3... ux3VarArr) {
        cr3.f(ex3Var, "<this>");
        cr3.f(ux3VarArr, "args");
        return c(bx3.a(ex3Var), (ux3[]) Arrays.copyOf(ux3VarArr, ux3VarArr.length));
    }

    public static final ux3 e(Class cls) {
        Object[] enumConstants = cls.getEnumConstants();
        String canonicalName = cls.getCanonicalName();
        cr3.e(canonicalName, "canonicalName");
        cr3.d(enumConstants, "null cannot be cast to non-null type kotlin.Array<out kotlin.Enum<*>>");
        return new EnumSerializer(canonicalName, (Enum[]) enumConstants);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003d, code lost:
        if (r5 == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0084, code lost:
        if (r4 == false) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final o.ux3 f(java.lang.Class r11) {
        /*
            java.lang.reflect.Field[] r0 = r11.getDeclaredFields()
            java.lang.String r1 = "declaredFields"
            o.cr3.e(r0, r1)
            int r1 = r0.length
            r2 = 0
            r3 = 0
            r6 = r2
            r4 = 0
            r5 = 0
        Lf:
            r7 = 1
            if (r4 >= r1) goto L3d
            r8 = r0[r4]
            java.lang.String r9 = r8.getName()
            java.lang.String r10 = "INSTANCE"
            boolean r9 = o.cr3.a(r9, r10)
            if (r9 == 0) goto L3a
            java.lang.Class r9 = r8.getType()
            boolean r9 = o.cr3.a(r9, r11)
            if (r9 == 0) goto L3a
            int r9 = r8.getModifiers()
            boolean r9 = java.lang.reflect.Modifier.isStatic(r9)
            if (r9 == 0) goto L3a
            if (r5 == 0) goto L38
        L36:
            r6 = r2
            goto L40
        L38:
            r6 = r8
            r5 = 1
        L3a:
            int r4 = r4 + 1
            goto Lf
        L3d:
            if (r5 != 0) goto L40
            goto L36
        L40:
            if (r6 != 0) goto L43
            return r2
        L43:
            java.lang.Object r0 = r6.get(r2)
            java.lang.reflect.Method[] r11 = r11.getMethods()
            java.lang.String r1 = "methods"
            o.cr3.e(r11, r1)
            int r1 = r11.length
            r5 = r2
            r4 = 0
        L53:
            if (r3 >= r1) goto L84
            r6 = r11[r3]
            java.lang.String r8 = r6.getName()
            java.lang.String r9 = "serializer"
            boolean r8 = o.cr3.a(r8, r9)
            if (r8 == 0) goto L81
            java.lang.Class[] r8 = r6.getParameterTypes()
            java.lang.String r9 = "it.parameterTypes"
            o.cr3.e(r8, r9)
            int r8 = r8.length
            if (r8 != 0) goto L81
            java.lang.Class r8 = r6.getReturnType()
            java.lang.Class<o.ux3> r9 = o.ux3.class
            boolean r8 = o.cr3.a(r8, r9)
            if (r8 == 0) goto L81
            if (r4 == 0) goto L7f
        L7d:
            r5 = r2
            goto L87
        L7f:
            r5 = r6
            r4 = 1
        L81:
            int r3 = r3 + 1
            goto L53
        L84:
            if (r4 != 0) goto L87
            goto L7d
        L87:
            if (r5 != 0) goto L8a
            return r2
        L8a:
            java.lang.Object r11 = r5.invoke(r0, r2)
            boolean r0 = r11 instanceof o.ux3
            if (r0 == 0) goto L95
            r2 = r11
            o.ux3 r2 = (o.ux3) r2
        L95:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: o.hr5.f(java.lang.Class):o.ux3");
    }

    public static final ux3 g(Class cls) {
        Serializable serializable = (Serializable) cls.getAnnotation(Serializable.class);
        if (serializable != null && !cr3.a(ve6.b(serializable.with()), ve6.b(PolymorphicSerializer.class))) {
            return null;
        }
        return new PolymorphicSerializer(bx3.c(cls));
    }

    public static final ux3 h(Class cls, ux3... ux3VarArr) {
        Class[] clsArr;
        Object a = a(cls);
        if (a == null) {
            return null;
        }
        try {
            if (ux3VarArr.length == 0) {
                clsArr = new Class[0];
            } else {
                int length = ux3VarArr.length;
                Class[] clsArr2 = new Class[length];
                for (int i = 0; i < length; i++) {
                    clsArr2[i] = ux3.class;
                }
                clsArr = clsArr2;
            }
            Object invoke = a.getClass().getDeclaredMethod("serializer", (Class[]) Arrays.copyOf(clsArr, clsArr.length)).invoke(a, Arrays.copyOf(ux3VarArr, ux3VarArr.length));
            if (!(invoke instanceof ux3)) {
                return null;
            }
            return (ux3) invoke;
        } catch (NoSuchMethodException unused) {
            return null;
        } catch (InvocationTargetException e) {
            Throwable cause = e.getCause();
            if (cause != null) {
                String message = cause.getMessage();
                if (message == null) {
                    message = e.getMessage();
                }
                throw new InvocationTargetException(cause, message);
            }
            throw e;
        }
    }

    public static final boolean i(Object obj, ex3 ex3Var) {
        cr3.f(obj, "<this>");
        cr3.f(ex3Var, "kclass");
        return bx3.b(ex3Var).isInstance(obj);
    }

    public static final boolean j(Class cls) {
        if (cls.getAnnotation(Serializable.class) == null && cls.getAnnotation(Polymorphic.class) == null) {
            return true;
        }
        return false;
    }

    public static final boolean k(Class cls) {
        if (cls.getAnnotation(Polymorphic.class) != null) {
            return true;
        }
        Serializable serializable = (Serializable) cls.getAnnotation(Serializable.class);
        if (serializable != null && cr3.a(ve6.b(serializable.with()), ve6.b(PolymorphicSerializer.class))) {
            return true;
        }
        return false;
    }

    public static final boolean l(ex3 ex3Var) {
        cr3.f(ex3Var, "rootClass");
        return bx3.a(ex3Var).isArray();
    }

    public static final Void m(ex3 ex3Var) {
        cr3.f(ex3Var, "<this>");
        kr5.d(ex3Var);
        throw new KotlinNothingValueException();
    }

    public static final Void n(Class cls) {
        cr3.f(cls, "<this>");
        throw new SerializationException("Serializer for class '" + cls.getSimpleName() + "' is not found.\nMark the class as @Serializable or provide the serializer explicitly.");
    }

    public static final Object[] o(ArrayList arrayList, ex3 ex3Var) {
        cr3.f(arrayList, "<this>");
        cr3.f(ex3Var, "eClass");
        Object newInstance = Array.newInstance(bx3.a(ex3Var), arrayList.size());
        cr3.d(newInstance, "null cannot be cast to non-null type kotlin.Array<E of kotlinx.serialization.internal.PlatformKt.toNativeArrayImpl>");
        Object[] array = arrayList.toArray((Object[]) newInstance);
        cr3.e(array, "toArray(java.lang.reflec….java, size) as Array<E>)");
        return array;
    }
}
