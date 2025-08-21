package o;

import com.snaptube.video.videoextractor.net.HttpHeader;
import java.util.Map;
import kotlin.Pair;
import o.nh7;
import o.o28;
/* loaded from: classes4.dex */
public final class o28 {
    public static final a a = new a(null);

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public static final Map c() {
            String a = nh7.d.h.a();
            return di4.e(new Pair(HttpHeader.KEY_REFERER, a + "/"));
        }

        public final ey2 b(String str) {
            return new ey2(str, new a23() { // from class: o.n28
                @Override // o.a23
                public final Map a() {
                    Map c;
                    c = o28.a.c();
                    return c;
                }
            });
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }
}
