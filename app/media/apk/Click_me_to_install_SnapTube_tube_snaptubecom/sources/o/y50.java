package o;

import android.view.View;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.exoplayer.impl.VideoPlayInfo;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.playerv2.player.IPlayer;
import com.snaptube.util.ProductionEnv;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
/* loaded from: classes3.dex */
public abstract class y50 implements IPlayer {
    public View a;
    public VideoPlayInfo b;
    public Exception e;
    public ie3 f;
    public ie3 g;
    public boolean i;
    public final CopyOnWriteArraySet c = new CopyOnWriteArraySet();
    public int d = 1;
    public final ArrayList h = new ArrayList();

    public final VideoPlayInfo A() {
        return this.b;
    }

    public final CopyOnWriteArraySet B() {
        return this.c;
    }

    public final View C() {
        return this.a;
    }

    public final boolean D() {
        return this.i;
    }

    public final void E(Exception exc) {
        cr3.f(exc, "error");
        this.e = exc;
        G(1);
        J(exc);
        for (ke3 ke3Var : this.c) {
            ke3Var.c(exc);
        }
    }

    public final void F(ie3 ie3Var, ie3 ie3Var2) {
        cr3.f(ie3Var2, "new");
        for (ke3 ke3Var : this.c) {
            ke3Var.f(ie3Var, ie3Var2);
        }
    }

    public void G(int i) {
        VideoPlayInfo videoPlayInfo;
        if (i == 3 && getCurrentPosition() > 0 && (videoPlayInfo = this.b) != null) {
            videoPlayInfo.retryTime = 0;
        }
        if (i == 2) {
            VideoPlayInfo videoPlayInfo2 = this.b;
            if (videoPlayInfo2 != null) {
                videoPlayInfo2.blockStart();
            }
        } else {
            VideoPlayInfo videoPlayInfo3 = this.b;
            if (videoPlayInfo3 != null) {
                videoPlayInfo3.blockStop();
            }
        }
        this.d = i;
        for (ke3 ke3Var : this.c) {
            ke3Var.g(getPlayWhenReady(), i);
        }
    }

    public final void H() {
        for (ke3 ke3Var : this.c) {
            ke3Var.b();
        }
    }

    public final void I() {
        for (ke3 ke3Var : this.c) {
            ke3Var.h();
        }
    }

    public final void J(Exception exc) {
        VideoPlayInfo videoPlayInfo = this.b;
        if (videoPlayInfo == null) {
            return;
        }
        String str = videoPlayInfo.videoUrl + getName();
        cs5.d(str, videoPlayInfo.toString());
        cs5.d(str, getName());
        cs5.b(str, exc);
        cs5.f(str);
        cs5.g(str);
    }

    public final void K(boolean z) {
        View view;
        View view2 = this.a;
        if ((view2 == null || view2.getKeepScreenOn() != z) && (view = this.a) != null) {
            view.setKeepScreenOn(z);
        }
    }

    public final void L(ie3 ie3Var) {
        this.f = ie3Var;
    }

    public final void M(ie3 ie3Var) {
        this.g = ie3Var;
    }

    public final void N(VideoPlayInfo videoPlayInfo) {
        this.b = videoPlayInfo;
    }

    public final void O(Exception exc) {
        this.e = exc;
    }

    public final void P(View view) {
        this.a = view;
    }

    public final void Q(boolean z) {
        this.i = z;
    }

    public final void R() {
        VideoPlayInfo videoPlayInfo = this.b;
        if (videoPlayInfo != null) {
            videoPlayInfo.hasPlayedTime += getCurrentPosition() - videoPlayInfo.lastSoughtPosition;
            videoPlayInfo.playPosition = getCurrentPosition();
        }
    }

    @Override // o.qh3
    public VideoInfo.ExtractFrom d() {
        VideoPlayInfo videoPlayInfo = this.b;
        if (videoPlayInfo != null) {
            return videoPlayInfo.formatFrom;
        }
        return null;
    }

    @Override // o.qh3
    public ie3 f() {
        return this.f;
    }

    @Override // com.snaptube.playerv2.player.IPlayer
    public boolean g() {
        return true;
    }

    @Override // o.qh3
    public long getDuration() {
        VideoDetailInfo videoDetailInfo;
        VideoPlayInfo videoPlayInfo = this.b;
        if (videoPlayInfo != null && (videoDetailInfo = videoPlayInfo.videoDetailInfo) != null) {
            return videoDetailInfo.a();
        }
        return 0L;
    }

    @Override // com.snaptube.playerv2.player.IPlayer
    public Exception getPlaybackError() {
        return this.e;
    }

    @Override // com.snaptube.playerv2.player.IPlayer
    public int getPlaybackState() {
        return this.d;
    }

    @Override // o.qh3
    public List i() {
        return this.h;
    }

    @Override // com.snaptube.playerv2.player.IPlayer
    public void j(ke3 ke3Var) {
        cr3.f(ke3Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.c.remove(ke3Var);
    }

    @Override // com.snaptube.playerv2.player.IPlayer
    public void l(VideoPlayInfo videoPlayInfo) {
        String str;
        cr3.f(videoPlayInfo, "playInfo");
        VideoPlayInfo videoPlayInfo2 = this.b;
        if (videoPlayInfo2 != null && (str = videoPlayInfo2.videoUrl) != null && !str.equals(videoPlayInfo.videoUrl)) {
            VideoPlayInfo videoPlayInfo3 = this.b;
            ProductionEnv.throwExceptForDebugging(new UnsupportedOperationException("Video url is not same, current play info: " + videoPlayInfo3 + ", updated play info: " + videoPlayInfo));
        }
        this.b = videoPlayInfo;
    }

    @Override // com.snaptube.playerv2.player.IPlayer
    public void s(ke3 ke3Var) {
        cr3.f(ke3Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.c.add(ke3Var);
    }

    @Override // com.snaptube.playerv2.player.IPlayer
    public void t() {
        this.a = null;
    }

    @Override // o.qh3
    public ie3 w() {
        return this.g;
    }

    public final ArrayList x() {
        return this.h;
    }

    public final int y() {
        return this.d;
    }

    public final ie3 z() {
        return this.f;
    }
}
