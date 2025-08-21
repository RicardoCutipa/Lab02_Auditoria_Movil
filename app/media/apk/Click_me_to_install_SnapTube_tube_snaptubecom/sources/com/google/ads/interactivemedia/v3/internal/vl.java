package com.google.ads.interactivemedia.v3.internal;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.view.Surface;
@TargetApi(17)
/* loaded from: classes2.dex */
public final class vl extends Surface {
    private static int a;
    private static boolean b;
    private final vm c;
    private boolean d;

    private vl(vm vmVar, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.c = vmVar;
    }

    public static synchronized boolean a(Context context) {
        int i;
        String eglQueryString;
        int i2;
        synchronized (vl.class) {
            try {
                if (!b) {
                    int i3 = vf.a;
                    if (i3 >= 24 && ((i3 >= 26 || (!"samsung".equals(vf.c) && !"XT1650".equals(vf.d))) && ((i3 >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) && (eglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && eglQueryString.contains("EGL_EXT_protected_content")))) {
                        i2 = eglQueryString.contains("EGL_KHR_surfaceless_context") ? 1 : 2;
                        a = i2;
                        b = true;
                    }
                    i2 = 0;
                    a = i2;
                    b = true;
                }
                i = a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return i != 0;
    }

    @Override // android.view.Surface
    public final void release() {
        super.release();
        synchronized (this.c) {
            try {
                if (!this.d) {
                    this.c.a();
                    this.d = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public /* synthetic */ vl(vm vmVar, SurfaceTexture surfaceTexture, boolean z, byte b2) {
        this(vmVar, surfaceTexture, z);
    }

    public static vl a(Context context, boolean z) {
        if (vf.a >= 17) {
            qi.c(!z || a(context));
            return new vm().a(z ? a : 0);
        }
        throw new UnsupportedOperationException("Unsupported prior to API level 17");
    }
}
