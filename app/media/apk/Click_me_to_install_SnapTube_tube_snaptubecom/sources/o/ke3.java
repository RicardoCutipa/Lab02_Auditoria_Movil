package o;

import com.snaptube.extractor.pluginlib.models.VideoInfo;
/* loaded from: classes3.dex */
public interface ke3 {
    void a(int i, int i2);

    void b();

    void c(Exception exc);

    void d(VideoInfo videoInfo);

    void f(ie3 ie3Var, ie3 ie3Var2);

    void g(boolean z, int i);

    void h();

    /* loaded from: classes3.dex */
    public static final class a {
        public static void a(ke3 ke3Var, Exception exc) {
            cr3.f(exc, "error");
        }

        public static void b(ke3 ke3Var, ie3 ie3Var, ie3 ie3Var2) {
            cr3.f(ie3Var2, "newQuality");
        }

        public static void c(ke3 ke3Var) {
        }

        public static void d(ke3 ke3Var) {
        }

        public static void e(ke3 ke3Var, VideoInfo videoInfo) {
        }

        public static void f(ke3 ke3Var, int i, int i2) {
        }
    }
}
