package com.bytedance.sdk.openadsdk.multipro.EW;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.bTk.EW.bTk;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.oA;
import com.bytedance.sdk.openadsdk.multipro.Zd;
import com.bytedance.sdk.openadsdk.utils.WDI;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes.dex */
public class EW {
    public static bTk EW;
    private static final ConcurrentHashMap<String, Object> NP = new ConcurrentHashMap<>();

    public static bTk EW(Context context) {
        if (context == null) {
            try {
                PS.EW();
            } catch (Throwable unused) {
                WDI.dZO("binder error");
            }
        }
        if (EW == null) {
            if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
                EW = bTk.EW.EW(com.bytedance.sdk.openadsdk.multipro.aidl.EW.EW().EW(5));
            } else {
                EW = com.bytedance.sdk.openadsdk.multipro.aidl.EW.bTk.NP();
            }
        }
        return EW;
    }

    private static String EW() {
        return Zd.NP + "/t_db/ttopensdk.db/";
    }

    public static void EW(Context context, String str, ContentValues contentValues) {
        if (contentValues == null || TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (EW(str)) {
            if (!com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
                oA.EW(context).EW().EW(str, (String) null, contentValues);
                return;
            }
            bTk EW2 = EW(context);
            if (EW2 != null) {
                EW2.EW(Uri.parse(EW() + str), contentValues);
            }
        }
    }

    public static int EW(Context context, String str, String str2, String[] strArr) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        synchronized (EW(str)) {
            if (!com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
                return oA.EW(context).EW().EW(str, str2, strArr);
            }
            bTk EW2 = EW(context);
            if (EW2 != null) {
                return EW2.EW(Uri.parse(EW() + str), str2, strArr);
            }
            return 0;
        }
    }

    public static int EW(Context context, String str, ContentValues contentValues, String str2, String[] strArr) {
        if (contentValues != null && !TextUtils.isEmpty(str)) {
            synchronized (EW(str)) {
                if (!com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
                    return oA.EW(context).EW().EW(str, contentValues, str2, strArr);
                }
                bTk EW2 = EW(context);
                if (EW2 != null) {
                    return EW2.EW(Uri.parse(EW() + str), contentValues, str2, strArr);
                }
            }
        }
        return 0;
    }

    public static Map<String, List<String>> EW(Context context, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (EW(str)) {
            if (!com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
                return EW(oA.EW(context).EW().EW(str, strArr, str2, strArr2, str3, str4, str5));
            }
            bTk EW2 = EW(context);
            if (EW2 != null) {
                return EW2.EW(Uri.parse(EW() + str), strArr, str2, strArr2, str5);
            }
            return null;
        }
    }

    public static Map<String, List<String>> EW(Cursor cursor) {
        HashMap hashMap = new HashMap();
        if (cursor != null) {
            try {
                String[] columnNames = cursor.getColumnNames();
                while (cursor.getCount() > 0 && cursor.moveToNext()) {
                    for (String str : columnNames) {
                        if (!hashMap.containsKey(str)) {
                            hashMap.put(str, new LinkedList());
                        }
                        ((List) hashMap.get(str)).add(cursor.getString(cursor.getColumnIndex(str)));
                    }
                }
            } catch (Throwable unused) {
            }
            cursor.close();
        }
        return hashMap;
    }

    private static Object EW(String str) {
        Object obj;
        ConcurrentHashMap<String, Object> concurrentHashMap = NP;
        Object obj2 = concurrentHashMap.get(str);
        if (obj2 == null) {
            synchronized (EW.class) {
                try {
                    obj = concurrentHashMap.get(str);
                    if (obj == null) {
                        obj = new Object();
                        concurrentHashMap.put(str, obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return obj;
        }
        return obj2;
    }
}
