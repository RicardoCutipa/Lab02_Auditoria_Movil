package o;

import com.google.gson.JsonIOException;
import com.google.gson.ReflectionAccessFilter$FilterResult;
import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;
/* loaded from: classes2.dex */
public final class j31 {
    public final Map a;
    public final boolean b;
    public final List c;

    /* loaded from: classes2.dex */
    public class a implements pc5 {
        @Override // o.pc5
        public Object a() {
            return new TreeSet();
        }
    }

    /* loaded from: classes2.dex */
    public class b implements pc5 {
        @Override // o.pc5
        public Object a() {
            return new LinkedHashSet();
        }
    }

    /* loaded from: classes2.dex */
    public class c implements pc5 {
        @Override // o.pc5
        public Object a() {
            return new ArrayDeque();
        }
    }

    /* loaded from: classes2.dex */
    public class d implements pc5 {
        @Override // o.pc5
        public Object a() {
            return new ArrayList();
        }
    }

    /* loaded from: classes2.dex */
    public class e implements pc5 {
        @Override // o.pc5
        public Object a() {
            return new ConcurrentSkipListMap();
        }
    }

    /* loaded from: classes2.dex */
    public class f implements pc5 {
        @Override // o.pc5
        public Object a() {
            return new ConcurrentHashMap();
        }
    }

    /* loaded from: classes2.dex */
    public class g implements pc5 {
        @Override // o.pc5
        public Object a() {
            return new TreeMap();
        }
    }

    /* loaded from: classes2.dex */
    public class h implements pc5 {
        @Override // o.pc5
        public Object a() {
            return new LinkedHashMap();
        }
    }

    /* loaded from: classes2.dex */
    public class i implements pc5 {
        @Override // o.pc5
        public Object a() {
            return new LinkedTreeMap();
        }
    }

    /* loaded from: classes2.dex */
    public class j implements pc5 {
        public final /* synthetic */ Class a;

        public j(Class cls) {
            this.a = cls;
        }

        @Override // o.pc5
        public Object a() {
            try {
                return xd8.a.d(this.a);
            } catch (Exception e) {
                throw new RuntimeException("Unable to create instance of " + this.a + ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.", e);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class k implements pc5 {
        public final /* synthetic */ String a;

        public k(String str) {
            this.a = str;
        }

        @Override // o.pc5
        public Object a() {
            throw new JsonIOException(this.a);
        }
    }

    /* loaded from: classes2.dex */
    public class l implements pc5 {
        public final /* synthetic */ String a;

        public l(String str) {
            this.a = str;
        }

        @Override // o.pc5
        public Object a() {
            throw new JsonIOException(this.a);
        }
    }

    /* loaded from: classes2.dex */
    public class m implements pc5 {
        public final /* synthetic */ String a;

        public m(String str) {
            this.a = str;
        }

        @Override // o.pc5
        public Object a() {
            throw new JsonIOException(this.a);
        }
    }

    /* loaded from: classes2.dex */
    public class n implements pc5 {
        public final /* synthetic */ Type a;

        public n(Type type) {
            this.a = type;
        }

        @Override // o.pc5
        public Object a() {
            Type type = this.a;
            if (type instanceof ParameterizedType) {
                Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                if (type2 instanceof Class) {
                    return EnumSet.noneOf((Class) type2);
                }
                throw new JsonIOException("Invalid EnumSet type: " + this.a.toString());
            }
            throw new JsonIOException("Invalid EnumSet type: " + this.a.toString());
        }
    }

    /* loaded from: classes2.dex */
    public class o implements pc5 {
        public final /* synthetic */ Type a;

        public o(Type type) {
            this.a = type;
        }

        @Override // o.pc5
        public Object a() {
            Type type = this.a;
            if (type instanceof ParameterizedType) {
                Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                if (type2 instanceof Class) {
                    return new EnumMap((Class) type2);
                }
                throw new JsonIOException("Invalid EnumMap type: " + this.a.toString());
            }
            throw new JsonIOException("Invalid EnumMap type: " + this.a.toString());
        }
    }

    /* loaded from: classes2.dex */
    public class p implements pc5 {
        public final /* synthetic */ String a;

        public p(String str) {
            this.a = str;
        }

        @Override // o.pc5
        public Object a() {
            throw new JsonIOException(this.a);
        }
    }

    /* loaded from: classes2.dex */
    public class q implements pc5 {
        public final /* synthetic */ String a;

        public q(String str) {
            this.a = str;
        }

        @Override // o.pc5
        public Object a() {
            throw new JsonIOException(this.a);
        }
    }

    /* loaded from: classes2.dex */
    public class r implements pc5 {
        public final /* synthetic */ Constructor a;

        public r(Constructor constructor) {
            this.a = constructor;
        }

        @Override // o.pc5
        public Object a() {
            try {
                return this.a.newInstance(null);
            } catch (IllegalAccessException e) {
                throw ye6.e(e);
            } catch (InstantiationException e2) {
                throw new RuntimeException("Failed to invoke constructor '" + ye6.c(this.a) + "' with no args", e2);
            } catch (InvocationTargetException e3) {
                throw new RuntimeException("Failed to invoke constructor '" + ye6.c(this.a) + "' with no args", e3.getCause());
            }
        }
    }

    public j31(Map map, boolean z, List list) {
        this.a = map;
        this.b = z;
        this.c = list;
    }

    public static String a(Class cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            return "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: " + cls.getName();
        } else if (Modifier.isAbstract(modifiers)) {
            return "Abstract classes can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Class name: " + cls.getName();
        } else {
            return null;
        }
    }

    public static pc5 c(Class cls, ReflectionAccessFilter$FilterResult reflectionAccessFilter$FilterResult) {
        String m2;
        if (Modifier.isAbstract(cls.getModifiers())) {
            return null;
        }
        try {
            Constructor declaredConstructor = cls.getDeclaredConstructor(null);
            ReflectionAccessFilter$FilterResult reflectionAccessFilter$FilterResult2 = ReflectionAccessFilter$FilterResult.ALLOW;
            if (reflectionAccessFilter$FilterResult != reflectionAccessFilter$FilterResult2 && (!we6.a(declaredConstructor, null) || (reflectionAccessFilter$FilterResult == ReflectionAccessFilter$FilterResult.BLOCK_ALL && !Modifier.isPublic(declaredConstructor.getModifiers())))) {
                return new p("Unable to invoke no-args constructor of " + cls + "; constructor is not accessible and ReflectionAccessFilter does not permit making it accessible. Register an InstanceCreator or a TypeAdapter for this type, change the visibility of the constructor or adjust the access filter.");
            } else if (reflectionAccessFilter$FilterResult == reflectionAccessFilter$FilterResult2 && (m2 = ye6.m(declaredConstructor)) != null) {
                return new q(m2);
            } else {
                return new r(declaredConstructor);
            }
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    public static pc5 d(Type type, Class cls) {
        if (Collection.class.isAssignableFrom(cls)) {
            if (SortedSet.class.isAssignableFrom(cls)) {
                return new a();
            }
            if (Set.class.isAssignableFrom(cls)) {
                return new b();
            }
            if (Queue.class.isAssignableFrom(cls)) {
                return new c();
            }
            return new d();
        } else if (Map.class.isAssignableFrom(cls)) {
            if (ConcurrentNavigableMap.class.isAssignableFrom(cls)) {
                return new e();
            }
            if (ConcurrentMap.class.isAssignableFrom(cls)) {
                return new f();
            }
            if (SortedMap.class.isAssignableFrom(cls)) {
                return new g();
            }
            if ((type instanceof ParameterizedType) && !String.class.isAssignableFrom(TypeToken.get(((ParameterizedType) type).getActualTypeArguments()[0]).getRawType())) {
                return new h();
            }
            return new i();
        } else {
            return null;
        }
    }

    public static pc5 e(Type type, Class cls) {
        if (EnumSet.class.isAssignableFrom(cls)) {
            return new n(type);
        }
        if (cls == EnumMap.class) {
            return new o(type);
        }
        return null;
    }

    public pc5 b(TypeToken typeToken) {
        Type type = typeToken.getType();
        Class rawType = typeToken.getRawType();
        j58.a(this.a.get(type));
        j58.a(this.a.get(rawType));
        pc5 e2 = e(type, rawType);
        if (e2 != null) {
            return e2;
        }
        ReflectionAccessFilter$FilterResult b2 = we6.b(this.c, rawType);
        pc5 c2 = c(rawType, b2);
        if (c2 != null) {
            return c2;
        }
        pc5 d2 = d(type, rawType);
        if (d2 != null) {
            return d2;
        }
        String a2 = a(rawType);
        if (a2 != null) {
            return new l(a2);
        }
        if (b2 == ReflectionAccessFilter$FilterResult.ALLOW) {
            return f(rawType);
        }
        return new m("Unable to create instance of " + rawType + "; ReflectionAccessFilter does not permit using reflection or Unsafe. Register an InstanceCreator or a TypeAdapter for this type or adjust the access filter to allow using reflection.");
    }

    public final pc5 f(Class cls) {
        if (this.b) {
            return new j(cls);
        }
        return new k("Unable to create instance of " + cls + "; usage of JDK Unsafe is disabled. Registering an InstanceCreator or a TypeAdapter for this type, adding a no-args constructor, or enabling usage of JDK Unsafe may fix this problem.");
    }

    public String toString() {
        return this.a.toString();
    }
}
