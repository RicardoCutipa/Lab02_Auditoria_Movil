package o;

import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.opengl.Matrix;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.video.spherical.Projection;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes2.dex */
public final class du6 implements sn8, og0 {
    public int i;
    public SurfaceTexture j;
    public byte[] m;
    public final AtomicBoolean a = new AtomicBoolean();
    public final AtomicBoolean b = new AtomicBoolean(true);
    public final a66 c = new a66();
    public final ot2 d = new ot2();
    public final k38 e = new k38();
    public final k38 f = new k38();
    public final float[] g = new float[16];
    public final float[] h = new float[16];
    public volatile int k = 0;
    public int l = -1;

    @Override // o.sn8
    public void b(long j, long j2, Format format, MediaFormat mediaFormat) {
        this.e.a(j2, Long.valueOf(j));
        i(format.t, format.s, j2);
    }

    public void c(float[] fArr, boolean z) {
        GLES20.glClear(16384);
        ux2.b();
        if (this.a.compareAndSet(true, false)) {
            ((SurfaceTexture) ju.e(this.j)).updateTexImage();
            ux2.b();
            if (this.b.compareAndSet(true, false)) {
                Matrix.setIdentityM(this.g, 0);
            }
            long timestamp = this.j.getTimestamp();
            Long l = (Long) this.e.g(timestamp);
            if (l != null) {
                this.d.c(this.g, l.longValue());
            }
            Projection projection = (Projection) this.f.i(timestamp);
            if (projection != null) {
                this.c.d(projection);
            }
        }
        Matrix.multiplyMM(this.h, 0, fArr, 0, this.g, 0);
        this.c.a(this.i, this.h, z);
    }

    @Override // o.og0
    public void d(long j, float[] fArr) {
        this.d.e(j, fArr);
    }

    public SurfaceTexture e() {
        GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
        ux2.b();
        this.c.b();
        ux2.b();
        this.i = ux2.g();
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.i);
        this.j = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: o.cu6
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                du6.this.f(surfaceTexture2);
            }
        });
        return this.j;
    }

    public final /* synthetic */ void f(SurfaceTexture surfaceTexture) {
        this.a.set(true);
    }

    public void g(int i) {
        this.k = i;
    }

    @Override // o.og0
    public void h() {
        this.e.c();
        this.d.d();
        this.b.set(true);
    }

    public final void i(byte[] bArr, int i, long j) {
        Projection projection;
        byte[] bArr2 = this.m;
        int i2 = this.l;
        this.m = bArr;
        if (i == -1) {
            i = this.k;
        }
        this.l = i;
        if (i2 == i && Arrays.equals(bArr2, this.m)) {
            return;
        }
        byte[] bArr3 = this.m;
        if (bArr3 != null) {
            projection = com.google.android.exoplayer2.video.spherical.a.a(bArr3, this.l);
        } else {
            projection = null;
        }
        if (projection == null || !a66.c(projection)) {
            projection = Projection.b(this.l);
        }
        this.f.a(j, projection);
    }
}
