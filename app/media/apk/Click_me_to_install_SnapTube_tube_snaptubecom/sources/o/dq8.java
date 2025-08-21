package o;

import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
/* loaded from: classes3.dex */
public final class dq8 {
    public static final dq8 a = new dq8();
    public static final je4 b = new je4(100);

    public final long a(String str) {
        cr3.f(str, "url");
        Long l = (Long) b.get(str);
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public final void b(String str) {
        cr3.f(str, "url");
        b.remove(str);
    }

    public final void c(String str, long j, long j2) {
        cr3.f(str, "url");
        if (j2 > 0 && j >= 0) {
            if (j2 - j < DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS) {
                b(str);
            } else {
                b.put(str, Long.valueOf(j));
            }
        }
    }
}
