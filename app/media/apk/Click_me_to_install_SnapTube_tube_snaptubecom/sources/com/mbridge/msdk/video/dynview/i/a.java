package com.mbridge.msdk.video.dynview.i;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.z;
/* loaded from: classes3.dex */
public final class a {
    public static String a(Context context, int i) {
        String str;
        if (i == 1) {
            str = "_por";
        } else {
            str = "_land";
        }
        String s = z.s(context);
        if (s.startsWith("zh")) {
            if (!s.contains("TW") && !s.contains("HK")) {
                return "mbridge_reward_two_title_zh";
            }
            return "mbridge_reward_two_title_zh_trad";
        } else if (s.startsWith("ja")) {
            return "mbridge_reward_two_title_japan" + str;
        } else if (s.startsWith(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR)) {
            return "mbridge_reward_two_title_germany" + str;
        } else if (s.startsWith("ko")) {
            return "mbridge_reward_two_title_korea" + str;
        } else if (s.startsWith("fr")) {
            return "mbridge_reward_two_title_france" + str;
        } else if (s.startsWith("ar")) {
            return "mbridge_reward_two_title_arabia" + str;
        } else if (s.startsWith("ru")) {
            return "mbridge_reward_two_title_russian" + str;
        } else {
            return "mbridge_reward_two_title_en" + str;
        }
    }

    public static boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Uri parse = Uri.parse(str);
            if (parse != null) {
                String queryParameter = parse.getQueryParameter("alecfc");
                if (TextUtils.isEmpty(queryParameter)) {
                    return false;
                }
                return queryParameter.equals("1");
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static int a(CampaignEx campaignEx) {
        if (campaignEx != null && campaignEx.getRewardTemplateMode() != null) {
            int f = campaignEx.getRewardTemplateMode().f();
            if (f == 302 || f == 802) {
                return -3;
            }
            if (f == 904) {
                return !a(campaignEx.getRewardTemplateMode().e()) ? -1 : -3;
            }
        }
        return 100;
    }
}
