package com.mbridge.msdk.mbbid.common.c;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.report.d.c;
import com.mbridge.msdk.foundation.same.report.d.d;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
/* loaded from: classes3.dex */
public class a {
    private static final String a = "com.mbridge.msdk.mbbid.common.c.a";

    public static void a(Context context, String str, String str2, String str3, String str4) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            d dVar = new d();
            dVar.a(DbParams.KEY_CHANNEL_RESULT, 1);
            dVar.a("bidid", str2);
            dVar.a("bid_tk", str4);
            dVar.a("lrid", str3);
            dVar.a("unit_id", str);
            c.a().b("2000064", dVar);
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
        }
    }

    public static void a(Context context, String str, String str2, String str3) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            d dVar = new d();
            dVar.a(DbParams.KEY_CHANNEL_RESULT, 2);
            dVar.a("lrid", str3);
            dVar.a("unit_id", str);
            dVar.a("reason", str2);
            c.a().b("2000064", dVar);
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
        }
    }
}
