package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.drm.DrmSession;
import o.c72;
import o.ju;
/* loaded from: classes2.dex */
public final class b implements DrmSession {
    public final DrmSession.DrmSessionException a;

    public b(DrmSession.DrmSessionException drmSessionException) {
        this.a = (DrmSession.DrmSessionException) ju.e(drmSessionException);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public void a() {
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public boolean b() {
        return false;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public DrmSession.DrmSessionException getError() {
        return this.a;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public c72 getMediaCrypto() {
        return null;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public int getState() {
        return 1;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public void release() {
    }
}
