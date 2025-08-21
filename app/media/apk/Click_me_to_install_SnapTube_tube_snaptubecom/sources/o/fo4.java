package o;

import android.media.session.MediaSessionManager;
/* loaded from: classes.dex */
public final class fo4 extends go4 {
    public final MediaSessionManager.RemoteUserInfo d;

    public fo4(String str, int i, int i2) {
        super(str, i, i2);
        this.d = bo4.a(str, i, i2);
    }

    public static String a(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
        String packageName;
        packageName = remoteUserInfo.getPackageName();
        return packageName;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public fo4(android.media.session.MediaSessionManager.RemoteUserInfo r4) {
        /*
            r3 = this;
            java.lang.String r0 = o.co4.a(r4)
            int r1 = o.do4.a(r4)
            int r2 = o.eo4.a(r4)
            r3.<init>(r0, r1, r2)
            r3.d = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o.fo4.<init>(android.media.session.MediaSessionManager$RemoteUserInfo):void");
    }
}
