package com.bykv.vk.openvk.preload.a;

import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
public final class k extends h {
    private final com.bykv.vk.openvk.preload.a.b.g<String, h> a = new com.bykv.vk.openvk.preload.a.b.g<>();

    public final void a(String str, h hVar) {
        com.bykv.vk.openvk.preload.a.b.g<String, h> gVar = this.a;
        if (hVar == null) {
            hVar = j.a;
        }
        gVar.put(str, hVar);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof k) || !((k) obj).a.equals(this.a)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final Set<Map.Entry<String, h>> g() {
        return this.a.entrySet();
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
