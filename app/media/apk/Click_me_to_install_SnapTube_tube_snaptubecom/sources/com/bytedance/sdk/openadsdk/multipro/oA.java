package com.bytedance.sdk.openadsdk.multipro;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.dex */
public class oA implements EW {
    private static volatile oA EW;
    private static WeakReference<Context> NP;
    private static final List<EW> lc;

    static {
        List<EW> synchronizedList = Collections.synchronizedList(new ArrayList());
        lc = synchronizedList;
        synchronizedList.add(new com.bytedance.sdk.openadsdk.multipro.Zd.lc());
        synchronizedList.add(new com.bytedance.sdk.openadsdk.multipro.EW.NP());
        synchronizedList.add(new com.bytedance.sdk.openadsdk.multipro.lc.EW());
        synchronizedList.add(new com.bytedance.sdk.openadsdk.Zd.EW.oA(new com.bytedance.sdk.component.bTk.EW.NP.NP.NP()));
        Iterator<EW> it2 = synchronizedList.iterator();
        while (it2.hasNext()) {
            it2.next();
        }
    }

    private oA() {
    }

    public static oA EW(Context context) {
        if (context != null) {
            NP = new WeakReference<>(context.getApplicationContext());
        }
        if (EW == null) {
            synchronized (oA.class) {
                try {
                    if (EW == null) {
                        EW = new oA();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return EW;
    }

    private EW NP(Uri uri) {
        if (uri == null || !lc(uri)) {
            return null;
        }
        String[] split = uri.getPath().split("/");
        if (split.length < 2) {
            return null;
        }
        String str = split[1];
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (EW ew : lc) {
            if (str.equals(ew.EW())) {
                return ew;
            }
        }
        return null;
    }

    private boolean lc(Uri uri) {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.EW
    @NonNull
    public String EW() {
        return "";
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.EW
    public Cursor EW(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        try {
            EW NP2 = NP(uri);
            if (NP2 != null) {
                return NP2.EW(uri, strArr, str, strArr2, str2);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.EW
    public String EW(@NonNull Uri uri) {
        try {
            EW NP2 = NP(uri);
            if (NP2 != null) {
                return NP2.EW(uri);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.EW
    public Uri EW(@NonNull Uri uri, @Nullable ContentValues contentValues) {
        try {
            EW NP2 = NP(uri);
            if (NP2 != null) {
                return NP2.EW(uri, contentValues);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.EW
    public int EW(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        try {
            EW NP2 = NP(uri);
            if (NP2 != null) {
                return NP2.EW(uri, str, strArr);
            }
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.EW
    public int EW(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        try {
            EW NP2 = NP(uri);
            if (NP2 != null) {
                return NP2.EW(uri, contentValues, str, strArr);
            }
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }
}
