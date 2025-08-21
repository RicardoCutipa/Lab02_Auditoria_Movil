package o;

import com.mbridge.msdk.MBridgeConstans;
import snap.clean.boost.fast.security.master.data.GarbageType;
import snap.clean.boost.fast.security.master.data.JunkInfo;
/* loaded from: classes5.dex */
public final class a01 extends p {
    @Override // o.p
    public JunkInfo b(String str, long j, String str2, long j2) {
        cr3.f(str, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        cr3.f(str2, "name");
        JunkInfo b = super.b(str, j, str2, j2);
        b.setCheck(false);
        return b;
    }

    @Override // o.p
    public GarbageType c() {
        return GarbageType.TYPE_COMPRESSED_FILE;
    }

    @Override // o.p
    public boolean d(String str, long j) {
        cr3.f(str, "name");
        if (j <= 0) {
            return false;
        }
        return xs4.d(str);
    }
}
