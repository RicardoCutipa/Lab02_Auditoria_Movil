package com.mbridge.msdk.foundation.same;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.ad;
import com.mbridge.msdk.foundation.tools.ai;
/* loaded from: classes3.dex */
public final class c {
    public static int a(CampaignEx campaignEx, String str) {
        int b;
        if (campaignEx == null) {
            return -1;
        }
        try {
            if (!TextUtils.isEmpty(campaignEx.getMof_template_url())) {
                b = ai.b(campaignEx.getMof_template_url());
            } else {
                b = ai.b(str);
            }
            return b;
        } catch (Exception e) {
            ad.b("SameTools", e.getMessage());
            return -1;
        }
    }
}
