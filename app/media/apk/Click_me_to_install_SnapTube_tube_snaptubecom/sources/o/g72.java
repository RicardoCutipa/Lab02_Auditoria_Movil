package o;

import android.content.Context;
import android.os.Looper;
import com.google.android.exoplayer2.DefaultRenderersFactory;
/* loaded from: classes3.dex */
public abstract class g72 {
    public static com.google.android.exoplayer2.j a(Context context, jh6 jh6Var, b78 b78Var) {
        return b(context, jh6Var, b78Var, new lg1());
    }

    public static com.google.android.exoplayer2.j b(Context context, jh6 jh6Var, b78 b78Var, s44 s44Var) {
        return c(context, jh6Var, b78Var, s44Var, null, ni8.P());
    }

    public static com.google.android.exoplayer2.j c(Context context, jh6 jh6Var, b78 b78Var, s44 s44Var, com.google.android.exoplayer2.drm.a aVar, Looper looper) {
        return d(context, jh6Var, b78Var, s44Var, aVar, new kg(ut0.a), looper);
    }

    public static com.google.android.exoplayer2.j d(Context context, jh6 jh6Var, b78 b78Var, s44 s44Var, com.google.android.exoplayer2.drm.a aVar, kg kgVar, Looper looper) {
        return e(context, jh6Var, b78Var, s44Var, aVar, ef1.l(context), kgVar, looper);
    }

    public static com.google.android.exoplayer2.j e(Context context, jh6 jh6Var, b78 b78Var, s44 s44Var, com.google.android.exoplayer2.drm.a aVar, a00 a00Var, kg kgVar, Looper looper) {
        return new com.google.android.exoplayer2.j(context, jh6Var, b78Var, s44Var, aVar, a00Var, kgVar, ut0.a, looper);
    }

    public static com.google.android.exoplayer2.j f(Context context, b78 b78Var) {
        return a(context, new DefaultRenderersFactory(context), b78Var);
    }
}
