package com.mbridge.msdk.e.a.a;

import com.mbridge.msdk.e.a.p;
/* loaded from: classes2.dex */
public final class d implements com.mbridge.msdk.e.a.d {
    @Override // com.mbridge.msdk.e.a.d
    public final String a(p<?> pVar) {
        String i = pVar.i();
        int g = pVar.g();
        if (g == 0) {
            return i;
        }
        return Integer.toString(g) + '-' + i;
    }
}
