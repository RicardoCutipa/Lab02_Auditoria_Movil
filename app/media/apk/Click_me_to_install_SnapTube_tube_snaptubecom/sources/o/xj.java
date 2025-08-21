package o;

import com.squareup.otto.Produce;
import com.squareup.otto.Subscribe;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
/* loaded from: classes4.dex */
public abstract class xj {
    public static final ConcurrentMap a = new ConcurrentHashMap();
    public static final ConcurrentMap b = new ConcurrentHashMap();

    public static Map a(Object obj) {
        Class<?> cls = obj.getClass();
        HashMap hashMap = new HashMap();
        Map map = (Map) a.get(cls);
        if (map == null) {
            map = new HashMap();
            d(cls, map);
        }
        if (!map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                hashMap.put(entry.getKey(), new j52(obj, (Method) entry.getValue()));
            }
        }
        return hashMap;
    }

    public static Map b(Object obj) {
        Class<?> cls = obj.getClass();
        HashMap hashMap = new HashMap();
        Map map = (Map) b.get(cls);
        if (map == null) {
            map = new HashMap();
            e(cls, map);
        }
        if (!map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                HashSet hashSet = new HashSet();
                for (Method method : (Set) entry.getValue()) {
                    hashSet.add(new u42(obj, method));
                }
                hashMap.put(entry.getKey(), hashSet);
            }
        }
        return hashMap;
    }

    public static void c(Class cls, Map map, Map map2) {
        Method[] declaredMethods;
        Class<?>[] parameterTypes;
        for (Method method : cls.getDeclaredMethods()) {
            if (!method.isBridge()) {
                if (method.isAnnotationPresent(Subscribe.class)) {
                    Class<?>[] parameterTypes2 = method.getParameterTypes();
                    if (parameterTypes2.length == 1) {
                        Class<?> cls2 = parameterTypes2[0];
                        if (!cls2.isInterface()) {
                            if ((1 & method.getModifiers()) != 0) {
                                Set set = (Set) map2.get(cls2);
                                if (set == null) {
                                    set = new HashSet();
                                    map2.put(cls2, set);
                                }
                                set.add(method);
                            } else {
                                throw new IllegalArgumentException("Method " + method + " has @Subscribe annotation on " + cls2 + " but is not 'public'.");
                            }
                        } else {
                            throw new IllegalArgumentException("Method " + method + " has @Subscribe annotation on " + cls2 + " which is an interface.  Subscription must be on a concrete class type.");
                        }
                    } else {
                        throw new IllegalArgumentException("Method " + method + " has @Subscribe annotation but requires " + parameterTypes2.length + " arguments.  Methods must require a single argument.");
                    }
                } else if (method.isAnnotationPresent(Produce.class)) {
                    if (method.getParameterTypes().length == 0) {
                        if (method.getReturnType() != Void.class) {
                            Class<?> returnType = method.getReturnType();
                            if (!returnType.isInterface()) {
                                if (!returnType.equals(Void.TYPE)) {
                                    if ((1 & method.getModifiers()) != 0) {
                                        if (!map.containsKey(returnType)) {
                                            map.put(returnType, method);
                                        } else {
                                            throw new IllegalArgumentException("Producer for type " + returnType + " has already been registered.");
                                        }
                                    } else {
                                        throw new IllegalArgumentException("Method " + method + " has @Produce annotation on " + returnType + " but is not 'public'.");
                                    }
                                } else {
                                    throw new IllegalArgumentException("Method " + method + " has @Produce annotation but has no return type.");
                                }
                            } else {
                                throw new IllegalArgumentException("Method " + method + " has @Produce annotation on " + returnType + " which is an interface.  Producers must return a concrete class type.");
                            }
                        } else {
                            throw new IllegalArgumentException("Method " + method + " has a return type of void.  Must declare a non-void type.");
                        }
                    } else {
                        throw new IllegalArgumentException("Method " + method + "has @Produce annotation but requires " + parameterTypes.length + " arguments.  Methods must require zero arguments.");
                    }
                } else {
                    continue;
                }
            }
        }
        a.put(cls, map);
        b.put(cls, map2);
    }

    public static void d(Class cls, Map map) {
        c(cls, map, new HashMap());
    }

    public static void e(Class cls, Map map) {
        c(cls, new HashMap(), map);
    }
}
