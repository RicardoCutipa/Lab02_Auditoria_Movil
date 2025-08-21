package com.bytedance.sdk.openadsdk.multipro.Zd;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.PS;
import io.intercom.android.sdk.views.holder.AttributeType;
import java.util.Map;
import net.pubnative.library.request.PubnativeRequest;
/* loaded from: classes.dex */
public class lc implements com.bytedance.sdk.openadsdk.multipro.EW {
    private Context EW;

    private Context NP() {
        Context context = this.EW;
        if (context == null) {
            return PS.EW();
        }
        return context;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.EW
    @NonNull
    public String EW() {
        return "t_sp";
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.EW
    public Cursor EW(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        Map<String, ?> lc;
        if (!uri.getPath().split("/")[2].equals("get_all") || (lc = NP.lc(NP(), uri.getQueryParameter("sp_file_name"))) == null) {
            return null;
        }
        MatrixCursor matrixCursor = new MatrixCursor(new String[]{"cursor_name", "cursor_type", "cursor_value"});
        for (String str3 : lc.keySet()) {
            Object[] objArr = new Object[3];
            objArr[0] = str3;
            Object obj = lc.get(str3);
            objArr[2] = obj;
            if (obj instanceof Boolean) {
                objArr[1] = AttributeType.BOOLEAN;
            } else if (obj instanceof String) {
                objArr[1] = "string";
            } else if (obj instanceof Integer) {
                objArr[1] = "int";
            } else if (obj instanceof Long) {
                objArr[1] = PubnativeRequest.Parameters.LONG;
            } else if (obj instanceof Float) {
                objArr[1] = AttributeType.FLOAT;
            }
            matrixCursor.addRow(objArr);
        }
        return matrixCursor;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.EW
    public String EW(@NonNull Uri uri) {
        String[] split = uri.getPath().split("/");
        String str = split[2];
        String str2 = split[3];
        if (str.equals("contain")) {
            return String.valueOf(NP.EW(PS.EW(), uri.getQueryParameter("sp_file_name"), str2));
        }
        return NP.EW(NP(), uri.getQueryParameter("sp_file_name"), str2, str);
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.EW
    public Uri EW(@NonNull Uri uri, @Nullable ContentValues contentValues) {
        if (contentValues == null) {
            return null;
        }
        String str = uri.getPath().split("/")[3];
        Object obj = contentValues.get("value");
        if (obj != null) {
            NP.EW(NP(), uri.getQueryParameter("sp_file_name"), str, obj);
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.EW
    public int EW(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        String[] split = uri.getPath().split("/");
        if (split[2].equals("clean")) {
            NP.NP(NP(), uri.getQueryParameter("sp_file_name"));
            return 0;
        }
        String str2 = split[3];
        if (NP.EW(NP(), uri.getQueryParameter("sp_file_name"), str2)) {
            NP.NP(NP(), uri.getQueryParameter("sp_file_name"), str2);
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.EW
    public int EW(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        if (contentValues == null) {
            return 0;
        }
        EW(uri, contentValues);
        return 0;
    }
}
