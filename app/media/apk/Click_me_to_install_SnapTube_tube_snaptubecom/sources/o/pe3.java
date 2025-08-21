package o;

import android.graphics.Bitmap;
import com.google.android.exoplayer2.Player;
import com.snaptube.exoplayer.impl.BasePlayerView;
import com.snaptube.exoplayer.impl.VideoPlayInfo;
import com.snaptube.premium.Caption;
import com.snaptube.premium.log.video.VideoTracker;
import java.util.List;
/* loaded from: classes3.dex */
public interface pe3 extends Player {

    /* loaded from: classes3.dex */
    public interface a {
    }

    /* loaded from: classes3.dex */
    public interface b {
    }

    void B(float f);

    boolean C();

    void F(Caption caption);

    ie3 G();

    void H(boolean z);

    boolean I();

    boolean L();

    void P(boolean z);

    String Q();

    Bitmap R(long j);

    void S(a aVar);

    boolean T();

    String U();

    int V();

    Bitmap W();

    void Y(int i);

    void a(fo8 fo8Var);

    float c();

    void d(fo8 fo8Var);

    VideoTracker.PlayerStatus e();

    ie3 f();

    boolean g();

    void h(ie3 ie3Var);

    List i();

    zt5 j();

    boolean k();

    void m(boolean z);

    void n(BasePlayerView basePlayerView);

    void o(VideoPlayInfo videoPlayInfo);

    boolean p();

    void pause();

    pv q();

    int r();

    void setVolume(float f);

    @Override // com.google.android.exoplayer2.Player
    void stop(boolean z);

    VideoPlayInfo t();

    boolean v();

    boolean w();

    List x();

    boolean y();

    boolean z();
}
