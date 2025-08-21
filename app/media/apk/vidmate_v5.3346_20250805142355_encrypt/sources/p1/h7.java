package p1;

import d.e;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
/* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
/* loaded from: classes.dex */
public final class h7 {

    /* renamed from: a  reason: collision with root package name */
    public String f3612a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f3613b;

    /* renamed from: c  reason: collision with root package name */
    public n1.w0 f3614c;

    /* renamed from: d  reason: collision with root package name */
    public BitSet f3615d;
    public BitSet e;

    /* renamed from: f  reason: collision with root package name */
    public Map<Integer, Long> f3616f;

    /* renamed from: g  reason: collision with root package name */
    public d.b f3617g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ f7 f3618h;

    public h7() {
        throw null;
    }

    public h7(f7 f7Var, String str) {
        this.f3618h = f7Var;
        this.f3612a = str;
        this.f3613b = true;
        this.f3615d = new BitSet();
        this.e = new BitSet();
        this.f3616f = new d.b();
        this.f3617g = new d.b();
    }

    public final void a(m7 m7Var) {
        int a6 = m7Var.a();
        Boolean bool = m7Var.f3810c;
        if (bool != null) {
            this.e.set(a6, bool.booleanValue());
        }
        Boolean bool2 = m7Var.f3811d;
        if (bool2 != null) {
            this.f3615d.set(a6, bool2.booleanValue());
        }
        if (m7Var.e != null) {
            Long l6 = this.f3616f.get(Integer.valueOf(a6));
            long longValue = m7Var.e.longValue() / 1000;
            if (l6 == null || longValue > l6.longValue()) {
                this.f3616f.put(Integer.valueOf(a6), Long.valueOf(longValue));
            }
        }
        if (m7Var.f3812f != null) {
            List list = (List) this.f3617g.get(Integer.valueOf(a6));
            if (list == null) {
                list = new ArrayList();
                this.f3617g.put(Integer.valueOf(a6), list);
            }
            if (m7Var.e()) {
                list.clear();
            }
            n1.n7.b();
            if (this.f3618h.r().x(this.f3612a, m.f3723g0) && m7Var.f()) {
                list.clear();
            }
            n1.n7.b();
            if (this.f3618h.r().x(this.f3612a, m.f3723g0)) {
                long longValue2 = m7Var.f3812f.longValue() / 1000;
                if (!list.contains(Long.valueOf(longValue2))) {
                    list.add(Long.valueOf(longValue2));
                    return;
                }
                return;
            }
            list.add(Long.valueOf(m7Var.f3812f.longValue() / 1000));
        }
    }

    public h7(f7 f7Var, String str, n1.w0 w0Var, BitSet bitSet, BitSet bitSet2, d.b bVar, d.b bVar2) {
        this.f3618h = f7Var;
        this.f3612a = str;
        this.f3615d = bitSet;
        this.e = bitSet2;
        this.f3616f = bVar;
        this.f3617g = new d.b();
        Iterator it = ((e.c) bVar2.keySet()).iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            ArrayList arrayList = new ArrayList();
            arrayList.add((Long) bVar2.get(num));
            this.f3617g.put(num, arrayList);
        }
        this.f3613b = false;
        this.f3614c = w0Var;
    }
}
