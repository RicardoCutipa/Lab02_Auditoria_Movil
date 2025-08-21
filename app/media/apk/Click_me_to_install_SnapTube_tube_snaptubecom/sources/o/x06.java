package o;

import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
/* loaded from: classes3.dex */
public final class x06 {
    public static final a a = new a(null);

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public final boolean a(long j, long j2) {
            if (j2 - j < DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS) {
                return true;
            }
            return false;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static final boolean a(long j, long j2) {
        return a.a(j, j2);
    }
}
