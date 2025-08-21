package o;

import com.snaptube.exoplayer.impl.VideoPlayInfo;
/* loaded from: classes3.dex */
public class eq8 implements ph3 {
    public final je4 a = new je4(100);

    @Override // o.ph3
    public long a(VideoPlayInfo videoPlayInfo) {
        Long l = (Long) this.a.get(videoPlayInfo.videoUrl);
        if (l == null) {
            return 0L;
        }
        return l.longValue();
    }

    @Override // o.ph3
    public void b(VideoPlayInfo videoPlayInfo, long j, long j2) {
        if (videoPlayInfo != null && j2 > 0) {
            if (x06.a(j, j2)) {
                c(videoPlayInfo);
            } else {
                this.a.put(videoPlayInfo.videoUrl, Long.valueOf(j));
            }
        }
    }

    public final void c(VideoPlayInfo videoPlayInfo) {
        this.a.remove(videoPlayInfo.videoUrl);
    }
}
