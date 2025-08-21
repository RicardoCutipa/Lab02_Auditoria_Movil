package o;

import android.content.Intent;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
/* loaded from: classes3.dex */
public interface sa3 extends i24 {

    /* loaded from: classes3.dex */
    public static final class a {
        public static /* synthetic */ void a(sa3 sa3Var, ic3 ic3Var, Intent intent, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    z = false;
                }
                sa3Var.c0(ic3Var, intent, z);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onSavePlaybackState");
        }
    }

    void B(ic3 ic3Var);

    ic3 D();

    void G(ce3 ce3Var);

    VideoDetailInfo H();

    void J();

    void L(ce3 ce3Var);

    void P(ic3 ic3Var, VideoDetailInfo videoDetailInfo, int i);

    void R(boolean z);

    void Y(boolean z);

    boolean b();

    void c0(ic3 ic3Var, Intent intent, boolean z);

    void j(boolean z);

    boolean k();

    boolean l();

    void m(boolean z);

    boolean p();

    void resume();

    void v(ic3 ic3Var, VideoDetailInfo videoDetailInfo, int i);

    void w(ic3 ic3Var);

    boolean x(ic3 ic3Var, boolean z);
}
