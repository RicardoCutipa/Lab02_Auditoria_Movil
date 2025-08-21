package com.google.gson.internal.bind;

import com.google.gson.JsonIOException;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.ReflectionAccessFilter$FilterResult;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.internal.Excluder;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonToken;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import o.ah2;
import o.b03;
import o.j31;
import o.ja8;
import o.ka8;
import o.pc5;
import o.sw3;
import o.u36;
import o.we6;
import o.wv3;
import o.ye6;
/* loaded from: classes2.dex */
public final class ReflectiveTypeAdapterFactory implements ka8 {
    public final j31 a;
    public final ah2 b;
    public final Excluder c;
    public final JsonAdapterAnnotationTypeAdapterFactory d;
    public final List e;

    /* loaded from: classes2.dex */
    public class a extends c {
        public final /* synthetic */ boolean f;
        public final /* synthetic */ Method g;
        public final /* synthetic */ boolean h;
        public final /* synthetic */ ja8 i;
        public final /* synthetic */ b03 j;
        public final /* synthetic */ TypeToken k;
        public final /* synthetic */ boolean l;
        public final /* synthetic */ boolean m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Field field, boolean z, boolean z2, boolean z3, Method method, boolean z4, ja8 ja8Var, b03 b03Var, TypeToken typeToken, boolean z5, boolean z6) {
            super(str, field, z, z2);
            this.f = z3;
            this.g = method;
            this.h = z4;
            this.i = ja8Var;
            this.j = b03Var;
            this.k = typeToken;
            this.l = z5;
            this.m = z6;
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.c
        public void a(wv3 wv3Var, int i, Object[] objArr) {
            Object b = this.i.b(wv3Var);
            if (b == null && this.l) {
                throw new JsonParseException("null is not allowed as value for record component '" + this.c + "' of primitive type; at path " + wv3Var.z());
            }
            objArr[i] = b;
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.c
        public void b(wv3 wv3Var, Object obj) {
            Object b = this.i.b(wv3Var);
            if (b != null || !this.l) {
                if (this.f) {
                    ReflectiveTypeAdapterFactory.c(obj, this.b);
                } else if (this.m) {
                    String g = ye6.g(this.b, false);
                    throw new JsonIOException("Cannot set value of 'static final' " + g);
                }
                this.b.set(obj, b);
            }
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.c
        public void c(sw3 sw3Var, Object obj) {
            Object obj2;
            ja8 aVar;
            if (!this.d) {
                return;
            }
            if (this.f) {
                Method method = this.g;
                if (method == null) {
                    ReflectiveTypeAdapterFactory.c(obj, this.b);
                } else {
                    ReflectiveTypeAdapterFactory.c(obj, method);
                }
            }
            Method method2 = this.g;
            if (method2 != null) {
                try {
                    obj2 = method2.invoke(obj, null);
                } catch (InvocationTargetException e) {
                    String g = ye6.g(this.g, false);
                    throw new JsonIOException("Accessor " + g + " threw exception", e.getCause());
                }
            } else {
                obj2 = this.b.get(obj);
            }
            if (obj2 == obj) {
                return;
            }
            sw3Var.t(this.a);
            if (this.h) {
                aVar = this.i;
            } else {
                aVar = new com.google.gson.internal.bind.a(this.j, this.i, this.k.getType());
            }
            aVar.d(sw3Var, obj2);
        }
    }

    /* loaded from: classes2.dex */
    public static abstract class b extends ja8 {
        public final Map a;

        public b(Map map) {
            this.a = map;
        }

        @Override // o.ja8
        public Object b(wv3 wv3Var) {
            if (wv3Var.n0() == JsonToken.NULL) {
                wv3Var.d0();
                return null;
            }
            Object e = e();
            try {
                wv3Var.b();
                while (wv3Var.r()) {
                    c cVar = (c) this.a.get(wv3Var.Y());
                    if (cVar != null && cVar.e) {
                        g(e, wv3Var, cVar);
                    }
                    wv3Var.C0();
                }
                wv3Var.k();
                return f(e);
            } catch (IllegalAccessException e2) {
                throw ye6.e(e2);
            } catch (IllegalStateException e3) {
                throw new JsonSyntaxException(e3);
            }
        }

        @Override // o.ja8
        public void d(sw3 sw3Var, Object obj) {
            if (obj == null) {
                sw3Var.v();
                return;
            }
            sw3Var.d();
            try {
                for (c cVar : this.a.values()) {
                    cVar.c(sw3Var, obj);
                }
                sw3Var.k();
            } catch (IllegalAccessException e) {
                throw ye6.e(e);
            }
        }

        public abstract Object e();

        public abstract Object f(Object obj);

        public abstract void g(Object obj, wv3 wv3Var, c cVar);
    }

    /* loaded from: classes2.dex */
    public static abstract class c {
        public final String a;
        public final Field b;
        public final String c;
        public final boolean d;
        public final boolean e;

        public c(String str, Field field, boolean z, boolean z2) {
            this.a = str;
            this.b = field;
            this.c = field.getName();
            this.d = z;
            this.e = z2;
        }

        public abstract void a(wv3 wv3Var, int i, Object[] objArr);

        public abstract void b(wv3 wv3Var, Object obj);

        public abstract void c(sw3 sw3Var, Object obj);
    }

    /* loaded from: classes2.dex */
    public static final class d extends b {
        public final pc5 b;

        public d(pc5 pc5Var, Map map) {
            super(map);
            this.b = pc5Var;
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.b
        public Object e() {
            return this.b.a();
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.b
        public Object f(Object obj) {
            return obj;
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.b
        public void g(Object obj, wv3 wv3Var, c cVar) {
            cVar.b(wv3Var, obj);
        }
    }

    /* loaded from: classes2.dex */
    public static final class e extends b {
        public static final Map e = j();
        public final Constructor b;
        public final Object[] c;
        public final Map d;

        public e(Class cls, Map map, boolean z) {
            super(map);
            this.d = new HashMap();
            Constructor i = ye6.i(cls);
            this.b = i;
            if (z) {
                ReflectiveTypeAdapterFactory.c(null, i);
            } else {
                ye6.l(i);
            }
            String[] j = ye6.j(cls);
            for (int i2 = 0; i2 < j.length; i2++) {
                this.d.put(j[i2], Integer.valueOf(i2));
            }
            Class<?>[] parameterTypes = this.b.getParameterTypes();
            this.c = new Object[parameterTypes.length];
            for (int i3 = 0; i3 < parameterTypes.length; i3++) {
                this.c[i3] = e.get(parameterTypes[i3]);
            }
        }

        public static Map j() {
            HashMap hashMap = new HashMap();
            hashMap.put(Byte.TYPE, (byte) 0);
            hashMap.put(Short.TYPE, (short) 0);
            hashMap.put(Integer.TYPE, 0);
            hashMap.put(Long.TYPE, 0L);
            hashMap.put(Float.TYPE, Float.valueOf(0.0f));
            hashMap.put(Double.TYPE, Double.valueOf(0.0d));
            hashMap.put(Character.TYPE, (char) 0);
            hashMap.put(Boolean.TYPE, Boolean.FALSE);
            return hashMap;
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.b
        /* renamed from: h */
        public Object[] e() {
            return (Object[]) this.c.clone();
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.b
        /* renamed from: i */
        public Object f(Object[] objArr) {
            try {
                return this.b.newInstance(objArr);
            } catch (IllegalAccessException e2) {
                throw ye6.e(e2);
            } catch (IllegalArgumentException e3) {
                e = e3;
                throw new RuntimeException("Failed to invoke constructor '" + ye6.c(this.b) + "' with args " + Arrays.toString(objArr), e);
            } catch (InstantiationException e4) {
                e = e4;
                throw new RuntimeException("Failed to invoke constructor '" + ye6.c(this.b) + "' with args " + Arrays.toString(objArr), e);
            } catch (InvocationTargetException e5) {
                throw new RuntimeException("Failed to invoke constructor '" + ye6.c(this.b) + "' with args " + Arrays.toString(objArr), e5.getCause());
            }
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.b
        /* renamed from: k */
        public void g(Object[] objArr, wv3 wv3Var, c cVar) {
            Integer num = (Integer) this.d.get(cVar.c);
            if (num != null) {
                cVar.a(wv3Var, num.intValue(), objArr);
                return;
            }
            throw new IllegalStateException("Could not find the index in the constructor '" + ye6.c(this.b) + "' for field with name '" + cVar.c + "', unable to determine which argument in the constructor the field corresponds to. This is unexpected behavior, as we expect the RecordComponents to have the same names as the fields in the Java class, and that the order of the RecordComponents is the same as the order of the canonical constructor parameters.");
        }
    }

    public ReflectiveTypeAdapterFactory(j31 j31Var, ah2 ah2Var, Excluder excluder, JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory, List list) {
        this.a = j31Var;
        this.b = ah2Var;
        this.c = excluder;
        this.d = jsonAdapterAnnotationTypeAdapterFactory;
        this.e = list;
    }

    public static void c(Object obj, AccessibleObject accessibleObject) {
        if (Modifier.isStatic(((Member) accessibleObject).getModifiers())) {
            obj = null;
        }
        if (we6.a(accessibleObject, obj)) {
            return;
        }
        String g = ye6.g(accessibleObject, true);
        throw new JsonIOException(g + " is not accessible and ReflectionAccessFilter does not permit making it accessible. Register a TypeAdapter for the declaring type, adjust the access filter or increase the visibility of the element and its declaring type.");
    }

    @Override // o.ka8
    public ja8 a(b03 b03Var, TypeToken typeToken) {
        boolean z;
        Class rawType = typeToken.getRawType();
        if (!Object.class.isAssignableFrom(rawType)) {
            return null;
        }
        ReflectionAccessFilter$FilterResult b2 = we6.b(this.e, rawType);
        if (b2 != ReflectionAccessFilter$FilterResult.BLOCK_ALL) {
            if (b2 == ReflectionAccessFilter$FilterResult.BLOCK_INACCESSIBLE) {
                z = true;
            } else {
                z = false;
            }
            if (ye6.k(rawType)) {
                return new e(rawType, e(b03Var, typeToken, rawType, z, true), z);
            }
            return new d(this.a.b(typeToken), e(b03Var, typeToken, rawType, z, false));
        }
        throw new JsonIOException("ReflectionAccessFilter does not permit using reflection for " + rawType + ". Register a TypeAdapter for this type or adjust the access filter.");
    }

    public final c d(b03 b03Var, Field field, Method method, String str, TypeToken typeToken, boolean z, boolean z2, boolean z3) {
        boolean z4;
        ja8 ja8Var;
        boolean z5;
        boolean a2 = u36.a(typeToken.getRawType());
        int modifiers = field.getModifiers();
        if (Modifier.isStatic(modifiers) && Modifier.isFinal(modifiers)) {
            z4 = true;
        } else {
            z4 = false;
        }
        JsonAdapter jsonAdapter = (JsonAdapter) field.getAnnotation(JsonAdapter.class);
        if (jsonAdapter != null) {
            ja8Var = this.d.b(this.a, b03Var, typeToken, jsonAdapter);
        } else {
            ja8Var = null;
        }
        if (ja8Var != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (ja8Var == null) {
            ja8Var = b03Var.r(typeToken);
        }
        return new a(str, field, z, z2, z3, method, z5, ja8Var, b03Var, typeToken, a2, z4);
    }

    public final Map e(b03 b03Var, TypeToken typeToken, Class cls, boolean z, boolean z2) {
        boolean z3;
        Method method;
        c cVar;
        int i;
        int i2;
        boolean z4;
        ReflectiveTypeAdapterFactory reflectiveTypeAdapterFactory = this;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (cls.isInterface()) {
            return linkedHashMap;
        }
        TypeToken typeToken2 = typeToken;
        boolean z5 = z;
        Class cls2 = cls;
        while (cls2 != Object.class) {
            Field[] declaredFields = cls2.getDeclaredFields();
            boolean z6 = true;
            boolean z7 = false;
            if (cls2 != cls && declaredFields.length > 0) {
                ReflectionAccessFilter$FilterResult b2 = we6.b(reflectiveTypeAdapterFactory.e, cls2);
                if (b2 != ReflectionAccessFilter$FilterResult.BLOCK_ALL) {
                    if (b2 == ReflectionAccessFilter$FilterResult.BLOCK_INACCESSIBLE) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                } else {
                    throw new JsonIOException("ReflectionAccessFilter does not permit using reflection for " + cls2 + " (supertype of " + cls + "). Register a TypeAdapter for this type or adjust the access filter.");
                }
            }
            boolean z8 = z5;
            int length = declaredFields.length;
            int i3 = 0;
            while (i3 < length) {
                Field field = declaredFields[i3];
                boolean g = reflectiveTypeAdapterFactory.g(field, z6);
                boolean g2 = reflectiveTypeAdapterFactory.g(field, z7);
                if (!g && !g2) {
                    i = i3;
                    i2 = length;
                } else {
                    c cVar2 = null;
                    if (z2) {
                        if (Modifier.isStatic(field.getModifiers())) {
                            method = null;
                            z3 = false;
                        } else {
                            Method h = ye6.h(cls2, field);
                            if (!z8) {
                                ye6.l(h);
                            }
                            if (h.getAnnotation(SerializedName.class) != null && field.getAnnotation(SerializedName.class) == null) {
                                throw new JsonIOException("@SerializedName on " + ye6.g(h, z7) + " is not supported");
                            }
                            z3 = g2;
                            method = h;
                        }
                    } else {
                        z3 = g2;
                        method = null;
                    }
                    if (!z8 && method == null) {
                        ye6.l(field);
                    }
                    Type o2 = C$Gson$Types.o(typeToken2.getType(), cls2, field.getGenericType());
                    List f = reflectiveTypeAdapterFactory.f(field);
                    int size = f.size();
                    int i4 = 0;
                    while (i4 < size) {
                        String str = (String) f.get(i4);
                        if (i4 != 0) {
                            z4 = false;
                        } else {
                            z4 = g;
                        }
                        int i5 = i4;
                        c cVar3 = cVar2;
                        int i6 = size;
                        List list = f;
                        Field field2 = field;
                        int i7 = i3;
                        int i8 = length;
                        c cVar4 = (c) linkedHashMap.put(str, d(b03Var, field, method, str, TypeToken.get(o2), z4, z3, z8));
                        if (cVar3 == null) {
                            cVar2 = cVar4;
                        } else {
                            cVar2 = cVar3;
                        }
                        i4 = i5 + 1;
                        g = z4;
                        i3 = i7;
                        size = i6;
                        f = list;
                        field = field2;
                        length = i8;
                    }
                    Field field3 = field;
                    i = i3;
                    i2 = length;
                    if (cVar2 != null) {
                        throw new IllegalArgumentException("Class " + cls.getName() + " declares multiple JSON fields named '" + cVar.a + "'; conflict is caused by fields " + ye6.f(cVar.b) + " and " + ye6.f(field3));
                    }
                }
                i3 = i + 1;
                length = i2;
                z7 = false;
                z6 = true;
                reflectiveTypeAdapterFactory = this;
            }
            typeToken2 = TypeToken.get(C$Gson$Types.o(typeToken2.getType(), cls2, cls2.getGenericSuperclass()));
            cls2 = typeToken2.getRawType();
            reflectiveTypeAdapterFactory = this;
            z5 = z8;
        }
        return linkedHashMap;
    }

    public final List f(Field field) {
        SerializedName serializedName = (SerializedName) field.getAnnotation(SerializedName.class);
        if (serializedName == null) {
            return Collections.singletonList(this.b.translateName(field));
        }
        String value = serializedName.value();
        String[] alternate = serializedName.alternate();
        if (alternate.length == 0) {
            return Collections.singletonList(value);
        }
        ArrayList arrayList = new ArrayList(alternate.length + 1);
        arrayList.add(value);
        Collections.addAll(arrayList, alternate);
        return arrayList;
    }

    public final boolean g(Field field, boolean z) {
        if (!this.c.c(field.getType(), z) && !this.c.g(field, z)) {
            return true;
        }
        return false;
    }
}
