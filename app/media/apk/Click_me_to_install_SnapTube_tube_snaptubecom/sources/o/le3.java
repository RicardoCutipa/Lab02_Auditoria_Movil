package o;

import com.snaptube.exoplayer.impl.VideoPlayInfo;
/* loaded from: classes3.dex */
public interface le3 {

    /* loaded from: classes3.dex */
    public static final class a {
        public static /* synthetic */ void a(le3 le3Var, long j, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    z = false;
                }
                le3Var.c(j, z);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: seekTo");
        }
    }

    Integer a();

    boolean b();

    void c(long j, boolean z);

    void d(com.snaptube.playerv2.views.b bVar, VideoPlayInfo videoPlayInfo, me3 me3Var);

    void f();

    void g(boolean z, boolean z2, String str, boolean z3);

    void i(me3 me3Var);

    void j(boolean z);

    void k(me3 me3Var);

    boolean l();

    void m(com.snaptube.playerv2.views.b bVar);

    void n(boolean z);

    void pause();

    void play();

    void setVolume(float f);
}
