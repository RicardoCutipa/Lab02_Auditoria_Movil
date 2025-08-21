package com.bytedance.sdk.openadsdk.multipro.EW;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.oA;
/* loaded from: classes.dex */
public class NP implements com.bytedance.sdk.openadsdk.multipro.EW {
    private static final Object NP = new Object();
    private Context EW;

    private boolean NP(Uri uri) {
        return uri == null || TextUtils.isEmpty(uri.getPath());
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.EW
    @NonNull
    public String EW() {
        return "t_db";
    }

    private Context NP() {
        Context context = this.EW;
        return context == null ? PS.EW() : context;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.EW
    public Cursor EW(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        synchronized (NP) {
            try {
                if (NP(uri)) {
                    return null;
                }
                String[] split = uri.getPath().split("/");
                if (split != null && split.length >= 4) {
                    String str3 = split[2];
                    String str4 = split[3];
                    if ("ttopensdk.db".equals(str3)) {
                        return oA.EW(NP()).EW().EW(str4, strArr, str, strArr2, null, null, str2);
                    }
                    return null;
                }
                return null;
            } finally {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.EW
    public String EW(@NonNull Uri uri) {
        synchronized (NP) {
            try {
                if (NP(uri)) {
                    return null;
                }
                String[] split = uri.getPath().split("/");
                if (split != null && split.length >= 5) {
                    String str = split[2];
                    String str2 = split[4];
                    if ("ttopensdk.db".equals(str)) {
                        if ("execSQL".equals(str2)) {
                            String queryParameter = uri.getQueryParameter("sql");
                            if (!TextUtils.isEmpty(queryParameter)) {
                                oA.EW(NP()).EW().EW(Uri.decode(queryParameter));
                            }
                        } else if ("transactionBegin".equals(str2)) {
                            oA.EW(NP()).EW().NP();
                        } else if ("transactionSetSuccess".equals(str2)) {
                            oA.EW(NP()).EW().lc();
                        } else if ("transactionEnd".equals(str2)) {
                            oA.EW(NP()).EW().Zd();
                        }
                    }
                    return null;
                }
                return null;
            } finally {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.EW
    public Uri EW(@NonNull Uri uri, @Nullable ContentValues contentValues) {
        synchronized (NP) {
            try {
                if (NP(uri)) {
                    return null;
                }
                String[] split = uri.getPath().split("/");
                if (split != null && split.length >= 4) {
                    String str = split[2];
                    String str2 = split[3];
                    if ("ttopensdk.db".equals(str)) {
                        oA.EW(NP()).EW().EW(str2, (String) null, contentValues);
                    }
                    return null;
                }
                return null;
            } finally {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.EW
    public int EW(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        synchronized (NP) {
            try {
                if (NP(uri)) {
                    return 0;
                }
                String[] split = uri.getPath().split("/");
                if (split != null && split.length >= 4) {
                    String str2 = split[2];
                    String str3 = split[3];
                    if ("ttopensdk.db".equals(str2)) {
                        return oA.EW(NP()).EW().EW(str3, str, strArr);
                    }
                    return 0;
                }
                return 0;
            } finally {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.EW
    public int EW(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        synchronized (NP) {
            try {
                if (NP(uri)) {
                    return 0;
                }
                String[] split = uri.getPath().split("/");
                if (split != null && split.length >= 4) {
                    String str2 = split[2];
                    String str3 = split[3];
                    if ("ttopensdk.db".equals(str2)) {
                        return oA.EW(NP()).EW().EW(str3, contentValues, str, strArr);
                    }
                    return 0;
                }
                return 0;
            } finally {
            }
        }
    }
}
