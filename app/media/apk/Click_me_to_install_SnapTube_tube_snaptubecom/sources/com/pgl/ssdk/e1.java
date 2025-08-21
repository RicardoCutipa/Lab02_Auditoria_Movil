package com.pgl.ssdk;

import android.content.Context;
/* loaded from: classes3.dex */
public class e1 extends m0 {
    private Context p;

    public e1(Context context, String str) {
        super(context, str);
        this.p = context;
        this.c = l0.b() + b();
    }

    @Override // com.pgl.ssdk.m0
    public boolean a(int i, byte[] bArr) {
        Object a;
        try {
            a = b1.a(bArr);
        } catch (Throwable unused) {
        }
        if ((a instanceof Integer) && ((Integer) a).intValue() == 0) {
            b1.a = 200;
            return true;
        }
        if (a instanceof String) {
            b1.d = (String) a;
            b1.a = 200;
            return true;
        }
        return false;
    }

    public String b() {
        return "?os=android&app_id=" + b1.c + "&did=" + com.pgl.ssdk.ces.b.e() + "&app_ver=" + z.g(this.p) + "&platform=android&ver=6.4.0.0.overseas-rc.5&mode=1";
    }
}
