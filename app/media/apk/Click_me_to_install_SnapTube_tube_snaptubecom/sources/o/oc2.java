package o;

import com.snaptube.premium.ffmpegkit.FFmpegKitConfig;
/* loaded from: classes4.dex */
public abstract class oc2 {
    public static void a(long j) {
        FFmpegKitConfig.nativeFFmpegCancel(j);
    }

    public static rc2 b(String str, sc2 sc2Var, ia4 ia4Var, xn7 xn7Var) {
        return c(FFmpegKitConfig.j(str), sc2Var, ia4Var, xn7Var);
    }

    public static rc2 c(String[] strArr, sc2 sc2Var, ia4 ia4Var, xn7 xn7Var) {
        rc2 r = rc2.r(strArr, sc2Var, ia4Var, xn7Var);
        FFmpegKitConfig.d(r);
        return r;
    }
}
