package com.mbridge.msdk.newreward.function.d.c;

import android.text.TextUtils;
/* loaded from: classes3.dex */
public final class m extends c {
    private final String c;

    public m(com.mbridge.msdk.newreward.function.d.a.b bVar, com.mbridge.msdk.newreward.function.d.a.a aVar, String str) {
        super(bVar, aVar);
        this.c = str;
        b(true);
    }

    @Override // com.mbridge.msdk.newreward.function.d.c.c
    public final boolean a_() {
        return true;
    }

    @Override // com.mbridge.msdk.newreward.function.d.c.o
    public final int h() {
        return 7;
    }

    @Override // com.mbridge.msdk.newreward.function.d.c.o
    public final String j() {
        if (TextUtils.isEmpty(this.c)) {
            return "";
        }
        return this.c;
    }

    @Override // com.mbridge.msdk.newreward.function.d.c.o
    public final q k() {
        return new v(a(), b(), this);
    }
}
