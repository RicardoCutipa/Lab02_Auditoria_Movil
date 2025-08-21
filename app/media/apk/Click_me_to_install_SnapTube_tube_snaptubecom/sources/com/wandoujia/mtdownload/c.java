package com.wandoujia.mtdownload;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class c {
    public List a;

    /* loaded from: classes4.dex */
    public static class a {
        public long a;
        public long b;

        public a(long j, long j2) {
            this.a = j;
            this.b = j2;
        }

        public long e() {
            return this.a + this.b;
        }

        public long f() {
            return this.b;
        }

        public long g() {
            return this.a;
        }

        public String toString() {
            return "Section{start=" + this.a + ", length=" + this.b + '}';
        }
    }

    public c() {
    }

    public static c c(String str) {
        c cVar = new c();
        JSONArray jSONArray = new JSONArray(str);
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            cVar.l(jSONObject.getLong("start"), jSONObject.getLong("length"));
        }
        return cVar;
    }

    public int a() {
        List list = this.a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public long b() {
        List list = this.a;
        if (list != null && list.size() > 0) {
            List list2 = this.a;
            return ((a) list2.get(list2.size() - 1)).e();
        }
        return 0L;
    }

    public long d() {
        List<a> list = this.a;
        long j = 0;
        if (list == null) {
            return 0L;
        }
        for (a aVar : list) {
            j += aVar.b;
        }
        return j;
    }

    public final void e(a aVar, a aVar2) {
        aVar.b = Math.max(aVar.e(), aVar2.e()) - aVar.a;
    }

    public c f(long j, long j2) {
        if (d() > 0 && j2 > 0) {
            long j3 = j2 + j;
            int i = 0;
            while (i < this.a.size()) {
                a aVar = (a) this.a.get(i);
                if (aVar.g() >= j3) {
                    break;
                }
                if (aVar.e() > j) {
                    if (j <= aVar.g()) {
                        if (j3 < aVar.e()) {
                            aVar.b = aVar.e() - j3;
                            aVar.a = j3;
                        } else {
                            this.a.remove(i);
                        }
                    } else if (j3 >= aVar.e()) {
                        aVar.b = j - aVar.g();
                    } else {
                        this.a.add(new a(j3, aVar.e() - j3));
                        aVar.b = j - aVar.g();
                    }
                }
                i++;
            }
        }
        return this;
    }

    public c g(a aVar) {
        return f(aVar.a, aVar.b);
    }

    public c h(c cVar) {
        List<a> list;
        if (cVar != null && (list = cVar.a) != null) {
            for (a aVar : list) {
                g(aVar);
            }
        }
        return this;
    }

    public a[] i() {
        List list = this.a;
        if (list == null) {
            return new a[0];
        }
        return (a[]) list.toArray(new a[list.size()]);
    }

    public long j() {
        List list = this.a;
        if (list != null && !list.isEmpty()) {
            return ((a) this.a.get(0)).a;
        }
        return 0L;
    }

    public String k() {
        JSONArray jSONArray = new JSONArray();
        List<a> list = this.a;
        if (list != null) {
            for (a aVar : list) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("start", aVar.g());
                jSONObject.put("length", aVar.f());
                jSONArray.put(jSONObject);
            }
        }
        return jSONArray.toString();
    }

    public c l(long j, long j2) {
        return m(new a(j, j2));
    }

    public c m(a aVar) {
        if (aVar.b <= 0) {
            return this;
        }
        List list = this.a;
        if (list == null) {
            ArrayList arrayList = new ArrayList();
            this.a = arrayList;
            arrayList.add(aVar);
            return this;
        }
        int size = list.size();
        int i = 0;
        while (i < size && ((a) this.a.get(i)).a < aVar.a) {
            i++;
        }
        if (i > 0) {
            int i2 = i - 1;
            a aVar2 = (a) this.a.get(i2);
            if (aVar2.e() >= aVar.a) {
                e(aVar2, aVar);
                i = i2;
            } else {
                this.a.add(i, aVar);
            }
        } else {
            this.a.add(i, aVar);
        }
        a aVar3 = (a) this.a.get(i);
        while (true) {
            int i3 = i + 1;
            if (i3 >= this.a.size()) {
                break;
            }
            a aVar4 = (a) this.a.get(i3);
            if (aVar3.e() < aVar4.a) {
                break;
            }
            e(aVar3, aVar4);
            this.a.remove(i3);
        }
        return this;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Sections{count: " + a() + ", length: " + d() + ", sections: [");
        List<a> list = this.a;
        if (list != null) {
            for (a aVar : list) {
                sb.append("{ " + aVar.g() + ", " + aVar.f() + "}, ");
            }
        }
        sb.append("]}");
        return sb.toString();
    }

    public c(c cVar) {
        List<a> list;
        if (cVar == null || (list = cVar.a) == null) {
            return;
        }
        for (a aVar : list) {
            m(aVar);
        }
    }

    public c(long j, long j2) {
        l(j, j2);
    }
}
