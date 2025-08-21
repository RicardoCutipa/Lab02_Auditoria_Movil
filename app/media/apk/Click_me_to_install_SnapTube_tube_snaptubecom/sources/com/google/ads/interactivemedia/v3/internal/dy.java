package com.google.ads.interactivemedia.v3.internal;

import android.media.AudioTrack;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class dy {
    private final dz a;
    private int b;
    private long c;
    private long d;
    private long e;
    private long f;

    public dy(AudioTrack audioTrack) {
        if (vf.a >= 19) {
            this.a = new dz(audioTrack);
            e();
            return;
        }
        this.a = null;
        a(3);
    }

    public final boolean a(long j) {
        dz dzVar = this.a;
        if (dzVar == null || j - this.e < this.d) {
            return false;
        }
        this.e = j;
        boolean a = dzVar.a();
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            throw new IllegalStateException();
                        }
                    } else if (a) {
                        e();
                    }
                } else if (!a) {
                    e();
                }
            } else if (a) {
                if (this.a.c() > this.f) {
                    a(2);
                }
            } else {
                e();
            }
        } else if (a) {
            if (this.a.b() < this.c) {
                return false;
            }
            this.f = this.a.c();
            a(1);
        } else if (j - this.c > 500000) {
            a(3);
        }
        return a;
    }

    public final void b() {
        if (this.b == 4) {
            e();
        }
    }

    public final boolean c() {
        int i = this.b;
        if (i == 1 || i == 2) {
            return true;
        }
        return false;
    }

    public final boolean d() {
        if (this.b == 2) {
            return true;
        }
        return false;
    }

    public final void e() {
        if (this.a != null) {
            a(0);
        }
    }

    public final long f() {
        dz dzVar = this.a;
        if (dzVar != null) {
            return dzVar.b();
        }
        return C.TIME_UNSET;
    }

    public final long g() {
        dz dzVar = this.a;
        if (dzVar != null) {
            return dzVar.c();
        }
        return -1L;
    }

    public final void a() {
        a(4);
    }

    private final void a(int i) {
        this.b = i;
        if (i == 0) {
            this.e = 0L;
            this.f = -1L;
            this.c = System.nanoTime() / 1000;
            this.d = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
        } else if (i == 1) {
            this.d = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
        } else if (i == 2 || i == 3) {
            this.d = 10000000L;
        } else if (i == 4) {
            this.d = 500000L;
        } else {
            throw new IllegalStateException();
        }
    }
}
