package com.snaptube.premium.home.social;

import com.snaptube.premium.R;
import com.snaptube.premium.home.social.SocialGuideAdActivity;
import com.wandoujia.base.config.GlobalConfig;
import java.util.Arrays;
import java.util.List;
import o.cr3;
import o.dh7;
import o.gt8;
/* loaded from: classes4.dex */
public final class a extends gt8 {
    private final String C(int i) {
        String string = GlobalConfig.getAppContext().getString(i);
        cr3.e(string, "getAppContext().getString(resId)");
        return string;
    }

    public final String N(String str) {
        if (!cr3.a("twitter", str) && !cr3.a("snapchat", str)) {
            return S();
        }
        return V();
    }

    public final String S() {
        String C = C(R.string.click_more);
        return "2. " + C;
    }

    public final String T() {
        String C = C(R.string.click_share_again);
        return "2. " + C;
    }

    public final String V() {
        String C = C(R.string.click_share_via);
        return "2. " + C;
    }

    public final SocialGuideAdActivity.GuideModel s(int i, String str, String str2) {
        String str3;
        String t = t(3, R.string.find_and_click_snaptube, C(R.string.snaptube));
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            return null;
                        }
                        String str4 = "";
                        if (str == null) {
                            str3 = "";
                        } else {
                            str3 = str;
                        }
                        List c = dh7.a.c(str2);
                        if (str != null) {
                            str4 = str;
                        }
                        return new SocialGuideAdActivity.GuideModel(5, str3, 0, c, y(str4), R.drawable.pic_other_intro_1, N(str2), R.drawable.pic_other_intro_2, t, Integer.valueOf((int) R.drawable.pic_other_intro_3), str2);
                    }
                    return new SocialGuideAdActivity.GuideModel(4, C(R.string.youtube), 0, dh7.a.c("youtube"), y(C(R.string.youtube)), R.drawable.pic_ytb_intro_1, S(), R.drawable.pic_ytb_intro_2, t, Integer.valueOf((int) R.drawable.pic_other_intro_3), "youtube");
                }
                return new SocialGuideAdActivity.GuideModel(3, C(R.string.facebook), R.drawable.ic_facebook_colored, dh7.a.c("facebook"), y(C(R.string.facebook)), R.drawable.pic_fb_intro_1, S(), R.drawable.pic_fb_intro_2, t, Integer.valueOf((int) R.drawable.pic_other_intro_3), "facebook");
            }
            return new SocialGuideAdActivity.GuideModel(2, C(R.string.instagram), R.drawable.ic_instagram_colored, dh7.a.c("instagram"), y(C(R.string.instagram)), R.drawable.pic_ins_intro_1, T(), R.drawable.pic_ins_intro_2, t, Integer.valueOf((int) R.drawable.pic_other_intro_3), "instagram");
        }
        return new SocialGuideAdActivity.GuideModel(1, C(R.string.tiktok), R.drawable.ic_tiktok_colored, dh7.a.c("tiktok"), y(C(R.string.tiktok)), R.drawable.pic_tt_intro_1, S(), R.drawable.pic_tt_intro_2, t, Integer.valueOf((int) R.drawable.pic_other_intro_3), "tiktok");
    }

    public final String t(int i, int i2, String str) {
        String format = String.format(C(i2), Arrays.copyOf(new Object[]{str}, 1));
        cr3.e(format, "format(...)");
        return i + ". " + format;
    }

    public final String y(String str) {
        return t(1, R.string.open_facebook_click_share, str);
    }
}
