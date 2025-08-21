package com.google.ads.interactivemedia.v3.internal;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import java.util.Iterator;
/* loaded from: classes2.dex */
final class cp implements SurfaceHolder.Callback, TextureView.SurfaceTextureListener, dh, dl, vu {
    private final /* synthetic */ cn a;

    private cp(cn cnVar) {
        this.a = cnVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.vu
    public final void a(ew ewVar) {
        Iterator it2 = cn.a(this.a).iterator();
        while (it2.hasNext()) {
            ((vu) it2.next()).a(ewVar);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.vu
    public final void b(ew ewVar) {
        Iterator it2 = cn.a(this.a).iterator();
        while (it2.hasNext()) {
            ((vu) it2.next()).b(ewVar);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.dl
    public final void c(ew ewVar) {
        Iterator it2 = cn.d(this.a).iterator();
        while (it2.hasNext()) {
            ((dl) it2.next()).c(ewVar);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.dl
    public final void d(ew ewVar) {
        Iterator it2 = cn.d(this.a).iterator();
        while (it2.hasNext()) {
            ((dl) it2.next()).d(ewVar);
        }
        cn.a(this.a, 0);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        cn.a(this.a, new Surface(surfaceTexture), true);
        cn.a(this.a, i, i2);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        cn.a(this.a, (Surface) null, true);
        cn.a(this.a, 0, 0);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        cn.a(this.a, i, i2);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        cn.a(this.a, i2, i3);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        cn.a(this.a, surfaceHolder.getSurface(), false);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        cn.a(this.a, (Surface) null, false);
        cn.a(this.a, 0, 0);
    }

    public /* synthetic */ cp(cn cnVar, byte b) {
        this(cnVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.vu
    public final void a(String str, long j, long j2) {
        Iterator it2 = cn.a(this.a).iterator();
        while (it2.hasNext()) {
            ((vu) it2.next()).a(str, j, j2);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.dl
    public final void b(String str, long j, long j2) {
        Iterator it2 = cn.d(this.a).iterator();
        while (it2.hasNext()) {
            ((dl) it2.next()).b(str, j, j2);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.vu
    public final void a(bs bsVar) {
        Iterator it2 = cn.a(this.a).iterator();
        while (it2.hasNext()) {
            ((vu) it2.next()).a(bsVar);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.dl
    public final void b(bs bsVar) {
        Iterator it2 = cn.d(this.a).iterator();
        while (it2.hasNext()) {
            ((dl) it2.next()).b(bsVar);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.vu
    public final void a(int i, long j) {
        Iterator it2 = cn.a(this.a).iterator();
        while (it2.hasNext()) {
            ((vu) it2.next()).a(i, j);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.dh
    public final void b(int i) {
        cn cnVar = this.a;
        cn.a(cnVar, cnVar.b(), i);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.vu
    public final void a(int i, int i2, int i3, float f) {
        Iterator it2 = cn.b(this.a).iterator();
        while (it2.hasNext()) {
            vt vtVar = (vt) it2.next();
            if (!cn.a(this.a).contains(vtVar)) {
                vtVar.a(i, i2, i3, f);
            }
        }
        Iterator it3 = cn.a(this.a).iterator();
        while (it3.hasNext()) {
            ((vu) it3.next()).a(i, i2, i3, f);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.vu
    public final void a(Surface surface) {
        if (cn.c(this.a) == surface) {
            Iterator it2 = cn.b(this.a).iterator();
            while (it2.hasNext()) {
                ((vt) it2.next()).d();
            }
        }
        Iterator it3 = cn.a(this.a).iterator();
        while (it3.hasNext()) {
            ((vu) it3.next()).a(surface);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.dl
    public final void a(int i) {
        if (cn.e(this.a) == i) {
            return;
        }
        cn.a(this.a, i);
        Iterator it2 = cn.f(this.a).iterator();
        while (it2.hasNext()) {
            di diVar = (di) it2.next();
            if (!cn.d(this.a).contains(diVar)) {
                diVar.a(i);
            }
        }
        Iterator it3 = cn.d(this.a).iterator();
        while (it3.hasNext()) {
            ((dl) it3.next()).a(i);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.dl
    public final void a(int i, long j, long j2) {
        Iterator it2 = cn.d(this.a).iterator();
        while (it2.hasNext()) {
            ((dl) it2.next()).a(i, j, j2);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.dh
    public final void a() {
        cn.g(this.a);
    }
}
