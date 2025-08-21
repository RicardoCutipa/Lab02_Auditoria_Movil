package com.pgl.ssdk.ces;

import android.content.Context;
import android.text.TextUtils;
import com.pgl.ssdk.k0;
import com.pgl.ssdk.l0;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
/* loaded from: classes3.dex */
public class c implements Runnable {
    private Context a;
    private String b;
    private Map<String, Object> c;

    public c(Context context, String str, Map<String, Object> map) {
        this.a = context;
        this.b = str;
        this.c = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            byte[] bArr = (byte[]) a.meta(Sdk.SDKError.Reason.INVALID_WATERFALL_PLACEMENT_ID_VALUE, this.a, new Object[]{this.b, this.c});
            if (bArr == null || bArr.length <= 0 || TextUtils.isEmpty(l0.a())) {
                return;
            }
            new k0(this.a, null).a(1, 2, bArr);
        } catch (Throwable unused) {
        }
    }
}
