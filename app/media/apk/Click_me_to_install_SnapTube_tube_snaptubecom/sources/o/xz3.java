package o;

import com.mbridge.msdk.MBridgeConstans;
import snap.clean.boost.fast.security.master.data.GarbageType;
import snap.clean.boost.fast.security.master.data.JunkInfo;
/* loaded from: classes5.dex */
public final class xz3 extends p {
    public final long a;

    public xz3(long j) {
        this.a = j;
    }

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
        return GarbageType.TYPE_LARGE_FILE;
    }

    @Override // o.p
    public boolean d(String str, long j) {
        cr3.f(str, "name");
        if (j > this.a) {
            return true;
        }
        return false;
    }

    public final JunkInfo e(JunkInfo junkInfo) {
        cr3.f(junkInfo, "origin");
        return f(junkInfo);
    }

    public final JunkInfo f(JunkInfo junkInfo) {
        boolean z;
        JunkInfo junkInfo2 = new JunkInfo();
        junkInfo2.setJunkSize(junkInfo.getJunkSize());
        junkInfo2.setJunkName(junkInfo.getJunkName());
        junkInfo2.setPath(junkInfo.getPath());
        junkInfo2.setChild(junkInfo.isChild());
        if (junkInfo.getJunkType() == GarbageType.TYPE_APK) {
            z = junkInfo.isCheck();
        } else {
            z = false;
        }
        junkInfo2.setCheck(z);
        junkInfo2.setVisible(junkInfo.isVisible());
        junkInfo2.setJunkType(c());
        return junkInfo2;
    }
}
