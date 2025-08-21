package o;

import com.snaptube.extractor.pluginlib.models.VideoInfo;
import java.util.List;
/* loaded from: classes3.dex */
public interface qh3 {

    /* loaded from: classes3.dex */
    public static final class a {
        public static /* synthetic */ void a(qh3 qh3Var, long j, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    z = false;
                }
                qh3Var.c(j, z);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: seekTo");
        }
    }

    void c(long j, boolean z);

    VideoInfo.ExtractFrom d();

    ie3 f();

    long getBufferedPosition();

    long getCurrentPosition();

    long getDuration();

    void h(ie3 ie3Var);

    List i();

    ie3 w();
}
