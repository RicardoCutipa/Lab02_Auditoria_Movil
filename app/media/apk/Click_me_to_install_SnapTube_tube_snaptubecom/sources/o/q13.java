package o;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
/* loaded from: classes5.dex */
public final class q13 extends zh4 {
    public final j37 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q13(ux3 ux3Var, ux3 ux3Var2) {
        super(ux3Var, ux3Var2, null);
        cr3.f(ux3Var, "kSerializer");
        cr3.f(ux3Var2, "vSerializer");
        this.c = new p13(ux3Var.getDescriptor(), ux3Var2.getDescriptor());
    }

    @Override // o.zh4, o.ux3, o.t37, o.vk1
    public j37 getDescriptor() {
        return this.c;
    }

    @Override // o.d0
    /* renamed from: q */
    public HashMap a() {
        return new HashMap();
    }

    @Override // o.d0
    /* renamed from: r */
    public int b(HashMap hashMap) {
        cr3.f(hashMap, "<this>");
        return hashMap.size() * 2;
    }

    @Override // o.d0
    /* renamed from: s */
    public void c(HashMap hashMap, int i) {
        cr3.f(hashMap, "<this>");
    }

    @Override // o.d0
    /* renamed from: t */
    public Iterator d(Map map) {
        cr3.f(map, "<this>");
        return map.entrySet().iterator();
    }

    @Override // o.d0
    /* renamed from: u */
    public int e(Map map) {
        cr3.f(map, "<this>");
        return map.size();
    }

    @Override // o.d0
    /* renamed from: v */
    public HashMap k(Map map) {
        HashMap hashMap;
        cr3.f(map, "<this>");
        if (map instanceof HashMap) {
            hashMap = (HashMap) map;
        } else {
            hashMap = null;
        }
        if (hashMap == null) {
            return new HashMap(map);
        }
        return hashMap;
    }

    @Override // o.d0
    /* renamed from: w */
    public Map l(HashMap hashMap) {
        cr3.f(hashMap, "<this>");
        return hashMap;
    }
}
