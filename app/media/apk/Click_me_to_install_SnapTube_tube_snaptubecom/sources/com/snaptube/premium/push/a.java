package com.snaptube.premium.push;

import android.content.Context;
import com.snaptube.premium.push.PushReporter;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import o.ha6;
import o.qn5;
import o.wt;
/* loaded from: classes4.dex */
public class a {
    public static boolean a(qn5 qn5Var) {
        if (System.currentTimeMillis() - qn5Var.e > GlobalConfig.getPushExpireTimeInMillis()) {
            return true;
        }
        return false;
    }

    public static void b(Context context, qn5 qn5Var) {
        if (a(qn5Var)) {
            ProductionEnv.debugLog("PushMessageProcessor", "Push is expired!");
            PushReporter.k(qn5Var, "expired");
        } else if (wt.c(qn5Var.b)) {
            ProductionEnv.debugLog("PushMessageProcessor", "Blacklist intercepted this push");
            PushReporter.k(qn5Var, "blacklist_intercepted");
        } else if (!wt.b(context).a(qn5Var.b)) {
            PushReporter.f(PushReporter.PushError.CAMPAIGN_ID_DUPLICATE, qn5Var.toString());
            ProductionEnv.d("PushMessageProcessor", "the campaignId maybe duplicate: " + qn5Var.b);
        } else {
            ha6.c(context, qn5Var);
        }
    }
}
