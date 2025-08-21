package o;

import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
/* loaded from: classes4.dex */
public final class cd implements bb3 {
    @Override // o.bb3
    public Format a(VideoInfo videoInfo, a00 a00Var) {
        cr3.f(videoInfo, "videoInfo");
        cr3.f(a00Var, "bandwidthMeter");
        return new gb7().a(videoInfo, a00Var);
    }
}
