package com.bytedance.sdk.openadsdk.multipro.lc;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.bTk.EW.bTk;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.multipro.Zd;
import java.util.Objects;
/* loaded from: classes.dex */
public class EW implements com.bytedance.sdk.openadsdk.multipro.EW {
    public static boolean NP() {
        if (PS.EW() == null) {
            return false;
        }
        try {
            bTk Zd = Zd();
            if (Zd != null) {
                return "true".equals(Zd.EW(Uri.parse(oA() + "isSilent")));
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    private static bTk Zd() {
        try {
            if (PS.EW() != null) {
                return com.bytedance.sdk.openadsdk.multipro.EW.EW.EW(PS.EW());
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String lc() {
        if (PS.EW() == null) {
            return null;
        }
        try {
            bTk Zd = Zd();
            if (Zd != null) {
                return Zd.EW(Uri.parse(oA() + "maxRit"));
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    private static String oA() {
        return Zd.NP + "/t_frequent/";
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.EW
    public int EW(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.EW
    public int EW(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.EW
    public Cursor EW(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.EW
    public Uri EW(@NonNull Uri uri, @Nullable ContentValues contentValues) {
        return null;
    }

    public static boolean EW(String str) {
        if (PS.EW() == null) {
            return false;
        }
        try {
            bTk Zd = Zd();
            if (Zd != null) {
                return "true".equals(Zd.EW(Uri.parse(oA() + "checkFrequency?rit=" + str)));
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.EW
    @NonNull
    public String EW() {
        return "t_frequent";
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.EW
    public String EW(@NonNull Uri uri) {
        Objects.toString(uri);
        String str = uri.getPath().split("/")[2];
        if ("checkFrequency".equals(str)) {
            return com.bytedance.sdk.openadsdk.core.oIF.EW.EW().EW(uri.getQueryParameter("rit")) ? "true" : "false";
        } else if ("isSilent".equals(str)) {
            return com.bytedance.sdk.openadsdk.core.oIF.EW.EW().NP() ? "true" : "false";
        } else if ("maxRit".equals(str)) {
            return com.bytedance.sdk.openadsdk.core.oIF.EW.EW().lc();
        } else {
            return null;
        }
    }
}
