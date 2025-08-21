package androidx.lifecycle;

import android.os.Binder;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import androidx.savedstate.a;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import o.ca8;
import o.cr3;
import o.cz4;
import o.ee0;
import o.hz4;
import o.nf1;
/* loaded from: classes.dex */
public final class k {
    public static final a f = new a(null);
    public static final Class[] g = {Boolean.TYPE, boolean[].class, Double.TYPE, double[].class, Integer.TYPE, int[].class, Long.TYPE, long[].class, String.class, String[].class, Binder.class, Bundle.class, Byte.TYPE, byte[].class, Character.TYPE, char[].class, CharSequence.class, CharSequence[].class, ArrayList.class, Float.TYPE, float[].class, Parcelable.class, Parcelable[].class, Serializable.class, Short.TYPE, short[].class, SparseArray.class, Size.class, SizeF.class};
    public final Map a;
    public final Map b;
    public final Map c;
    public final Map d;
    public final a.c e;

    /* loaded from: classes.dex */
    public static final class a {
        public a() {
        }

        public final k a(Bundle bundle, Bundle bundle2) {
            if (bundle == null) {
                if (bundle2 == null) {
                    return new k();
                }
                HashMap hashMap = new HashMap();
                for (String str : bundle2.keySet()) {
                    cr3.e(str, "key");
                    hashMap.put(str, bundle2.get(str));
                }
                return new k(hashMap);
            }
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("keys");
            ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("values");
            if (parcelableArrayList != null && parcelableArrayList2 != null && parcelableArrayList.size() == parcelableArrayList2.size()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                int size = parcelableArrayList.size();
                for (int i = 0; i < size; i++) {
                    Object obj = parcelableArrayList.get(i);
                    cr3.d(obj, "null cannot be cast to non-null type kotlin.String");
                    linkedHashMap.put((String) obj, parcelableArrayList2.get(i));
                }
                return new k(linkedHashMap);
            }
            throw new IllegalStateException("Invalid bundle passed as restored state".toString());
        }

        public final boolean b(Object obj) {
            Class[] clsArr;
            if (obj == null) {
                return true;
            }
            for (Class cls : k.g) {
                cr3.c(cls);
                if (cls.isInstance(obj)) {
                    return true;
                }
            }
            return false;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public k(Map map) {
        cr3.f(map, "initialState");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.a = linkedHashMap;
        this.b = new LinkedHashMap();
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
        this.e = new a.c() { // from class: o.cr6
            @Override // androidx.savedstate.a.c
            public final Bundle a() {
                Bundle h;
                h = androidx.lifecycle.k.h(androidx.lifecycle.k.this);
                return h;
            }
        };
        linkedHashMap.putAll(map);
    }

    public static final Bundle h(k kVar) {
        cr3.f(kVar, "this$0");
        for (Map.Entry entry : kotlin.collections.d.q(kVar.b).entrySet()) {
            kVar.i((String) entry.getKey(), ((a.c) entry.getValue()).a());
        }
        Set<String> keySet = kVar.a.keySet();
        ArrayList arrayList = new ArrayList(keySet.size());
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (String str : keySet) {
            arrayList.add(str);
            arrayList2.add(kVar.a.get(str));
        }
        return ee0.a(ca8.a("keys", arrayList), ca8.a("values", arrayList2));
    }

    public final cz4 e(String str) {
        cr3.f(str, "key");
        cz4 f2 = f(str, false, null);
        cr3.d(f2, "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<T of androidx.lifecycle.SavedStateHandle.getLiveData>");
        return f2;
    }

    public final cz4 f(String str, boolean z, Object obj) {
        cz4 cz4Var;
        b bVar;
        Object obj2 = this.c.get(str);
        if (obj2 instanceof cz4) {
            cz4Var = (cz4) obj2;
        } else {
            cz4Var = null;
        }
        if (cz4Var != null) {
            return cz4Var;
        }
        if (this.a.containsKey(str)) {
            bVar = new b(this, str, this.a.get(str));
        } else if (z) {
            this.a.put(str, obj);
            bVar = new b(this, str, obj);
        } else {
            bVar = new b(this, str);
        }
        this.c.put(str, bVar);
        return bVar;
    }

    public final a.c g() {
        return this.e;
    }

    public final void i(String str, Object obj) {
        cz4 cz4Var;
        cr3.f(str, "key");
        if (f.b(obj)) {
            Object obj2 = this.c.get(str);
            if (obj2 instanceof cz4) {
                cz4Var = (cz4) obj2;
            } else {
                cz4Var = null;
            }
            if (cz4Var != null) {
                cz4Var.p(obj);
            } else {
                this.a.put(str, obj);
            }
            hz4 hz4Var = (hz4) this.d.get(str);
            if (hz4Var != null) {
                hz4Var.setValue(obj);
                return;
            }
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Can't put value with type ");
        cr3.c(obj);
        sb.append(obj.getClass());
        sb.append(" into saved state");
        throw new IllegalArgumentException(sb.toString());
    }

    /* loaded from: classes.dex */
    public static final class b extends cz4 {
        public String l;
        public k m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(k kVar, String str, Object obj) {
            super(obj);
            cr3.f(str, "key");
            this.l = str;
            this.m = kVar;
        }

        @Override // o.cz4, androidx.lifecycle.LiveData
        public void p(Object obj) {
            k kVar = this.m;
            if (kVar != null) {
                kVar.a.put(this.l, obj);
                hz4 hz4Var = (hz4) kVar.d.get(this.l);
                if (hz4Var != null) {
                    hz4Var.setValue(obj);
                }
            }
            super.p(obj);
        }

        public b(k kVar, String str) {
            cr3.f(str, "key");
            this.l = str;
            this.m = kVar;
        }
    }

    public k() {
        this.a = new LinkedHashMap();
        this.b = new LinkedHashMap();
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
        this.e = new a.c() { // from class: o.cr6
            @Override // androidx.savedstate.a.c
            public final Bundle a() {
                Bundle h;
                h = androidx.lifecycle.k.h(androidx.lifecycle.k.this);
                return h;
            }
        };
    }
}
