package o;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.ArraysKt___ArraysKt;
/* loaded from: classes5.dex */
public abstract /* synthetic */ class c47 {
    public static final ux3 a(e47 e47Var, GenericArrayType genericArrayType, boolean z) {
        ux3 e;
        ex3 ex3Var;
        Type genericComponentType = genericArrayType.getGenericComponentType();
        if (genericComponentType instanceof WildcardType) {
            Type[] upperBounds = ((WildcardType) genericComponentType).getUpperBounds();
            cr3.e(upperBounds, "it.upperBounds");
            genericComponentType = (Type) ArraysKt___ArraysKt.x(upperBounds);
        }
        cr3.e(genericComponentType, "eType");
        if (z) {
            e = b47.b(e47Var, genericComponentType);
        } else {
            e = b47.e(e47Var, genericComponentType);
            if (e == null) {
                return null;
            }
        }
        if (genericComponentType instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) genericComponentType).getRawType();
            cr3.d(rawType, "null cannot be cast to non-null type java.lang.Class<*>");
            ex3Var = bx3.c((Class) rawType);
        } else if (genericComponentType instanceof ex3) {
            ex3Var = (ex3) genericComponentType;
        } else {
            throw new IllegalStateException("unsupported type in GenericArray: " + ve6.b(genericComponentType.getClass()));
        }
        cr3.d(ex3Var, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
        ux3 a = ae0.a(ex3Var, e);
        cr3.d(a, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
        return a;
    }

    public static final Class b(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            cr3.e(rawType, "it.rawType");
            return b(rawType);
        } else if (type instanceof WildcardType) {
            Type[] upperBounds = ((WildcardType) type).getUpperBounds();
            cr3.e(upperBounds, "it.upperBounds");
            Object x = ArraysKt___ArraysKt.x(upperBounds);
            cr3.e(x, "it.upperBounds.first()");
            return b((Type) x);
        } else if (type instanceof GenericArrayType) {
            Type genericComponentType = ((GenericArrayType) type).getGenericComponentType();
            cr3.e(genericComponentType, "it.genericComponentType");
            return b(genericComponentType);
        } else {
            throw new IllegalArgumentException("typeToken should be an instance of Class<?>, GenericArray, ParametrizedType or WildcardType, but actual type is " + type + ' ' + ve6.b(type.getClass()));
        }
    }

    public static final ux3 c(e47 e47Var, Class cls, List list) {
        Object[] array = list.toArray(new ux3[0]);
        cr3.d(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        ux3[] ux3VarArr = (ux3[]) array;
        ux3 c = hr5.c(cls, (ux3[]) Arrays.copyOf(ux3VarArr, ux3VarArr.length));
        if (c != null) {
            return c;
        }
        ex3 c2 = bx3.c(cls);
        ux3 b = v36.b(c2);
        if (b == null) {
            return e47Var.b(c2, list);
        }
        return b;
    }

    public static final ux3 d(e47 e47Var, Type type) {
        cr3.f(e47Var, "<this>");
        cr3.f(type, "type");
        ux3 e = e(e47Var, type, true);
        if (e != null) {
            return e;
        }
        hr5.n(b(type));
        throw new KotlinNothingValueException();
    }

    public static final ux3 e(e47 e47Var, Type type, boolean z) {
        ArrayList<ux3> arrayList;
        if (type instanceof GenericArrayType) {
            return a(e47Var, (GenericArrayType) type, z);
        }
        if (type instanceof Class) {
            return h(e47Var, (Class) type, z);
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Type rawType = parameterizedType.getRawType();
            cr3.d(rawType, "null cannot be cast to non-null type java.lang.Class<*>");
            Class cls = (Class) rawType;
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            cr3.e(actualTypeArguments, "args");
            if (z) {
                arrayList = new ArrayList(actualTypeArguments.length);
                for (Type type2 : actualTypeArguments) {
                    cr3.e(type2, "it");
                    arrayList.add(b47.b(e47Var, type2));
                }
            } else {
                arrayList = new ArrayList(actualTypeArguments.length);
                for (Type type3 : actualTypeArguments) {
                    cr3.e(type3, "it");
                    ux3 e = b47.e(e47Var, type3);
                    if (e == null) {
                        return null;
                    }
                    arrayList.add(e);
                }
            }
            if (Set.class.isAssignableFrom(cls)) {
                ux3 m = ae0.m((ux3) arrayList.get(0));
                cr3.d(m, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
                return m;
            } else if (!List.class.isAssignableFrom(cls) && !Collection.class.isAssignableFrom(cls)) {
                if (Map.class.isAssignableFrom(cls)) {
                    ux3 k = ae0.k((ux3) arrayList.get(0), (ux3) arrayList.get(1));
                    cr3.d(k, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
                    return k;
                } else if (Map.Entry.class.isAssignableFrom(cls)) {
                    ux3 j = ae0.j((ux3) arrayList.get(0), (ux3) arrayList.get(1));
                    cr3.d(j, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
                    return j;
                } else if (Pair.class.isAssignableFrom(cls)) {
                    ux3 l = ae0.l((ux3) arrayList.get(0), (ux3) arrayList.get(1));
                    cr3.d(l, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
                    return l;
                } else if (Triple.class.isAssignableFrom(cls)) {
                    ux3 o2 = ae0.o((ux3) arrayList.get(0), (ux3) arrayList.get(1), (ux3) arrayList.get(2));
                    cr3.d(o2, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
                    return o2;
                } else {
                    ArrayList arrayList2 = new ArrayList(wu0.t(arrayList, 10));
                    for (ux3 ux3Var : arrayList) {
                        cr3.d(ux3Var, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any?>");
                        arrayList2.add(ux3Var);
                    }
                    return c(e47Var, cls, arrayList2);
                }
            } else {
                ux3 h = ae0.h((ux3) arrayList.get(0));
                cr3.d(h, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
                return h;
            }
        } else if (type instanceof WildcardType) {
            Type[] upperBounds = ((WildcardType) type).getUpperBounds();
            cr3.e(upperBounds, "type.upperBounds");
            Object x = ArraysKt___ArraysKt.x(upperBounds);
            cr3.e(x, "type.upperBounds.first()");
            return f(e47Var, (Type) x, false, 2, null);
        } else {
            throw new IllegalArgumentException("typeToken should be an instance of Class<?>, GenericArray, ParametrizedType or WildcardType, but actual type is " + type + ' ' + ve6.b(type.getClass()));
        }
    }

    public static /* synthetic */ ux3 f(e47 e47Var, Type type, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return e(e47Var, type, z);
    }

    public static final ux3 g(e47 e47Var, Type type) {
        cr3.f(e47Var, "<this>");
        cr3.f(type, "type");
        return e(e47Var, type, false);
    }

    public static final ux3 h(e47 e47Var, Class cls, boolean z) {
        ux3 e;
        if (cls.isArray() && !cls.getComponentType().isPrimitive()) {
            Class<?> componentType = cls.getComponentType();
            cr3.e(componentType, "type.componentType");
            if (z) {
                e = b47.b(e47Var, componentType);
            } else {
                e = b47.e(e47Var, componentType);
                if (e == null) {
                    return null;
                }
            }
            ex3 c = bx3.c(componentType);
            cr3.d(c, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
            ux3 a = ae0.a(c, e);
            cr3.d(a, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
            return a;
        }
        cr3.d(cls, "null cannot be cast to non-null type java.lang.Class<kotlin.Any>");
        return c(e47Var, cls, vu0.j());
    }
}
