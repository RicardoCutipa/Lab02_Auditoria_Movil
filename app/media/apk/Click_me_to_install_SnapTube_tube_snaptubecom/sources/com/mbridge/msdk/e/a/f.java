package com.mbridge.msdk.e.a;

import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
/* loaded from: classes2.dex */
public final class f implements v {
    private int a;
    private int b;
    private final int c;
    private final float d;

    public f() {
        this(DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS, 1, 1.0f);
    }

    @Override // com.mbridge.msdk.e.a.v
    public final int a() {
        return this.a;
    }

    @Override // com.mbridge.msdk.e.a.v
    public final int b() {
        return this.b;
    }

    public f(int i, int i2, float f) {
        this.a = i;
        this.c = i2;
        this.d = f;
    }

    @Override // com.mbridge.msdk.e.a.v
    public final void a(z zVar) throws z {
        int i = this.b + 1;
        this.b = i;
        int i2 = this.a;
        this.a = i2 + ((int) (i2 * this.d));
        if (i > this.c) {
            throw zVar;
        }
    }
}
