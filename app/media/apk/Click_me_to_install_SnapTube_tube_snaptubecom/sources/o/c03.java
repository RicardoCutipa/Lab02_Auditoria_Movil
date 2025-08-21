package o;

import com.google.gson.FieldNamingPolicy;
import com.google.gson.LongSerializationPolicy;
import com.google.gson.internal.Excluder;
import com.google.gson.internal.bind.TreeTypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import o.qf1;
/* loaded from: classes2.dex */
public final class c03 {
    public Excluder a = Excluder.g;
    public LongSerializationPolicy b = LongSerializationPolicy.DEFAULT;
    public ah2 c = FieldNamingPolicy.IDENTITY;
    public final Map d = new HashMap();
    public final List e = new ArrayList();
    public final List f = new ArrayList();
    public boolean g = false;
    public String h = b03.z;
    public int i = 2;
    public int j = 2;
    public boolean k = false;
    public boolean l = false;
    public boolean m = true;
    public boolean n = false;

    /* renamed from: o  reason: collision with root package name */
    public boolean f539o = false;
    public boolean p = false;
    public boolean q = true;
    public m48 r = b03.B;
    public m48 s = b03.C;
    public final LinkedList t = new LinkedList();

    public final void a(String str, int i, int i2, List list) {
        ka8 ka8Var;
        ka8 ka8Var2;
        boolean z = dm7.a;
        ka8 ka8Var3 = null;
        if (str != null && !str.trim().isEmpty()) {
            ka8Var = qf1.b.b.b(str);
            if (z) {
                ka8Var3 = dm7.c.b(str);
                ka8Var2 = dm7.b.b(str);
            }
            ka8Var2 = null;
        } else if (i != 2 && i2 != 2) {
            ka8 a = qf1.b.b.a(i, i2);
            if (z) {
                ka8Var3 = dm7.c.a(i, i2);
                ka8 a2 = dm7.b.a(i, i2);
                ka8Var = a;
                ka8Var2 = a2;
            } else {
                ka8Var = a;
                ka8Var2 = null;
            }
        } else {
            return;
        }
        list.add(ka8Var);
        if (z) {
            list.add(ka8Var3);
            list.add(ka8Var2);
        }
    }

    public b03 b() {
        ArrayList arrayList = new ArrayList(this.e.size() + this.f.size() + 3);
        arrayList.addAll(this.e);
        Collections.reverse(arrayList);
        ArrayList arrayList2 = new ArrayList(this.f);
        Collections.reverse(arrayList2);
        arrayList.addAll(arrayList2);
        a(this.h, this.i, this.j, arrayList);
        return new b03(this.a, this.c, new HashMap(this.d), this.g, this.k, this.f539o, this.m, this.n, this.p, this.l, this.q, this.b, this.h, this.i, this.j, new ArrayList(this.e), new ArrayList(this.f), arrayList, this.r, this.s, new ArrayList(this.t));
    }

    public c03 c(Type type, Object obj) {
        boolean z;
        Objects.requireNonNull(type);
        if (!(obj instanceof zu3) && !(obj instanceof ja8)) {
            z = false;
        } else {
            z = true;
        }
        a.a(z);
        if (obj instanceof zu3) {
            this.e.add(TreeTypeAdapter.g(TypeToken.get(type), obj));
        }
        if (obj instanceof ja8) {
            this.e.add(TypeAdapters.a(TypeToken.get(type), (ja8) obj));
        }
        return this;
    }

    public c03 d() {
        this.p = true;
        return this;
    }

    public c03 e() {
        this.n = true;
        return this;
    }
}
