package com.snaptube.ads.selfbuild;

import android.content.Context;
import android.content.Intent;
import com.snaptube.ads.selfbuild.ApkBroadCastReceiver;
import o.h27;
import o.me6;
/* loaded from: classes3.dex */
public class c implements ApkBroadCastReceiver.a {
    @Override // com.snaptube.ads.selfbuild.ApkBroadCastReceiver.a
    public void a(Context context, Intent intent) {
        String action = intent.getAction();
        if (!b(action)) {
            return;
        }
        String stringExtra = intent.getStringExtra("log.arg1");
        h27.l(context, action, stringExtra, me6.b(context, stringExtra));
    }

    public final boolean b(String str) {
        if (!"log.apk.downloaded".equals(str) && !"log.apk.installed".equals(str) && !"log.apk.start.download".equals(str)) {
            return false;
        }
        return true;
    }
}
