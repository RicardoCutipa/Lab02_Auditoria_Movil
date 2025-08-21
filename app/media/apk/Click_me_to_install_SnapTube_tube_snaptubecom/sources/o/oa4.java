package o;

import snap.clean.boost.fast.security.master.data.GarbageType;
/* loaded from: classes5.dex */
public final class oa4 extends p {
    @Override // o.p
    public GarbageType c() {
        return GarbageType.TYPE_AD;
    }

    @Override // o.p
    public boolean d(String str, long j) {
        cr3.f(str, "name");
        if (j <= 0) {
            return false;
        }
        return xs4.e(str);
    }
}
