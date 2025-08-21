package com.snaptube.premium.uninstall;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import com.snaptube.premium.notification.STNotification;
import com.snaptube.premium.push.parser.PushEntityParseService;
import o.cr3;
import o.d61;
import o.tu2;
import o.yn5;
import o.zd0;
/* loaded from: classes4.dex */
public final class AppUninstallSurveyNotify {
    public static final AppUninstallSurveyNotify a = new AppUninstallSurveyNotify();

    public final void a(Context context, Bundle bundle, String str, String str2, String str3, tu2 tu2Var) {
        cr3.f(context, "context");
        cr3.f(bundle, "bundle");
        cr3.f(str, "title");
        cr3.f(tu2Var, "showCallback");
        STNotification sTNotification = STNotification.PUSH;
        if (!sTNotification.isChannelEnabled()) {
            return;
        }
        Intent d = PushEntityParseService.d(context, bundle, AppUninstallNotifyHandler.class);
        cr3.e(d, "clickIntent");
        NotificationCompat.e n = sTNotification.builderWithIcon().l(true).h(true).M(1).D(1).s(1).p(str).o(str2).n(yn5.h(context, 0, d, 0));
        cr3.e(n, "PUSH.builderWithIcon()\n …tentIntent(pendingIntent)");
        zd0.d(d61.b(), null, null, new AppUninstallSurveyNotify$show$1(str3, n, tu2Var, context, null), 3, null);
    }
}
