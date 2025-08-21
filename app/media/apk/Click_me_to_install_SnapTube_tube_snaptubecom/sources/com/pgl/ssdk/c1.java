package com.pgl.ssdk;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.vungle.ads.internal.protos.Sdk;
/* loaded from: classes3.dex */
public class c1 implements Runnable {
    private final d1 a;
    private final Context b;

    public c1(Context context, d1 d1Var) {
        this.a = d1Var;
        this.b = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        byte[] bArr;
        String b = l0.b();
        try {
            bArr = (byte[]) com.pgl.ssdk.ces.a.meta(Sdk.SDKError.Reason.MRAID_ERROR_VALUE, this.b, null);
        } catch (Throwable unused) {
            b1.a = PglCryptUtils.LOAD_SO_FAILED;
        }
        if (bArr != null && bArr.length > 0) {
            if (TextUtils.isEmpty(b)) {
                return;
            }
            new e1(this.b, null).a(1, 2, bArr);
            d1 d1Var = this.a;
            if (d1Var != null) {
                d1Var.a(b1.a());
                return;
            }
            return;
        }
        b1.a = PglCryptUtils.LOAD_SO_FAILED;
    }
}
