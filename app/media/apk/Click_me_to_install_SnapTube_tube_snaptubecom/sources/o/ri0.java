package o;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.mixed_list.R$drawable;
import com.snaptube.util.ProductionEnv;
import com.vungle.ads.internal.protos.Sdk;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardAnnotation;
import com.wandoujia.em.common.protomodel.CardData;
import com.wandoujia.em.common.protomodel.VideoCardData;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
/* loaded from: classes3.dex */
public class ri0 {
    public static Random a = new Random();
    public static final int[] b = {R$drawable.bg_drawable_loading_red, R$drawable.bg_drawable_loading_yellow, R$drawable.bg_drawable_loading_green, R$drawable.bg_drawable_loading_light_blue, R$drawable.bg_drawable_loading_blue, R$drawable.bg_drawable_loading_purple};
    public static final int[] c = {R$drawable.bg_drawable_loading_red_round, R$drawable.bg_drawable_loading_yellow_round, R$drawable.bg_drawable_loading_green_round, R$drawable.bg_drawable_loading_light_blue_round, R$drawable.bg_drawable_loading_blue_round, R$drawable.bg_drawable_loading_purple_round};

    public static int A(Card card) {
        int f = f(card, 20097);
        if (f == 1) {
            return 1;
        }
        if (f == 2) {
            return 2;
        }
        if (f == 3) {
            return 3;
        }
        return 0;
    }

    public static String B(Card card) {
        if (b(card)) {
            return ((VideoCardData) card.data).getVideoInfo().l;
        }
        return h(card, Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE);
    }

    public static String C(Card card) {
        if (b(card)) {
            return ((VideoCardData) card.data).getVideoInfo().b;
        }
        return h(card, 20058);
    }

    public static String D(Card card) {
        if (b(card)) {
            return ((VideoCardData) card.data).getVideoInfo().r;
        }
        return h(card, 20075);
    }

    public static String E(Card card) {
        if (b(card)) {
            return ((VideoCardData) card.data).getVideoInfo().n;
        }
        return v(card, "url");
    }

    public static int F(Card card) {
        String E = E(card);
        if (TextUtils.isEmpty(E)) {
            return -1;
        }
        return E.hashCode();
    }

    public static boolean G(int i) {
        if (i != 5 && i != 6 && i != 24 && i != 12 && i != 9005 && i != 28 && i != 30 && i != 31 && i != 29 && i != 33 && i != 34) {
            return false;
        }
        return true;
    }

    public static boolean H(Card card) {
        if (card != null && G(card.cardId.intValue())) {
            return true;
        }
        return false;
    }

    public static boolean I(Card card) {
        if (f(card, 20080) == 1) {
            return true;
        }
        return false;
    }

    public static boolean J(Card card, Card card2) {
        if (card != null && card2 != null) {
            String i = i(card);
            String i2 = i(card2);
            if (i != null && i2 != null) {
                return TextUtils.equals(i, i2);
            }
        }
        return false;
    }

    public static Intent K(Card card) {
        if (card != null) {
            if (!TextUtils.isEmpty(card.action)) {
                Intent b2 = dq3.b(card.action);
                String n = n(card);
                if (TextUtils.isEmpty(n)) {
                    return b2;
                }
                if (b2 == null) {
                    return null;
                }
                if (TextUtils.isEmpty(b2.getStringExtra(IntentUtil.COVER_URL))) {
                    b2.putExtra(IntentUtil.COVER_URL, n);
                }
                String j = j(card);
                if (!TextUtils.isEmpty(j) && TextUtils.isEmpty(b2.getStringExtra("author"))) {
                    b2.putExtra("author", j);
                }
                return b2;
            }
            throw new IllegalArgumentException("illegal action argument");
        }
        throw new IllegalArgumentException("card cannot be null");
    }

    public static void a(Intent intent, int i) {
        Uri data = intent.getData();
        if (data == null) {
            return;
        }
        if (!TextUtils.isEmpty(data.getQueryParameter("card_pos"))) {
            data = og8.n(data, "card_pos");
        }
        intent.setData(data.buildUpon().appendQueryParameter("card_pos", String.valueOf(i)).build());
    }

    public static boolean b(Card card) {
        if (card != null && (card.data instanceof VideoCardData)) {
            return true;
        }
        return false;
    }

    public static CardAnnotation c(Card card, int i) {
        List<CardAnnotation> list;
        if (card != null && (list = card.annotation) != null) {
            for (CardAnnotation cardAnnotation : list) {
                if (cardAnnotation.annotationId.intValue() == i) {
                    return cardAnnotation;
                }
            }
        }
        return null;
    }

    public static String d(Card card, int i) {
        CardAnnotation c2 = c(card, i);
        if (c2 == null) {
            return null;
        }
        return c2.action;
    }

    public static boolean e(Card card, int i) {
        CardAnnotation c2 = c(card, i);
        if (c2 != null && c2.intValue.intValue() == 1) {
            return true;
        }
        return false;
    }

    public static int f(Card card, int i) {
        CardAnnotation c2 = c(card, i);
        if (c2 == null) {
            return -1;
        }
        return c2.intValue.intValue();
    }

    public static long g(Card card, int i) {
        CardAnnotation c2 = c(card, i);
        if (c2 == null) {
            return -1L;
        }
        return c2.longValue.longValue();
    }

    public static String h(Card card, int i) {
        CardAnnotation c2 = c(card, i);
        if (c2 == null) {
            return "";
        }
        return c2.stringValue;
    }

    public static String i(Card card) {
        CardAnnotation c2 = c(card, 20059);
        if (c2 == null) {
            return null;
        }
        return c2.stringValue;
    }

    public static String j(Card card) {
        String o2 = o(card);
        if (TextUtils.isEmpty(o2)) {
            return h(card, 20024);
        }
        return o2;
    }

    public static int k(int i) {
        return R$drawable.shape_placeholder_default;
    }

    public static String l(String str, Card card) {
        Intent b2 = dq3.b(str);
        if (b2 == null) {
            return null;
        }
        String stringExtra = b2.getStringExtra(IntentUtil.POS);
        if (TextUtils.isEmpty(stringExtra)) {
            ProductionEnv.errorLog("", "position_source not found in card action: " + card.toString());
        }
        return stringExtra;
    }

    public static String m(Card card) {
        if (card != null && !TextUtils.isEmpty(card.action)) {
            return l(card.action, card);
        }
        return null;
    }

    public static String n(Card card) {
        if (b(card)) {
            return ((VideoCardData) card.data).getVideoInfo().q;
        }
        return h(card, 20002);
    }

    public static String o(Card card) {
        if (b(card) && ((VideoCardData) card.data).getVideoInfo().H != null) {
            return ((VideoCardData) card.data).getVideoInfo().H.c();
        }
        return h(card, 20131);
    }

    public static String p(Card card) {
        if (b(card)) {
            return ((VideoCardData) card.data).getVideoInfo().p;
        }
        return h(card, 20004);
    }

    public static long q(Card card) {
        long g = g(card, 20132);
        if (g < 0) {
            g = 0;
        }
        return TimeUnit.SECONDS.toMillis(g);
    }

    public static String r(Card card, String str) {
        try {
            Intent K = K(card);
            if (K != null) {
                return K.getStringExtra(str);
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String s(Card card) {
        if (b(card)) {
            return ((VideoCardData) card.data).getVideoInfo().k;
        }
        return h(card, 20005);
    }

    public static Object t(Card card, int i, Class cls) {
        String str;
        CardAnnotation c2 = c(card, i);
        if (c2 != null) {
            str = c2.stringValue;
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return d03.b(str, cls);
        } catch (Exception e) {
            ProductionEnv.throwExceptForDebugging(new RuntimeException("Parse " + cls.getSimpleName() + " error", e));
            return null;
        }
    }

    public static String u(Card card) {
        if (card != null && !TextUtils.isEmpty(card.action)) {
            CardData cardData = card.data;
            if (cardData instanceof VideoCardData) {
                VideoDetailInfo videoInfo = ((VideoCardData) cardData).getVideoInfo();
                if (!TextUtils.isEmpty(videoInfo.g)) {
                    return videoInfo.g;
                }
            }
            return l(card.action, card);
        }
        return null;
    }

    public static String v(Card card, String str) {
        Intent b2;
        if (card == null || TextUtils.isEmpty(card.action) || (b2 = dq3.b(card.action)) == null || b2.getData() == null) {
            return null;
        }
        return b2.getData().getQueryParameter(str);
    }

    public static int w(int i) {
        return R$drawable.shape_placeholder_round_default;
    }

    public static String x(Card card) {
        if (b(card) && ((VideoCardData) card.data).getVideoInfo().H != null) {
            return ((VideoCardData) card.data).getVideoInfo().H.a();
        }
        return h(card, 20026);
    }

    public static String y(Card card) {
        String d = d(card, 30008);
        if (TextUtils.isEmpty(d)) {
            return null;
        }
        return l(d, card);
    }

    public static String z(Card card) {
        return h(card, 20016);
    }
}
