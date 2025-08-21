package o;

import android.media.session.MediaSessionManager;
import android.os.Build;
import android.text.TextUtils;
/* loaded from: classes.dex */
public final class zn4 {
    public ao4 a;

    public zn4(String str, int i, int i2) {
        if (str != null) {
            if (!TextUtils.isEmpty(str)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    this.a = new fo4(str, i, i2);
                    return;
                } else {
                    this.a = new go4(str, i, i2);
                    return;
                }
            }
            throw new IllegalArgumentException("packageName should be nonempty");
        }
        throw new NullPointerException("package shouldn't be null");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zn4)) {
            return false;
        }
        return this.a.equals(((zn4) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public zn4(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
        String a = fo4.a(remoteUserInfo);
        if (a != null) {
            if (!TextUtils.isEmpty(a)) {
                this.a = new fo4(remoteUserInfo);
                return;
            }
            throw new IllegalArgumentException("packageName should be nonempty");
        }
        throw new NullPointerException("package shouldn't be null");
    }
}
