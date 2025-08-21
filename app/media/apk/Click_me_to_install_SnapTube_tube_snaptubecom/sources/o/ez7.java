package o;

import snap.clean.boost.fast.security.master.data.GarbageType;
/* loaded from: classes5.dex */
public final class ez7 extends p {
    @Override // o.p
    public GarbageType c() {
        return GarbageType.TYPE_TEMP;
    }

    @Override // o.p
    public boolean d(String str, long j) {
        cr3.f(str, "name");
        if (j <= 0) {
            return false;
        }
        return xs4.f(str);
    }
}
