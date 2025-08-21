package com.google.ads.interactivemedia.v3.internal;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Rect;
import android.media.AudioManager;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
/* loaded from: classes2.dex */
public class adt {
    private final aeb a;
    private String b;
    private View c;
    private aca d;
    private abz e;
    private Activity f;
    private boolean g;

    public adt(String str, aeb aebVar, View view) {
        this(str, aebVar, view, new aca((byte) 0));
    }

    private DisplayMetrics i() {
        return this.c.getContext().getResources().getDisplayMetrics();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Application j() {
        Context applicationContext = this.c.getContext().getApplicationContext();
        if (applicationContext instanceof Application) {
            return (Application) applicationContext;
        }
        return null;
    }

    public void a(String str, String str2) {
        this.a.b(new ado(adq.activityMonitor, adr.viewability, this.b, a(str, str2, "", "")));
    }

    public void b() {
        this.a.a(this.b);
    }

    @TargetApi(14)
    public void c() {
        Application j;
        if (!this.g || (j = j()) == null) {
            return;
        }
        abz abzVar = new abz(this);
        this.e = abzVar;
        j.registerActivityLifecycleCallbacks(abzVar);
    }

    @TargetApi(14)
    public void d() {
        abz abzVar;
        Application j = j();
        if (j == null || (abzVar = this.e) == null) {
            return;
        }
        j.unregisterActivityLifecycleCallbacks(abzVar);
    }

    public double e() {
        AudioManager audioManager = (AudioManager) this.c.getContext().getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        if (audioManager != null) {
            return audioManager.getStreamVolume(3) / audioManager.getStreamMaxVolume(3);
        }
        return 0.0d;
    }

    public boolean f() {
        if (this.c.getGlobalVisibleRect(new Rect()) && this.c.isShown()) {
            return false;
        }
        return true;
    }

    public com.google.ads.interactivemedia.v3.impl.data.v g() {
        return a(com.google.ads.interactivemedia.v3.impl.data.v.builder().locationOnScreenOfView(this.c).build(), i().density);
    }

    public com.google.ads.interactivemedia.v3.impl.data.v h() {
        boolean z;
        Rect rect = new Rect();
        boolean globalVisibleRect = this.c.getGlobalVisibleRect(rect);
        if (this.c.getWindowToken() != null) {
            z = true;
        } else {
            z = false;
        }
        if (!globalVisibleRect || !z || !this.c.isShown()) {
            rect.set(0, 0, 0, 0);
        }
        return a(com.google.ads.interactivemedia.v3.impl.data.v.builder().left(rect.left).top(rect.top).height(rect.height()).width(rect.width()).build(), i().density);
    }

    public adt(String str, aeb aebVar, View view, aca acaVar) {
        this.b = str;
        this.a = aebVar;
        this.c = view;
        this.d = acaVar;
        this.f = null;
        this.e = null;
        this.g = false;
    }

    public void a(String str, String str2, String str3) {
        this.a.b(new ado(adq.activityMonitor, adr.viewability, this.b, a(str, str2, str3, "")));
    }

    private static int a(int i, float f) {
        return (int) Math.ceil(i / f);
    }

    private static com.google.ads.interactivemedia.v3.impl.data.v a(com.google.ads.interactivemedia.v3.impl.data.v vVar, float f) {
        return com.google.ads.interactivemedia.v3.impl.data.v.builder().left(a(vVar.left(), f)).top(a(vVar.top(), f)).height(a(vVar.height(), f)).width(a(vVar.width(), f)).build();
    }

    public void a(boolean z) {
        this.g = z;
    }

    public void a() {
        this.a.a(this, this.b);
    }

    public com.google.ads.interactivemedia.v3.impl.data.a a(String str, String str2, String str3, String str4) {
        com.google.ads.interactivemedia.v3.impl.data.v g = g();
        com.google.ads.interactivemedia.v3.impl.data.v h = h();
        boolean isAttachedToWindow = ViewCompat.isAttachedToWindow(this.c);
        return com.google.ads.interactivemedia.v3.impl.data.a.builder().queryId(str).eventId(str2).vastEvent(str3).appState(str4).nativeTime(this.d.a()).nativeVolume(e()).nativeViewAttached(isAttachedToWindow).nativeViewHidden(f()).nativeViewBounds(g).nativeViewVisibleBounds(h).build();
    }
}
