package com.squareup.wire.internal;

import com.squareup.wire.ProtoAdapter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.d;
import kotlin.text.StringsKt__StringsKt;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
import o.cr3;
import o.di4;
import o.ex3;
import o.np3;
import o.tb6;
import o.ve6;
import o.vu0;
import o.wq7;
import o.wu0;
/* loaded from: classes4.dex */
public abstract /* synthetic */ class Internal__InternalKt {
    public static final List a(List list, ProtoAdapter protoAdapter) {
        cr3.f(list, "$this$redactElements");
        cr3.f(protoAdapter, PubnativeInsightCrashModel.ERROR_ADAPTER);
        ArrayList arrayList = new ArrayList(wu0.t(list, 10));
        for (Object obj : list) {
            arrayList.add(protoAdapter.redact(obj));
        }
        return arrayList;
    }

    public static final Map b(Map map, ProtoAdapter protoAdapter) {
        cr3.f(map, "$this$redactElements");
        cr3.f(protoAdapter, PubnativeInsightCrashModel.ERROR_ADAPTER);
        LinkedHashMap linkedHashMap = new LinkedHashMap(di4.d(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), protoAdapter.redact(entry.getValue()));
        }
        return linkedHashMap;
    }

    public static final String c(String str) {
        cr3.f(str, "oneOfName");
        return wq7.q(str);
    }

    public static final String d(String str, String str2) {
        cr3.f(str, "oneOfName");
        cr3.f(str2, "fieldName");
        String str3 = str + "_" + str2;
        if (str3 != null) {
            String upperCase = str3.toUpperCase();
            cr3.e(upperCase, "(this as java.lang.String).toUpperCase()");
            return upperCase;
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    public static final String e(String str) {
        cr3.f(str, "oneOfName");
        String str2 = str + "_keys";
        if (str2 != null) {
            String upperCase = str2.toUpperCase();
            cr3.e(upperCase, "(this as java.lang.String).toUpperCase()");
            return upperCase;
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    public static final void f(List list) {
        cr3.f(list, "list");
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (list.get(i) == null) {
                throw new NullPointerException("Element at index " + i + " is null");
            }
        }
    }

    public static final void g(Map map) {
        cr3.f(map, "map");
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (key != null) {
                if (value == null) {
                    throw new NullPointerException("Value for key " + key + " is null");
                }
            } else {
                throw new NullPointerException("map.containsKey(null)");
            }
        }
    }

    public static final List h(String str, List list) {
        cr3.f(str, "name");
        cr3.c(list);
        return Internal.copyOf(list);
    }

    public static final List i(List list) {
        cr3.f(list, "list");
        if (list != vu0.j() && !(list instanceof ImmutableList)) {
            return new ArrayList(list);
        }
        return new MutableOnWriteList(list);
    }

    public static final Map j(String str, Map map) {
        cr3.f(str, "name");
        cr3.c(map);
        return Internal.copyOf(map);
    }

    public static final Map k(Map map) {
        cr3.f(map, "map");
        return new LinkedHashMap(map);
    }

    public static final int l(Object obj, Object obj2) {
        return (obj != null ? 1 : 0) + (obj2 != null ? 1 : 0);
    }

    public static final int m(Object obj, Object obj2, Object obj3) {
        return (obj != null ? 1 : 0) + (obj2 != null ? 1 : 0) + (obj3 != null ? 1 : 0);
    }

    public static final int n(Object obj, Object obj2, Object obj3, Object obj4, Object... objArr) {
        int i;
        cr3.f(objArr, "rest");
        if (obj != null) {
            i = 1;
        } else {
            i = 0;
        }
        if (obj2 != null) {
            i++;
        }
        if (obj3 != null) {
            i++;
        }
        if (obj4 != null) {
            i++;
        }
        for (Object obj5 : objArr) {
            if (obj5 != null) {
                i++;
            }
        }
        return i;
    }

    public static final boolean o(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !cr3.a(obj, obj2))) {
            return false;
        }
        return true;
    }

    public static final ex3 p(Object obj) {
        return ve6.b(obj.getClass());
    }

    public static final List q(String str, List list) {
        cr3.f(str, "name");
        cr3.f(list, "list");
        if (list instanceof MutableOnWriteList) {
            list = ((MutableOnWriteList) list).getMutableList$wire_runtime();
        }
        if (list != vu0.j() && !(list instanceof ImmutableList)) {
            ImmutableList immutableList = new ImmutableList(list);
            if (!immutableList.contains(null)) {
                return immutableList;
            }
            throw new IllegalArgumentException((str + ".contains(null)").toString());
        }
        return list;
    }

    public static final Map r(String str, Map map) {
        cr3.f(str, "name");
        cr3.f(map, "map");
        if (map.isEmpty()) {
            return d.g();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        Set keySet = linkedHashMap.keySet();
        if (keySet != null) {
            if (!keySet.contains(null)) {
                Collection values = linkedHashMap.values();
                if (values != null) {
                    if (!values.contains(null)) {
                        Map unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
                        cr3.e(unmodifiableMap, "Collections.unmodifiableMap(this)");
                        return unmodifiableMap;
                    }
                    throw new IllegalArgumentException((str + ".containsValue(null)").toString());
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Collection<V?>");
            }
            throw new IllegalArgumentException((str + ".containsKey(null)").toString());
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Collection<K?>");
    }

    public static final Map s(String str, Map map) {
        boolean z;
        cr3.f(str, "name");
        cr3.f(map, "map");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (key != null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                linkedHashMap.put(key, Internal.immutableCopyOfStruct(str, value));
            } else {
                throw new IllegalArgumentException((str + ".containsKey(null)").toString());
            }
        }
        Map unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        cr3.e(unmodifiableMap, "Collections.unmodifiableMap(this)");
        if (unmodifiableMap != null) {
            return unmodifiableMap;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Map<K, V>");
    }

    public static final Object t(String str, Object obj) {
        cr3.f(str, "name");
        if (obj != null && !(obj instanceof Boolean) && !(obj instanceof Double) && !(obj instanceof String)) {
            if (obj instanceof List) {
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : (List) obj) {
                    arrayList.add(Internal.immutableCopyOfStruct(str, obj2));
                }
                List unmodifiableList = Collections.unmodifiableList(arrayList);
                cr3.e(unmodifiableList, "Collections.unmodifiableList(this)");
                return unmodifiableList;
            } else if (obj instanceof Map) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    linkedHashMap.put(Internal.immutableCopyOfStruct(str, entry.getKey()), Internal.immutableCopyOfStruct(str, entry.getValue()));
                }
                Map unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
                cr3.e(unmodifiableMap, "Collections.unmodifiableMap(this)");
                return unmodifiableMap;
            } else {
                throw new IllegalArgumentException("struct value " + str + " must be a JSON type (null, Boolean, Double, String, List, or Map) but was " + p(obj) + ": " + obj);
            }
        }
        return obj;
    }

    public static final IllegalStateException u(Object... objArr) {
        cr3.f(objArr, "args");
        StringBuilder sb = new StringBuilder();
        np3 o2 = tb6.o(tb6.p(0, objArr.length), 2);
        int d = o2.d();
        int e = o2.e();
        int f = o2.f();
        String str = "";
        if (f < 0 ? d >= e : d <= e) {
            while (true) {
                if (objArr[d] == null) {
                    if (sb.length() > 0) {
                        str = "s";
                    }
                    sb.append("\n  ");
                    sb.append(objArr[d + 1]);
                }
                if (d == e) {
                    break;
                }
                d += f;
            }
        }
        String sb2 = sb.toString();
        cr3.e(sb2, "StringBuilder().apply(builderAction).toString()");
        throw new IllegalStateException("Required field" + str + " not set:" + sb2);
    }

    public static final List v() {
        return new MutableOnWriteList(vu0.j());
    }

    public static final Map w() {
        return new LinkedHashMap();
    }

    public static final String x(String str) {
        cr3.f(str, "value");
        StringBuilder sb = new StringBuilder(str.length());
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (StringsKt__StringsKt.Q(",[]{}\\", charAt, false, 2, null)) {
                sb.append('\\');
            }
            sb.append(charAt);
        }
        String sb2 = sb.toString();
        cr3.e(sb2, "StringBuilder(capacity).…builderAction).toString()");
        return sb2;
    }

    public static final String y(List list) {
        cr3.f(list, "values");
        return CollectionsKt___CollectionsKt.i0(list, null, "[", "]", 0, null, Internal__InternalKt$sanitize$2.INSTANCE, 25, null);
    }
}
