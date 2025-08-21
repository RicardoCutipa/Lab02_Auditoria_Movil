package o;

import com.snaptube.extractor.pluginlib.models.VideoInfo;
import java.util.List;
/* loaded from: classes3.dex */
public abstract class ab9 extends o24 {
    public final long d;
    public List e;
    public VideoInfo f;

    public ab9(long j) {
        this.d = j;
    }

    public final List h() {
        return this.e;
    }

    public final long i() {
        return this.d;
    }

    public final VideoInfo j() {
        return this.f;
    }

    public List k() {
        return this.e;
    }

    public final void l(List list) {
        this.e = list;
    }

    public final void m(VideoInfo videoInfo) {
        this.f = videoInfo;
    }
}
