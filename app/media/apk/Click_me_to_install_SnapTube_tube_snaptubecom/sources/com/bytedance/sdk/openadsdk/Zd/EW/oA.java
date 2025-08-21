package com.bytedance.sdk.openadsdk.Zd.EW;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
/* loaded from: classes.dex */
public class oA implements com.bytedance.sdk.openadsdk.multipro.EW {
    private final com.bytedance.sdk.component.bTk.EW.NP.NP.NP EW;

    public oA(com.bytedance.sdk.component.bTk.EW.NP.NP.NP np) {
        this.EW = np;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.EW
    public String EW() {
        com.bytedance.sdk.component.bTk.EW.NP.NP.NP np = this.EW;
        if (np != null) {
            return np.lc();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.EW
    public String EW(Uri uri) {
        com.bytedance.sdk.component.bTk.EW.NP.NP.NP np = this.EW;
        if (np != null) {
            return np.EW(uri);
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.EW
    public Cursor EW(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        com.bytedance.sdk.component.bTk.EW.NP.NP.NP np = this.EW;
        if (np != null) {
            return np.EW(uri, strArr, str, strArr2, str2);
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.EW
    public Uri EW(Uri uri, ContentValues contentValues) {
        com.bytedance.sdk.component.bTk.EW.NP.NP.NP np = this.EW;
        if (np != null) {
            return np.EW(uri, contentValues);
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.EW
    public int EW(Uri uri, String str, String[] strArr) {
        com.bytedance.sdk.component.bTk.EW.NP.NP.NP np = this.EW;
        if (np != null) {
            return np.EW(uri, str, strArr);
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.EW
    public int EW(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        com.bytedance.sdk.component.bTk.EW.NP.NP.NP np = this.EW;
        if (np != null) {
            return np.EW(uri, contentValues, str, strArr);
        }
        return 0;
    }
}
