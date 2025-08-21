package o;

import java.util.List;
import java.util.Map;
/* loaded from: classes4.dex */
public final class dh7 {
    public static final dh7 a = new dh7();
    public static final Map b = kotlin.collections.d.j(ca8.a("youtube", "external_download_ad_open_ytb"), ca8.a("tiktok", "external_download_ad_open_tt"), ca8.a("instagram", "external_download_ad_open_ins"), ca8.a("facebook", "external_download_ad_open_fb"), ca8.a("pinterest", "external_download_ad_open_pin"), ca8.a("twitter", "external_download_ad_open_x"), ca8.a("kwai", "external_download_ad_open_kwai"), ca8.a("threads", "external_download_ad_open_threads"), ca8.a("snapchat", "external_download_ad_open_snapchat"), ca8.a("dailymotion", "external_download_ad_open_dm"), ca8.a("soundcloud", "external_download_ad_open_sc"), ca8.a("bluesky", "external_download_ad_open_bs"), ca8.a("okru", "external_download_ad_open_okru"));
    public static final Map c = kotlin.collections.d.j(ca8.a("youtube", "external_download_ad_ytb"), ca8.a("whatsapp", "external_download_ad_wa"), ca8.a("tiktok", "external_download_ad_tt"), ca8.a("instagram", "external_download_ad_ins"), ca8.a("facebook", "external_download_ad_fb"), ca8.a("pinterest", "external_download_ad_pin"), ca8.a("twitter", "external_download_ad_x"), ca8.a("kwai", "external_download_ad_kwai"), ca8.a("threads", "external_download_ad_threads"), ca8.a("snapchat", "external_download_ad_snapchat"), ca8.a("dailymotion", "external_download_ad_dm"), ca8.a("soundcloud", "external_download_ad_sc"), ca8.a("bluesky", "external_download_ad_bs"), ca8.a("okru", "external_download_ad_okru"));
    public static final Map d = kotlin.collections.d.j(ca8.a("youtube", uu0.d("com.google.android.youtube")), ca8.a("whatsapp", uu0.d("com.whatsapp")), ca8.a("tiktok", vu0.m("com.zhiliaoapp.musically", "com.ss.android.ugc.trill")), ca8.a("instagram", uu0.d("com.instagram.android")), ca8.a("facebook", vu0.m("com.facebook.lite", "com.facebook.katana")), ca8.a("pinterest", uu0.d("com.pinterest")), ca8.a("twitter", uu0.d("com.twitter.android")), ca8.a("kwai", vu0.m("com.kwai.shooting", "com.smile.kuaishou")), ca8.a("threads", uu0.d("com.instagram.threads")), ca8.a("snapchat", uu0.d("com.snapchat.android")), ca8.a("dailymotion", uu0.d("com.dailymotion.dailymotion")), ca8.a("soundcloud", uu0.d("com.soundcloud.android")), ca8.a("bluesky", uu0.d("com.bsky.app")), ca8.a("okru", uu0.d("ru.ok.android")));

    public final String a(String str) {
        String str2 = (String) c.get(str);
        if (str2 == null) {
            return "";
        }
        return str2;
    }

    public final String b(String str) {
        String str2 = (String) b.get(str);
        if (str2 == null) {
            return "";
        }
        return str2;
    }

    public final List c(String str) {
        List list = (List) d.get(str);
        if (list == null) {
            return vu0.j();
        }
        return list;
    }
}
