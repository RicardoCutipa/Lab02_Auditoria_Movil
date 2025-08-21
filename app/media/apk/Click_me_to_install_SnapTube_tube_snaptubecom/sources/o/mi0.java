package o;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.fragment.app.Fragment;
import com.snaptube.dataadapter.youtube.BaseYoutubeDataAdapter;
import com.snaptube.exoplayer.impl.ThirdPartyVideo;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.mixed_list.fragment.MixedListFragment;
import com.snaptube.mixed_list.util.IntentDecoder;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.ThreadPool;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardData;
import com.wandoujia.em.common.protomodel.VideoCardData;
import java.util.List;
import java.util.Map;
/* loaded from: classes3.dex */
public class mi0 {
    public static final SparseArray a = new SparseArray();

    /* loaded from: classes3.dex */
    public class a implements Runnable {
        public final /* synthetic */ Card a;
        public final /* synthetic */ zf3 b;
        public final /* synthetic */ int c;
        public final /* synthetic */ String d;
        public final /* synthetic */ String e;

        public a(Card card, zf3 zf3Var, int i, String str, String str2) {
            this.a = card;
            this.b = zf3Var;
            this.c = i;
            this.d = str;
            this.e = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            mi0.l(this.a, this.b, this.c, this.d, this.e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static o.nf3 b(com.wandoujia.em.common.protomodel.Card r6, o.nf3 r7, java.lang.String r8) {
        /*
            java.lang.Integer r0 = r6.cardId
            java.lang.String r1 = "card_id"
            r7.setProperty(r1, r0)
            java.lang.String r0 = o.ri0.B(r6)
            java.lang.String r1 = "title"
            r7.setProperty(r1, r0)
            java.lang.String r0 = "position_source"
            r7.setProperty(r0, r8)
            java.lang.String r2 = r6.action
            android.content.Intent r2 = o.dq3.b(r2)
            if (r2 == 0) goto L35
            boolean r8 = android.text.TextUtils.isEmpty(r8)
            if (r8 == 0) goto L2c
            java.lang.String r8 = "pos"
            java.lang.String r8 = r2.getStringExtra(r8)
            r7.setProperty(r0, r8)
        L2c:
            java.lang.String r8 = "report_meta"
            java.lang.String r8 = r2.getStringExtra(r8)
            r7.addAllProperties(r8)
        L35:
            if (r2 == 0) goto L10f
            android.net.Uri r8 = r2.getData()
            if (r8 != 0) goto L3f
            goto L10f
        L3f:
            android.net.Uri r8 = r2.getData()
            java.lang.String r0 = "url"
            java.lang.String r3 = r8.getQueryParameter(r0)
            java.lang.String r4 = "content_url"
            r7.setProperty(r4, r3)
            java.lang.String r3 = "creatorId"
            java.lang.String r3 = r8.getQueryParameter(r3)
            java.lang.String r4 = "creator_id"
            r7.setProperty(r4, r3)
            java.lang.String r3 = "snaplistId"
            java.lang.String r3 = r8.getQueryParameter(r3)
            java.lang.String r4 = "snap_list_id"
            r7.setProperty(r4, r3)
            java.lang.String r3 = "videoId"
            java.lang.String r3 = r8.getQueryParameter(r3)
            java.lang.String r4 = "content_id"
            r7.setProperty(r4, r3)
            java.lang.String r3 = "serverTag"
            java.lang.String r3 = r8.getQueryParameter(r3)
            java.lang.String r4 = "server_tag"
            r7.setProperty(r4, r3)
            java.lang.String r3 = "refer_url"
            java.lang.String r4 = r8.getQueryParameter(r3)
            r7.setProperty(r3, r4)
            java.lang.Integer r3 = r6.cardId
            int r3 = r3.intValue()
            r4 = 1020(0x3fc, float:1.43E-42)
            java.lang.String r5 = "category"
            if (r3 == r4) goto Lec
            r4 = 1123(0x463, float:1.574E-42)
            if (r3 == r4) goto Lc9
            r4 = 1160(0x488, float:1.626E-42)
            if (r3 == r4) goto Lec
            switch(r3) {
                case 1500: goto Lbf;
                case 1501: goto La5;
                case 1502: goto L9b;
                default: goto L9a;
            }
        L9a:
            goto Lfa
        L9b:
            java.lang.String r0 = "fixed_icon_id"
            java.lang.String r8 = r8.getQueryParameter(r0)
            r7.setProperty(r0, r8)
            goto Lfa
        La5:
            java.lang.String r8 = r8.toString()
            r7.setProperty(r0, r8)
            r8 = 20016(0x4e30, float:2.8048E-41)
            java.lang.String r8 = o.ri0.h(r6, r8)
            r7.setProperty(r1, r8)
            java.lang.String r8 = "query"
            java.lang.String r0 = r2.getStringExtra(r8)
            r7.setProperty(r8, r0)
            goto Lfa
        Lbf:
            java.lang.String r0 = "mini_banner_id"
            java.lang.String r8 = r8.getQueryParameter(r0)
            r7.setProperty(r0, r8)
            goto Lfa
        Lc9:
            java.lang.String r1 = "category_redirect"
            o.nf3 r1 = r7.setAction(r1)
            java.lang.String r3 = r8.toString()
            r1.setProperty(r0, r3)
            java.lang.String r8 = r8.getQueryParameter(r5)
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            if (r0 != 0) goto Lfa
            java.lang.String r0 = "jump_type"
            java.lang.String r1 = "tab"
            o.nf3 r0 = r7.setProperty(r0, r1)
            r0.setProperty(r5, r8)
            goto Lfa
        Lec:
            java.lang.String r8 = o.ri0.s(r6)
            o.nf3 r8 = r7.setProperty(r5, r8)
            java.lang.String r0 = "editor"
            r1 = 0
            r8.setProperty(r0, r1)
        Lfa:
            java.lang.Integer r6 = r6.cardId
            int r6 = r6.intValue()
            boolean r6 = y(r6)
            if (r6 == 0) goto L10f
            java.lang.String r6 = "from_tag"
            java.lang.String r8 = r2.getStringExtra(r6)
            r7.setProperty(r6, r8)
        L10f:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: o.mi0.b(com.wandoujia.em.common.protomodel.Card, o.nf3, java.lang.String):o.nf3");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static void c(Card card, nf3 nf3Var) {
        nf3Var.setAction("search_result");
        nf3Var.setProperty("query", ri0.h(card, 20051));
        nf3Var.setProperty("query_from", ri0.h(card, 20105));
        int intValue = card.cardId.intValue();
        if (intValue != 2037) {
            switch (intValue) {
                case 9:
                    nf3Var.setProperty("type", "video");
                    return;
                case 10:
                    nf3Var.setProperty("type", "playlist");
                    return;
                case 11:
                    break;
                default:
                    switch (intValue) {
                        case 2031:
                            nf3Var.setProperty("type", "albums");
                            return;
                        case 2032:
                        case 2033:
                            nf3Var.setProperty("type", "channel_mix_single_song");
                            return;
                        case 2034:
                            break;
                        case 2035:
                            nf3Var.setProperty("type", "mix");
                            return;
                        default:
                            return;
                    }
            }
            nf3Var.setProperty("type", "channel");
            return;
        }
        nf3Var.setProperty("type", "recommend_search");
    }

    public static void d(Card card, nf3 nf3Var) {
        CardData cardData = card.data;
        if (cardData instanceof VideoCardData) {
            VideoDetailInfo videoInfo = ((VideoCardData) cardData).getVideoInfo();
            nf3Var.setProperty("width", Integer.valueOf(videoInfo.w)).setProperty("height", Integer.valueOf(videoInfo.x)).setProperty("total_video_likes", Long.valueOf(videoInfo.z)).addAllProperties(videoInfo.r);
            if (videoInfo.b() != null) {
                for (Map.Entry entry : videoInfo.b().entrySet()) {
                    nf3Var.setProperty((String) entry.getKey(), entry.getValue());
                }
            }
        }
        if (card.cardId.intValue() == 9) {
            nf3Var.setProperty("subtitle", ri0.r(card, "subtitle"));
        }
    }

    public static boolean e(int i) {
        if (i == 1023 || i == 1168 || i == 1197) {
            return true;
        }
        switch (i) {
            case 1193:
            case 1194:
            case 1195:
                return true;
            default:
                return false;
        }
    }

    public static void f(int i) {
        a.delete(i);
    }

    public static void g(Card card, zf3 zf3Var, long j, int i, String str) {
        h(card, zf3Var, j, i, false, str);
    }

    public static void h(Card card, zf3 zf3Var, long j, int i, boolean z, String str) {
        i(card, zf3Var, j, i, z, str, null);
    }

    public static void i(Card card, zf3 zf3Var, long j, int i, boolean z, String str, String str2) {
        if (card == null || ki0.a(card.cardId.intValue())) {
            return;
        }
        nf3 reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Click");
        b(card, reportPropertyBuilder, str);
        if (!TextUtils.isEmpty(ri0.E(card))) {
            reportPropertyBuilder.setProperty("exposure_time", Long.valueOf(j));
        }
        reportPropertyBuilder.setProperty("scene", str2);
        if (i >= 0) {
            reportPropertyBuilder.setProperty("card_pos", String.valueOf(i));
        }
        if (z) {
            reportPropertyBuilder.setProperty("is_feed_playback_click", Boolean.TRUE);
        }
        if (card.cardId.intValue() == 1501) {
            reportPropertyBuilder.setAction("click_tag");
        }
        if (ki0.b(card.cardId.intValue())) {
            c(card, reportPropertyBuilder);
        }
        if (ki0.c(card.cardId.intValue())) {
            reportPropertyBuilder.setAction("online_playback.click_video");
            d(card, reportPropertyBuilder);
        }
        if (w(card.cardId.intValue())) {
            reportPropertyBuilder.setAction("playlist_click");
            String p = p(card);
            reportPropertyBuilder.setProperty(BaseYoutubeDataAdapter.YTB_PLAYLIST_ID, hb9.e(p));
            reportPropertyBuilder.setProperty("list_url", p);
        } else if (v(card.cardId.intValue())) {
            reportPropertyBuilder.setAction("channel_click");
        }
        zf3Var.g(reportPropertyBuilder);
    }

    public static void j(Card card, zf3 zf3Var, String str) {
        h(card, zf3Var, 0L, -1, false, str);
    }

    public static void k(Card card, zf3 zf3Var, int i, String str, String str2) {
        ThreadPool.a(new a(card, zf3Var, i, str, str2));
    }

    public static void l(Card card, zf3 zf3Var, int i, String str, String str2) {
        List<Card> list;
        if (card == null || e(card.cardId.intValue())) {
            return;
        }
        nf3 reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Exposure");
        b(card, reportPropertyBuilder, str);
        reportPropertyBuilder.setProperty("scene", str2);
        String h = ri0.h(card, 20051);
        if (!TextUtils.isEmpty(h)) {
            reportPropertyBuilder.setProperty("query", h);
        }
        String h2 = ri0.h(card, 20105);
        if (!TextUtils.isEmpty(h2)) {
            reportPropertyBuilder.setProperty("query_from", h2);
        }
        if (ki0.b(card.cardId.intValue())) {
            c(card, reportPropertyBuilder);
        }
        if (ki0.c(card.cardId.intValue())) {
            reportPropertyBuilder.setAction("video_exposure");
            d(card, reportPropertyBuilder);
        } else if (w(card.cardId.intValue())) {
            reportPropertyBuilder.setAction("playlist_exposure");
            String p = p(card);
            reportPropertyBuilder.setProperty(BaseYoutubeDataAdapter.YTB_PLAYLIST_ID, hb9.e(p));
            reportPropertyBuilder.setProperty("list_url", p);
        } else if (v(card.cardId.intValue())) {
            reportPropertyBuilder.setAction("channel_exposure");
            reportPropertyBuilder.setProperty("channel_subscribers", ri0.h(card, 20008));
        } else if (x(card.cardId.intValue())) {
            reportPropertyBuilder.setAction("users_result_card_exposure");
            reportPropertyBuilder.setProperty("card_pos", String.valueOf(ri0.f(card, 20034)));
        } else if (card.cardId.intValue() == 1527) {
            reportPropertyBuilder.setAction("status_result_card_exposure");
            reportPropertyBuilder.setProperty("card_pos", String.valueOf(ri0.f(card, 20034)));
        } else if (card.cardId.intValue() == 2044) {
            reportPropertyBuilder.setAction("shorts_video_card_exposure");
            reportPropertyBuilder.setProperty("video_count", Integer.valueOf(card.subcard.size()));
        }
        if (!u(card.cardId.intValue()) && (list = card.subcard) != null && !list.isEmpty()) {
            for (int i2 = 0; i2 < card.subcard.size(); i2++) {
                List<Card> list2 = card.subcard;
                k(card.subcard.get(i2), zf3Var, t(list2, list2.get(i2), i2), str, str2);
            }
        }
        if (i >= 0) {
            reportPropertyBuilder.setProperty("card_pos", Integer.valueOf(i));
        }
        long A = e08.A(ri0.p(card));
        if (A > 0) {
            reportPropertyBuilder.setProperty("video_duration", Long.valueOf(A));
        }
        ThirdPartyVideo q = q(card);
        if (q != null) {
            reportPropertyBuilder.setProperty("content_source", q.getAppName());
            reportPropertyBuilder.setProperty("guide_app_installed", Boolean.valueOf(ej2.a(GlobalConfig.getAppContext(), q.getPackageName())));
        }
        zf3Var.g(reportPropertyBuilder);
        String str3 = (String) reportPropertyBuilder.getPropertyMap().get("content_id");
    }

    public static Card m(MixedListFragment mixedListFragment, Card card) {
        gu4 o3 = mixedListFragment.o3();
        if (o3 != null && o3.t() != null) {
            List t = o3.t();
            for (int i = 0; i < t.size(); i++) {
                Card card2 = (Card) t.get(i);
                List<Card> list = card2.subcard;
                if (list != null && list.size() != 0) {
                    for (int i2 = 0; i2 < card2.subcard.size(); i2++) {
                        if (card.equals(card2.subcard.get(i2))) {
                            return card2;
                        }
                    }
                    continue;
                }
            }
        }
        return null;
    }

    public static int n(Card card, Card card2) {
        List<Card> list;
        if (card != null && (list = card.subcard) != null && list.size() != 0) {
            List<Card> list2 = card.subcard;
            for (int i = 0; i < list2.size(); i++) {
                Card card3 = list2.get(i);
                if (card3 != null && card3.equals(card2)) {
                    return i;
                }
            }
        }
        return -1;
    }

    public static void o(int i, long j) {
        SparseArray sparseArray = a;
        Long l = (Long) sparseArray.get(i);
        if (l != null) {
            j += l.longValue();
        }
        sparseArray.put(i, Long.valueOf(j));
    }

    public static String p(Card card) {
        if (card == null) {
            return "";
        }
        String h = ri0.h(card, 20018);
        if (TextUtils.isEmpty(h)) {
            return Uri.parse(card.action).getQueryParameter("url");
        }
        return h;
    }

    public static ThirdPartyVideo q(Card card) {
        if (ri0.b(card)) {
            return ((VideoCardData) card.data).getVideoInfo().X;
        }
        Intent b = dq3.b(card.action);
        if (b == null) {
            return null;
        }
        String stringExtra = b.getStringExtra("third_party_video");
        if (TextUtils.isEmpty(stringExtra)) {
            return null;
        }
        return (ThirdPartyVideo) IntentDecoder.d(stringExtra, ThirdPartyVideo.class);
    }

    public static long r(int i) {
        Long l = (Long) a.get(i);
        if (l == null) {
            return 0L;
        }
        return l.longValue();
    }

    public static int s(Fragment fragment, Card card, int i) {
        MixedListFragment mixedListFragment;
        gu4 o3;
        if (y(card.cardId.intValue()) && (fragment instanceof MixedListFragment) && (o3 = (mixedListFragment = (MixedListFragment) fragment).o3()) != null && o3.t() != null) {
            List t = o3.t();
            if (i >= 0 && i < t.size()) {
                if (t.get(i) != card) {
                    Card m = m(mixedListFragment, card);
                    if (m == null) {
                        return -1;
                    }
                    return n(m, card);
                }
                return t(t, card, i);
            }
        }
        return -1;
    }

    public static int t(List list, Card card, int i) {
        if (!y(card.cardId.intValue()) || list == null || list.isEmpty() || i < 0 || i >= list.size()) {
            return -1;
        }
        for (int i2 = i - 1; i2 >= 0; i2--) {
            if (!y(((Card) list.get(i2)).cardId.intValue())) {
                i--;
            }
        }
        return i;
    }

    public static boolean u(int i) {
        if (i != 1527 && i != 2044) {
            return false;
        }
        return true;
    }

    public static boolean v(int i) {
        if (i != 1179 && i != 2034 && i != 11) {
            return false;
        }
        return true;
    }

    public static boolean w(int i) {
        if (i != 1205 && i != 1203 && i != 1206 && i != 1207 && i != 10) {
            return false;
        }
        return true;
    }

    public static boolean x(int i) {
        if (i != 1534 && i != 1541) {
            return false;
        }
        return true;
    }

    public static boolean y(int i) {
        if (!ki0.c(i) && !ki0.b(i)) {
            return false;
        }
        return true;
    }
}
