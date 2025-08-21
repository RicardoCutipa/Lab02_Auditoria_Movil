package com.snaptube.ads.selfbuild;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.snaptube.ads.selfbuild.ApkBroadCastReceiver;
import java.util.HashSet;
import java.util.Set;
import o.h27;
import o.l04;
/* loaded from: classes3.dex */
public class b implements ApkBroadCastReceiver.a {
    public Set a;

    /* loaded from: classes3.dex */
    public static class a {
        public static final b a = new b();
    }

    public static b c() {
        return a.a;
    }

    @Override // com.snaptube.ads.selfbuild.ApkBroadCastReceiver.a
    public void a(Context context, Intent intent) {
        if (!TextUtils.equals("log.apk.installed", intent.getAction())) {
            return;
        }
        String stringExtra = intent.getStringExtra("log.arg1");
        if (TextUtils.isEmpty(stringExtra)) {
            return;
        }
        AdNotificationManager.d().m(stringExtra);
        for (String str : this.a) {
            if (stringExtra.equals(str)) {
                h27.t(context, stringExtra);
                l04.b(context, stringExtra, "ad_auto_launch");
                return;
            }
        }
    }

    public void b(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.a.add(str);
        }
    }

    public b() {
        this.a = new HashSet();
    }
}
