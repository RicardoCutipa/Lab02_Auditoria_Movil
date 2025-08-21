package o;

import android.opengl.GLES20;
import com.google.android.exoplayer2.video.spherical.Projection;
import java.nio.Buffer;
import java.nio.FloatBuffer;
/* loaded from: classes2.dex */
public final class a66 {
    public static final String[] j = {"uniform mat4 uMvpMatrix;", "uniform mat3 uTexMatrix;", "attribute vec4 aPosition;", "attribute vec2 aTexCoords;", "varying vec2 vTexCoords;", "void main() {", "  gl_Position = uMvpMatrix * aPosition;", "  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;", "}"};
    public static final String[] k = {"#extension GL_OES_EGL_image_external : require", "precision mediump float;", "uniform samplerExternalOES uTexture;", "varying vec2 vTexCoords;", "void main() {", "  gl_FragColor = texture2D(uTexture, vTexCoords);", "}"};
    public static final float[] l = {1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};
    public static final float[] m = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 0.5f, 1.0f};
    public static final float[] n = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* renamed from: o  reason: collision with root package name */
    public static final float[] f525o = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};
    public static final float[] p = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.5f, 1.0f, 1.0f};
    public int a;
    public a b;
    public a c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;

    /* loaded from: classes2.dex */
    public static class a {
        public final int a;
        public final FloatBuffer b;
        public final FloatBuffer c;
        public final int d;

        public a(Projection.b bVar) {
            this.a = bVar.a();
            this.b = ux2.f(bVar.c);
            this.c = ux2.f(bVar.d);
            int i = bVar.b;
            if (i != 1) {
                if (i != 2) {
                    this.d = 4;
                    return;
                } else {
                    this.d = 6;
                    return;
                }
            }
            this.d = 5;
        }
    }

    public static boolean c(Projection projection) {
        Projection.a aVar = projection.a;
        Projection.a aVar2 = projection.b;
        if (aVar.b() != 1 || aVar.a(0).a != 0 || aVar2.b() != 1 || aVar2.a(0).a != 0) {
            return false;
        }
        return true;
    }

    public void a(int i, float[] fArr, boolean z) {
        a aVar;
        float[] fArr2;
        if (z) {
            aVar = this.c;
        } else {
            aVar = this.b;
        }
        if (aVar == null) {
            return;
        }
        GLES20.glUseProgram(this.d);
        ux2.b();
        GLES20.glEnableVertexAttribArray(this.g);
        GLES20.glEnableVertexAttribArray(this.h);
        ux2.b();
        int i2 = this.a;
        if (i2 == 1) {
            if (z) {
                fArr2 = n;
            } else {
                fArr2 = m;
            }
        } else if (i2 == 2) {
            if (z) {
                fArr2 = p;
            } else {
                fArr2 = f525o;
            }
        } else {
            fArr2 = l;
        }
        GLES20.glUniformMatrix3fv(this.f, 1, false, fArr2, 0);
        GLES20.glUniformMatrix4fv(this.e, 1, false, fArr, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i);
        GLES20.glUniform1i(this.i, 0);
        ux2.b();
        GLES20.glVertexAttribPointer(this.g, 3, 5126, false, 12, (Buffer) aVar.b);
        ux2.b();
        GLES20.glVertexAttribPointer(this.h, 2, 5126, false, 8, (Buffer) aVar.c);
        ux2.b();
        GLES20.glDrawArrays(aVar.d, 0, aVar.a);
        ux2.b();
        GLES20.glDisableVertexAttribArray(this.g);
        GLES20.glDisableVertexAttribArray(this.h);
    }

    public void b() {
        int d = ux2.d(j, k);
        this.d = d;
        this.e = GLES20.glGetUniformLocation(d, "uMvpMatrix");
        this.f = GLES20.glGetUniformLocation(this.d, "uTexMatrix");
        this.g = GLES20.glGetAttribLocation(this.d, "aPosition");
        this.h = GLES20.glGetAttribLocation(this.d, "aTexCoords");
        this.i = GLES20.glGetUniformLocation(this.d, "uTexture");
    }

    public void d(Projection projection) {
        if (!c(projection)) {
            return;
        }
        this.a = projection.c;
        a aVar = new a(projection.a.a(0));
        this.b = aVar;
        if (!projection.d) {
            aVar = new a(projection.b.a(0));
        }
        this.c = aVar;
    }
}
