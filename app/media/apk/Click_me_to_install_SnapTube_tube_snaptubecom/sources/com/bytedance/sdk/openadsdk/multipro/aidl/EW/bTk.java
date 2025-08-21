package com.bytedance.sdk.openadsdk.multipro.aidl.EW;

import android.content.ContentValues;
import android.net.Uri;
import com.bytedance.sdk.component.bTk.EW.bTk;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.settings.seu;
import java.util.Map;
/* loaded from: classes.dex */
public class bTk extends bTk.EW {
    private static volatile bTk EW;

    public static bTk NP() {
        if (EW == null) {
            synchronized (bTk.class) {
                try {
                    if (EW == null) {
                        EW = new bTk();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return EW;
    }

    @Override // com.bytedance.sdk.component.bTk.EW.bTk
    public Map EW(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        if (seu.EW()) {
            try {
                return com.bytedance.sdk.openadsdk.multipro.EW.EW.EW(com.bytedance.sdk.openadsdk.multipro.oA.EW(PS.EW()).EW(uri, strArr, str, strArr2, str2));
            } catch (Throwable unused) {
                return null;
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.bTk.EW.bTk
    public String EW(Uri uri) {
        if (seu.EW()) {
            return com.bytedance.sdk.openadsdk.multipro.oA.EW(PS.EW()).EW(uri);
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.bTk.EW.bTk
    public String EW(Uri uri, ContentValues contentValues) {
        Uri EW2;
        if (seu.EW() && (EW2 = com.bytedance.sdk.openadsdk.multipro.oA.EW(PS.EW()).EW(uri, contentValues)) != null) {
            return EW2.toString();
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.bTk.EW.bTk
    public int EW(Uri uri, String str, String[] strArr) {
        if (seu.EW()) {
            return com.bytedance.sdk.openadsdk.multipro.oA.EW(PS.EW()).EW(uri, str, strArr);
        }
        return 0;
    }

    @Override // com.bytedance.sdk.component.bTk.EW.bTk
    public int EW(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        if (seu.EW()) {
            return com.bytedance.sdk.openadsdk.multipro.oA.EW(PS.EW()).EW(uri, contentValues, str, strArr);
        }
        return 0;
    }
}
