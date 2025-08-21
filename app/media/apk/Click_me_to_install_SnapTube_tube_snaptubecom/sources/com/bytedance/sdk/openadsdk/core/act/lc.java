package com.bytedance.sdk.openadsdk.core.act;

import android.content.Context;
import android.net.Uri;
import androidx.browser.customtabs.CustomTabsIntent;
import o.q91;
/* loaded from: classes.dex */
public class lc implements NP {
    public static void EW(Context context, String str, CustomTabsIntent customTabsIntent, Uri uri) {
        customTabsIntent.a.setPackage(str);
        customTabsIntent.a(context, uri);
    }

    @Override // com.bytedance.sdk.openadsdk.core.act.NP
    public void EW(q91 q91Var) {
        throw null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.act.NP
    public void EW() {
        throw null;
    }
}
