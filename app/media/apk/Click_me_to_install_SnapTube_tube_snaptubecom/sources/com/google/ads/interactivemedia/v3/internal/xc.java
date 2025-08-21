package com.google.ads.interactivemedia.v3.internal;

import java.util.Map;
import java.util.Set;
/* loaded from: classes2.dex */
public final class xc extends wz {
    private final yo<String, wz> a = new yo<>();

    public final void a(String str, wz wzVar) {
        if (wzVar == null) {
            wzVar = xb.a;
        }
        this.a.put(str, wzVar);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof xc) || !((xc) obj).a.equals(this.a)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final Set<Map.Entry<String, wz>> h() {
        return this.a.entrySet();
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
