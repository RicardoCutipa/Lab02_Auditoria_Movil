package com.mbridge.msdk.newreward.function.d.c;

import java.io.File;
import java.util.ArrayList;
/* loaded from: classes3.dex */
public final class n extends a<File> {
    private final y b;
    private File c;

    public n(com.mbridge.msdk.newreward.function.d.a.b bVar, com.mbridge.msdk.newreward.function.d.a.a aVar) {
        super(bVar, aVar);
        this.b = new y(a(), b(), this, 100);
    }

    public final void a(File file) {
        this.c = file;
    }

    public final File f() {
        return this.c;
    }

    @Override // com.mbridge.msdk.newreward.function.d.c.o
    public final boolean g() {
        ArrayList<Integer> rsIgnoreCheckRule;
        if (b() == null || b().g() == null || (rsIgnoreCheckRule = b().g().getRsIgnoreCheckRule()) == null) {
            return false;
        }
        return rsIgnoreCheckRule.contains(0);
    }

    @Override // com.mbridge.msdk.newreward.function.d.c.o
    public final int h() {
        return 1;
    }

    @Override // com.mbridge.msdk.newreward.function.d.c.o
    public final boolean i() {
        return true;
    }

    @Override // com.mbridge.msdk.newreward.function.d.c.o
    public final String j() {
        if (b() != null && b().g() != null) {
            return b().g().getVideoUrlEncode();
        }
        return "";
    }

    @Override // com.mbridge.msdk.newreward.function.d.c.o
    public final q k() {
        return this.b;
    }
}
