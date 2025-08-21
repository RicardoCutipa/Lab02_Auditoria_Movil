package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
/* loaded from: classes2.dex */
public final class df {
    private final AudioManager a;
    private final dh c;
    private AudioFocusRequest f;
    private float e = 1.0f;
    private final dg b = new dg(this, (byte) 0);
    private int d = 0;

    public df(Context context, dh dhVar) {
        this.a = (AudioManager) context.getApplicationContext().getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        this.c = dhVar;
    }

    private final int c() {
        if (this.d != 0) {
            b(true);
        }
        return 1;
    }

    public final boolean d() {
        return false;
    }

    public final float a() {
        return this.e;
    }

    public final void b() {
        b(true);
    }

    public final void b(boolean z) {
        if (this.d == 0) {
            return;
        }
        if (vf.a >= 26) {
            AudioFocusRequest audioFocusRequest = this.f;
            if (audioFocusRequest != null) {
                this.a.abandonAudioFocusRequest(audioFocusRequest);
            }
        } else {
            this.a.abandonAudioFocus(this.b);
        }
        this.d = 0;
    }

    public final int a(boolean z) {
        if (z) {
            return c();
        }
        return -1;
    }

    public final int a(boolean z, int i) {
        if (!z) {
            b(false);
            return -1;
        } else if (i == 1) {
            return z ? 1 : -1;
        } else {
            return c();
        }
    }
}
