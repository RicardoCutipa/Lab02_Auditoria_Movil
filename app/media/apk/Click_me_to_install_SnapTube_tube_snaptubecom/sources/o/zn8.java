package o;

import com.snaptube.exoplayer.impl.VideoPlayInfo;
/* loaded from: classes4.dex */
public final class zn8 {
    public static final a a = new a(null);

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final String a() {
            return String.valueOf(System.currentTimeMillis());
        }

        public final void b(String str, VideoPlayInfo videoPlayInfo) {
            if (videoPlayInfo != null && str != null) {
                videoPlayInfo.setHistoryId(str);
            }
        }

        public final void c(VideoPlayInfo videoPlayInfo, VideoPlayInfo videoPlayInfo2) {
            String str;
            cr3.f(videoPlayInfo2, "videoPlayInfo");
            if (videoPlayInfo != null) {
                str = videoPlayInfo.getHistoryId();
            } else {
                str = null;
            }
            d(str, videoPlayInfo2);
        }

        public final void d(String str, VideoPlayInfo videoPlayInfo) {
            cr3.f(videoPlayInfo, "videoPlayInfo");
            if (str != null) {
                videoPlayInfo.setHistoryId(str);
            }
            String historyId = videoPlayInfo.getHistoryId();
            if (historyId == null || wq7.A(historyId)) {
                videoPlayInfo.setHistoryId(a());
            }
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static final void a(VideoPlayInfo videoPlayInfo, VideoPlayInfo videoPlayInfo2) {
        a.c(videoPlayInfo, videoPlayInfo2);
    }
}
