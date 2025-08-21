package o;

import com.dayuwuxian.clean.util.AppUtil;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.utils.MediaUtil;
import com.snaptube.extractor.pluginlib.youtube.YoutubeCodec;
import com.snaptube.plugin.extension.nonlifecycle.youtubemode.FormatWrap;
import com.snaptube.plugin.extension.util.YoutubeFormatUtils;
import com.snaptube.premium.R;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.text.StringsKt__StringsKt;
/* loaded from: classes3.dex */
public abstract class dq2 {
    public static final Map a;

    static {
        YoutubeCodec youtubeCodec = YoutubeCodec.MP4_720P;
        YoutubeCodec youtubeCodec2 = YoutubeCodec.MP4_720P_HD;
        Pair a2 = ca8.a(youtubeCodec, Integer.valueOf(youtubeCodec2.getRecommendBitrate()));
        Pair a3 = ca8.a(YoutubeCodec.MP4_720P_MUX, Integer.valueOf(youtubeCodec2.getRecommendBitrate()));
        Pair a4 = ca8.a(YoutubeCodec.MP4_720P_HD_MUX, Integer.valueOf(youtubeCodec2.getRecommendBitrate()));
        Pair a5 = ca8.a(YoutubeCodec.M4V_720P_VIDEO_ONLY, Integer.valueOf(youtubeCodec2.getRecommendBitrate()));
        Pair a6 = ca8.a(youtubeCodec2, Integer.valueOf(youtubeCodec2.getRecommendBitrate()));
        Pair a7 = ca8.a(YoutubeCodec.MP4_720P_HD_MP4, Integer.valueOf(youtubeCodec2.getRecommendBitrate()));
        YoutubeCodec youtubeCodec3 = YoutubeCodec.MP4_1080P_60FPS;
        YoutubeCodec youtubeCodec4 = YoutubeCodec.MP4_1080P;
        a = kotlin.collections.d.j(a2, a3, a4, a5, a6, a7, ca8.a(youtubeCodec3, Integer.valueOf(youtubeCodec4.getRecommendBitrate())), ca8.a(YoutubeCodec.M4V_1080P_60FPS_VIDEO_ONLY, Integer.valueOf(youtubeCodec4.getRecommendBitrate())), ca8.a(YoutubeCodec.MP4_1080P_60FPS_MUX, Integer.valueOf(youtubeCodec4.getRecommendBitrate())), ca8.a(YoutubeCodec.WEBM_1080P_60FPS_VIDEO_ONLY, Integer.valueOf(youtubeCodec4.getRecommendBitrate())));
    }

    public static final String a(YoutubeCodec youtubeCodec) {
        cr3.f(youtubeCodec, "<this>");
        if (k(youtubeCodec)) {
            int recommendBitrate = youtubeCodec.getRecommendBitrate();
            String M = AppUtil.M(R.string.music_fast_title, recommendBitrate + "K");
            cr3.e(M, "getString(com.wandoujia.…, \"${recommendBitrate}K\")");
            return M;
        } else if (j(youtubeCodec)) {
            int recommendBitrate2 = youtubeCodec.getRecommendBitrate();
            String M2 = AppUtil.M(R.string.music_classic_title, recommendBitrate2 + "K");
            cr3.e(M2, "getString(com.wandoujia.…, \"${recommendBitrate}K\")");
            return M2;
        } else if (l(youtubeCodec)) {
            String M3 = AppUtil.M(R.string.video_fast_option, d(youtubeCodec.getAlias(), youtubeCodec.getRecommendBitrate()));
            cr3.e(M3, "getString(com.wandoujia.…alias, recommendBitrate))");
            return M3;
        } else if (m(youtubeCodec)) {
            String M4 = AppUtil.M(R.string.video_high_quality_option, d(youtubeCodec.getAlias(), youtubeCodec.getRecommendBitrate()));
            cr3.e(M4, "getString(com.wandoujia.…alias, recommendBitrate))");
            return M4;
        } else {
            return "";
        }
    }

    public static final String b(YoutubeCodec youtubeCodec) {
        cr3.f(youtubeCodec, "<this>");
        String q = MediaUtil.q(youtubeCodec.getMime());
        cr3.e(q, "resolveExtensionFromMime(mime)");
        return q;
    }

    public static final String c(FormatWrap formatWrap) {
        cr3.f(formatWrap, "<this>");
        String tag = formatWrap.getFormat().getTag();
        cr3.e(tag, "format.tag");
        return tag;
    }

    public static final String d(String str, int i) {
        if (str != null) {
            if (i > YoutubeCodec.MP4_2K.getRecommendBitrate() && wq7.w(str, "60FPS", false, 2, null)) {
                return str;
            }
            Locale locale = Locale.ROOT;
            String lowerCase = ((String) StringsKt__StringsKt.C0(str, new String[]{" "}, false, 0, 6, null).get(0)).toLowerCase(locale);
            cr3.e(lowerCase, "toLowerCase(...)");
            if (wq7.w(lowerCase, CampaignEx.JSON_KEY_AD_K, false, 2, null)) {
                lowerCase = lowerCase.toUpperCase(locale);
                cr3.e(lowerCase, "toUpperCase(...)");
            }
            if (lowerCase != null) {
                return lowerCase;
            }
        }
        return "";
    }

    public static final Object e(Map map, Object obj, Object obj2) {
        Object obj3;
        if (map.containsKey(obj) && (obj3 = map.get(obj)) != null) {
            return obj3;
        }
        return obj2;
    }

    public static final int f(FormatWrap formatWrap) {
        cr3.f(formatWrap, "<this>");
        if (i(formatWrap)) {
            return R.drawable.ic_music;
        }
        if (q(formatWrap)) {
            return R.drawable.ic_video;
        }
        return 0;
    }

    public static final String g(YoutubeCodec youtubeCodec) {
        cr3.f(youtubeCodec, "<this>");
        int intValue = ((Number) e(a, youtubeCodec, Integer.valueOf(youtubeCodec.getRecommendBitrate()))).intValue();
        String r = r(youtubeCodec);
        return r + "_" + intValue;
    }

    public static final String h(FormatWrap formatWrap) {
        cr3.f(formatWrap, "<this>");
        return g(formatWrap.getYoutubeCodec());
    }

    public static final boolean i(FormatWrap formatWrap) {
        cr3.f(formatWrap, "<this>");
        return formatWrap.getYoutubeCodec().isAudio();
    }

    public static final boolean j(YoutubeCodec youtubeCodec) {
        cr3.f(youtubeCodec, "<this>");
        if (n(youtubeCodec.getMime()) && youtubeCodec.getRecommendBitrate() >= YoutubeCodec.MP3_70K.getRecommendBitrate()) {
            return true;
        }
        if (youtubeCodec.isAudio() && youtubeCodec.getRecommendBitrate() >= YoutubeCodec.MP3_160K.getRecommendBitrate()) {
            return true;
        }
        return false;
    }

    public static final boolean k(YoutubeCodec youtubeCodec) {
        cr3.f(youtubeCodec, "<this>");
        if (!n(youtubeCodec.getMime()) && youtubeCodec.getRecommendBitrate() < YoutubeCodec.MP3_160K.getRecommendBitrate()) {
            return true;
        }
        return false;
    }

    public static final boolean l(YoutubeCodec youtubeCodec) {
        cr3.f(youtubeCodec, "<this>");
        if (p(youtubeCodec) && youtubeCodec.getRecommendBitrate() < YoutubeCodec.MP4_720P.getRecommendBitrate()) {
            return true;
        }
        return false;
    }

    public static final boolean m(YoutubeCodec youtubeCodec) {
        cr3.f(youtubeCodec, "<this>");
        if (p(youtubeCodec) && youtubeCodec.getRecommendBitrate() >= YoutubeCodec.MP4_720P.getRecommendBitrate()) {
            return true;
        }
        return false;
    }

    public static final boolean n(String str) {
        if (str != null) {
            return wq7.v(str, "mp3", true);
        }
        return false;
    }

    public static final boolean o(FormatWrap formatWrap) {
        cr3.f(formatWrap, "<this>");
        return YoutubeFormatUtils.a.C(c(formatWrap));
    }

    public static final boolean p(YoutubeCodec youtubeCodec) {
        cr3.f(youtubeCodec, "<this>");
        String mime = youtubeCodec.getMime();
        cr3.e(mime, Format.Fields.MIME);
        return wq7.M(mime, "video", false, 2, null);
    }

    public static final boolean q(FormatWrap formatWrap) {
        cr3.f(formatWrap, "<this>");
        return p(formatWrap.getYoutubeCodec());
    }

    public static final String r(YoutubeCodec youtubeCodec) {
        cr3.f(youtubeCodec, "<this>");
        if (youtubeCodec.isAudio()) {
            if (k(youtubeCodec)) {
                return "Fast";
            }
            return "Classic MP3";
        } else if (p(youtubeCodec)) {
            if (l(youtubeCodec)) {
                return "Fast";
            }
            return "High quality";
        } else {
            return "";
        }
    }

    public static final int s(YoutubeCodec youtubeCodec) {
        cr3.f(youtubeCodec, "<this>");
        if (youtubeCodec.isAudio()) {
            if (k(youtubeCodec)) {
                return 1;
            }
            return 2;
        } else if (p(youtubeCodec)) {
            if (l(youtubeCodec)) {
                return 3;
            }
            return 4;
        } else {
            return -1;
        }
    }

    public static final int t(FormatWrap formatWrap) {
        cr3.f(formatWrap, "<this>");
        return s(formatWrap.getYoutubeCodec());
    }

    public static final String u(YoutubeCodec youtubeCodec) {
        cr3.f(youtubeCodec, "<this>");
        if (k(youtubeCodec)) {
            String L = AppUtil.L(R.string.music_fast_option);
            cr3.e(L, "getString(com.wandoujia.…string.music_fast_option)");
            return L;
        } else if (j(youtubeCodec)) {
            String L2 = AppUtil.L(R.string.music_classic_option);
            cr3.e(L2, "getString(com.wandoujia.…ing.music_classic_option)");
            return L2;
        } else if (l(youtubeCodec)) {
            String L3 = AppUtil.L(R.string.music_fast_option);
            cr3.e(L3, "getString(com.wandoujia.…string.music_fast_option)");
            return L3;
        } else if (m(youtubeCodec)) {
            String L4 = AppUtil.L(R.string.high_quality);
            cr3.e(L4, "getString(com.wandoujia.…se.R.string.high_quality)");
            return L4;
        } else {
            return "";
        }
    }

    public static final String v(YoutubeCodec youtubeCodec) {
        cr3.f(youtubeCodec, "<this>");
        if (k(youtubeCodec)) {
            String L = AppUtil.L(R.string.music_fast_option);
            cr3.e(L, "getString(com.wandoujia.…string.music_fast_option)");
            return L;
        } else if (j(youtubeCodec)) {
            String L2 = AppUtil.L(R.string.music_classic_option);
            cr3.e(L2, "getString(com.wandoujia.…ing.music_classic_option)");
            return L2;
        } else if (l(youtubeCodec)) {
            String M = AppUtil.M(R.string.video_fast_option, d(youtubeCodec.getAlias(), youtubeCodec.getRecommendBitrate()));
            cr3.e(M, "getString(com.wandoujia.…alias, recommendBitrate))");
            return M;
        } else if (m(youtubeCodec)) {
            String M2 = AppUtil.M(R.string.video_high_quality_option, d(youtubeCodec.getAlias(), youtubeCodec.getRecommendBitrate()));
            cr3.e(M2, "getString(com.wandoujia.…alias, recommendBitrate))");
            return M2;
        } else {
            return "";
        }
    }
}
