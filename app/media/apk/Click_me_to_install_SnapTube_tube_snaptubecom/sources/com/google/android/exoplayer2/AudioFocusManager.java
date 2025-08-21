package com.google.android.exoplayer2;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import com.google.android.exoplayer2.AudioFocusManager;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import o.ga4;
import o.ju;
import o.jv;
import o.ni8;
import o.sv;
import o.tv;
import o.uv;
/* loaded from: classes2.dex */
public final class AudioFocusManager {
    public final AudioManager a;
    public final a b;
    public b c;
    public jv d;
    public int f;
    public AudioFocusRequest h;
    public boolean i;
    public float g = 1.0f;
    public int e = 0;

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface PlayerCommand {
    }

    /* loaded from: classes2.dex */
    public class a implements AudioManager.OnAudioFocusChangeListener {
        public final Handler a;

        public a(Handler handler) {
            this.a = handler;
        }

        public final /* synthetic */ void b(int i) {
            AudioFocusManager.this.g(i);
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(final int i) {
            this.a.post(new Runnable() { // from class: o.aw
                @Override // java.lang.Runnable
                public final void run() {
                    AudioFocusManager.a.this.b(i);
                }
            });
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        void h(float f);

        void j(int i);
    }

    public AudioFocusManager(Context context, Handler handler, b bVar) {
        this.a = (AudioManager) context.getApplicationContext().getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        this.c = bVar;
        this.b = new a(handler);
    }

    public final void a() {
        if (this.e == 0) {
            return;
        }
        if (ni8.a >= 26) {
            c();
        } else {
            b();
        }
        l(0);
    }

    public final void b() {
        this.a.abandonAudioFocus(this.b);
    }

    public final void c() {
        AudioFocusRequest audioFocusRequest = this.h;
        if (audioFocusRequest != null) {
            this.a.abandonAudioFocusRequest(audioFocusRequest);
        }
    }

    public final void e(int i) {
        b bVar = this.c;
        if (bVar != null) {
            bVar.j(i);
        }
    }

    public float f() {
        return this.g;
    }

    public final void g(int i) {
        if (i != -3 && i != -2) {
            if (i != -1) {
                if (i != 1) {
                    ga4.i("AudioFocusManager", "Unknown focus change type: " + i);
                    return;
                }
                l(1);
                e(1);
                return;
            }
            e(-1);
            a();
        } else if (i != -2 && !o()) {
            l(3);
        } else {
            e(0);
            l(2);
        }
    }

    public void h() {
        this.c = null;
        a();
    }

    public final int i() {
        int j;
        if (this.e == 1) {
            return 1;
        }
        if (ni8.a >= 26) {
            j = k();
        } else {
            j = j();
        }
        if (j == 1) {
            l(1);
            return 1;
        }
        l(0);
        return -1;
    }

    public final int j() {
        return this.a.requestAudioFocus(this.b, ni8.X(((jv) ju.e(this.d)).c), this.f);
    }

    public final int k() {
        AudioFocusRequest.Builder a2;
        AudioFocusRequest.Builder audioAttributes;
        AudioFocusRequest.Builder willPauseWhenDucked;
        AudioFocusRequest.Builder onAudioFocusChangeListener;
        AudioFocusRequest build;
        int requestAudioFocus;
        AudioFocusRequest audioFocusRequest = this.h;
        if (audioFocusRequest == null || this.i) {
            if (audioFocusRequest == null) {
                uv.a();
                a2 = sv.a(this.f);
            } else {
                uv.a();
                a2 = tv.a(this.h);
            }
            boolean o2 = o();
            audioAttributes = a2.setAudioAttributes(((jv) ju.e(this.d)).a());
            willPauseWhenDucked = audioAttributes.setWillPauseWhenDucked(o2);
            onAudioFocusChangeListener = willPauseWhenDucked.setOnAudioFocusChangeListener(this.b);
            build = onAudioFocusChangeListener.build();
            this.h = build;
            this.i = false;
        }
        requestAudioFocus = this.a.requestAudioFocus(this.h);
        return requestAudioFocus;
    }

    public final void l(int i) {
        float f;
        if (this.e == i) {
            return;
        }
        this.e = i;
        if (i == 3) {
            f = 0.2f;
        } else {
            f = 1.0f;
        }
        if (this.g == f) {
            return;
        }
        this.g = f;
        b bVar = this.c;
        if (bVar != null) {
            bVar.h(f);
        }
    }

    public final boolean m(int i) {
        if (i == 1 || this.f != 1) {
            return true;
        }
        return false;
    }

    public int n(boolean z, int i) {
        if (m(i)) {
            a();
            if (!z) {
                return -1;
            }
            return 1;
        } else if (!z) {
            return -1;
        } else {
            return i();
        }
    }

    public final boolean o() {
        jv jvVar = this.d;
        if (jvVar != null && jvVar.a == 1) {
            return true;
        }
        return false;
    }
}
