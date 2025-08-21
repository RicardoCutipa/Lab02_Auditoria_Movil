package o;

import com.google.android.exoplayer2.drm.DrmSession;
/* loaded from: classes2.dex */
public abstract /* synthetic */ class mx1 {
    public static void a(DrmSession drmSession, DrmSession drmSession2) {
        if (drmSession == drmSession2) {
            return;
        }
        if (drmSession2 != null) {
            drmSession2.a();
        }
        if (drmSession != null) {
            drmSession.release();
        }
    }
}
