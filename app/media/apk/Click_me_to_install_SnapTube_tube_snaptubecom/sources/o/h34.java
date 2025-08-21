package o;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
/* loaded from: classes5.dex */
public final class h34 extends zh4 {
    public final j37 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h34(ux3 ux3Var, ux3 ux3Var2) {
        super(ux3Var, ux3Var2, null);
        cr3.f(ux3Var, "kSerializer");
        cr3.f(ux3Var2, "vSerializer");
        this.c = new g34(ux3Var.getDescriptor(), ux3Var2.getDescriptor());
    }

    @Override // o.zh4, o.ux3, o.t37, o.vk1
    public j37 getDescriptor() {
        return this.c;
    }

    @Override // o.d0
    /* renamed from: q */
    public LinkedHashMap a() {
        return new LinkedHashMap();
    }

    @Override // o.d0
    /* renamed from: r */
    public int b(LinkedHashMap linkedHashMap) {
        cr3.f(linkedHashMap, "<this>");
        return linkedHashMap.size() * 2;
    }

    @Override // o.d0
    /* renamed from: s */
    public void c(LinkedHashMap linkedHashMap, int i) {
        cr3.f(linkedHashMap, "<this>");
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
    public LinkedHashMap k(Map map) {
        LinkedHashMap linkedHashMap;
        cr3.f(map, "<this>");
        if (map instanceof LinkedHashMap) {
            linkedHashMap = (LinkedHashMap) map;
        } else {
            linkedHashMap = null;
        }
        if (linkedHashMap == null) {
            return new LinkedHashMap(map);
        }
        return linkedHashMap;
    }

    @Override // o.d0
    /* renamed from: w */
    public Map l(LinkedHashMap linkedHashMap) {
        cr3.f(linkedHashMap, "<this>");
        return linkedHashMap;
    }
}
