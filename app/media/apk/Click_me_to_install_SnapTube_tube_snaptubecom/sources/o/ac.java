package o;

import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.ad.preload.AdResourceException;
import com.snaptube.ads_log_v2.AdLogV2Action;
import com.snaptube.ads_log_v2.AdLogV2Event;
import kotlin.Pair;
/* loaded from: classes3.dex */
public final class ac {
    public static final a a = new a(null);

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public final void a(Pair... pairArr) {
        AdLogV2Event a2 = AdLogV2Event.a.b(AdLogV2Action.AD_RESOURCE_PRELOAD).x(kotlin.collections.d.r(pairArr)).a();
        cr3.e(a2, "create(AdLogV2Action.AD_…s.toMap())\n      .build()");
        pc.a(a2);
    }

    public final void b(String str, long j, long j2) {
        cr3.f(str, "url");
        a(ca8.a("url", str), ca8.a("status", TtmlNode.END), ca8.a("ad_elapse", Long.valueOf(j)), ca8.a("arg2", Long.valueOf(j2)));
    }

    public final void c(String str, AdResourceException adResourceException) {
        cr3.f(str, "url");
        cr3.f(adResourceException, "error");
        a(ca8.a("url", str), ca8.a("status", "error"), ca8.a("error_no", Integer.valueOf(adResourceException.getErrorCode())), ca8.a("error", adResourceException.getErrorMsg()));
    }

    public final void d(String str) {
        cr3.f(str, "url");
        a(ca8.a("url", str), ca8.a("status", "start"));
    }
}
