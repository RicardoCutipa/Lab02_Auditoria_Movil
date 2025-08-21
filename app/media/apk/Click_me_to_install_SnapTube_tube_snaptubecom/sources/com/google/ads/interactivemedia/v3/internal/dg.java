package com.google.ads.interactivemedia.v3.internal;

import android.media.AudioManager;
import android.util.Log;
/* loaded from: classes2.dex */
final class dg implements AudioManager.OnAudioFocusChangeListener {
    private final /* synthetic */ df a;

    private dg(df dfVar) {
        this.a = dfVar;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        float f;
        if (i != -3) {
            if (i != -2) {
                if (i != -1) {
                    if (i != 1) {
                        StringBuilder sb = new StringBuilder(38);
                        sb.append("Unknown focus change type: ");
                        sb.append(i);
                        Log.w("AudioFocusManager", sb.toString());
                        return;
                    }
                    df.a(this.a, 1);
                } else {
                    df.a(this.a, -1);
                }
            } else {
                df.a(this.a, 2);
            }
        } else if (df.a(this.a)) {
            df.a(this.a, 2);
        } else {
            df.a(this.a, 3);
        }
        int b = df.b(this.a);
        if (b != -1) {
            if (b != 0) {
                if (b != 1) {
                    if (b != 2) {
                        if (b != 3) {
                            int b2 = df.b(this.a);
                            StringBuilder sb2 = new StringBuilder(38);
                            sb2.append("Unknown audio focus state: ");
                            sb2.append(b2);
                            throw new IllegalStateException(sb2.toString());
                        }
                    } else {
                        df.c(this.a).b(0);
                    }
                } else {
                    df.c(this.a).b(1);
                }
            }
        } else {
            df.c(this.a).b(-1);
            df.a(this.a, true);
        }
        if (df.b(this.a) == 3) {
            f = 0.2f;
        } else {
            f = 1.0f;
        }
        if (df.d(this.a) != f) {
            df.a(this.a, f);
            df.c(this.a).a();
        }
    }

    public /* synthetic */ dg(df dfVar, byte b) {
        this(dfVar);
    }
}
