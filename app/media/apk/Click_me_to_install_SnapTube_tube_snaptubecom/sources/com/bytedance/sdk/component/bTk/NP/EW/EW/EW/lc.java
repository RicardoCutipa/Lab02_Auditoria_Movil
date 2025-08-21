package com.bytedance.sdk.component.bTk.NP.EW.EW.EW;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import java.util.List;
/* loaded from: classes.dex */
public class lc {
    public static void EW(Context context, String str, List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> list) {
        if (list == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            EW.EW(context).EW().EW(str, (String) null, list);
        } catch (Throwable unused) {
            com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("insert ignore");
        }
    }

    public static int EW(Context context, String str, String str2, String[] strArr) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("DBMultiUtils  delete start");
            return EW.EW(context).EW().EW(str, str2, strArr);
        } catch (Throwable unused) {
            com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("delete ignore");
            return 0;
        }
    }

    public static Cursor EW(Context context, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return EW.EW(context).EW().EW(str, strArr, str2, strArr2, null, null, str5);
        } catch (Throwable unused) {
            com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("query ignore");
            return null;
        }
    }

    public static void EW(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            EW.EW(context).EW().EW(Uri.decode(str));
        } catch (Throwable unused) {
            com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("execSQL ignore");
        }
    }
}
