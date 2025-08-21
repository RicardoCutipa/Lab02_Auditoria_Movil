package com.google.android.exoplayer2.drm;

import android.os.Looper;
import com.google.android.exoplayer2.drm.DrmSession;
import o.nx1;
/* loaded from: classes2.dex */
public interface a {
    public static final a a = new C0210a();

    /* renamed from: com.google.android.exoplayer2.drm.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0210a implements a {
        @Override // com.google.android.exoplayer2.drm.a
        public boolean a(DrmInitData drmInitData) {
            return false;
        }

        @Override // com.google.android.exoplayer2.drm.a
        public Class b(DrmInitData drmInitData) {
            return null;
        }

        @Override // com.google.android.exoplayer2.drm.a
        public /* synthetic */ DrmSession c(Looper looper, int i) {
            return nx1.a(this, looper, i);
        }

        @Override // com.google.android.exoplayer2.drm.a
        public DrmSession d(Looper looper, DrmInitData drmInitData) {
            return new b(new DrmSession.DrmSessionException(new UnsupportedDrmException(1)));
        }

        @Override // com.google.android.exoplayer2.drm.a
        public /* synthetic */ void prepare() {
            nx1.b(this);
        }

        @Override // com.google.android.exoplayer2.drm.a
        public /* synthetic */ void release() {
            nx1.c(this);
        }
    }

    boolean a(DrmInitData drmInitData);

    Class b(DrmInitData drmInitData);

    DrmSession c(Looper looper, int i);

    DrmSession d(Looper looper, DrmInitData drmInitData);

    void prepare();

    void release();
}
