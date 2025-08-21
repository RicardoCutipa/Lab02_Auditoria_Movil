package o;

import android.view.animation.Interpolator;
/* loaded from: classes4.dex */
public final class jl7 implements Interpolator {
    public final float a;

    public jl7(float f) {
        this.a = f;
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        double pow = Math.pow(2.0d, f * (-10.0d));
        float f2 = this.a;
        return (float) ((pow * Math.sin(((f - (f2 / 4)) * 6.283185307179586d) / f2)) + 1);
    }
}
