package com.mbridge.msdk.foundation.same.net.f;

import com.mbridge.msdk.foundation.same.net.g;
import com.mbridge.msdk.foundation.same.net.i;
import com.mbridge.msdk.foundation.same.net.l;
/* loaded from: classes3.dex */
public class a implements g {
    private static final String a = "a";
    private final com.mbridge.msdk.foundation.same.net.c b;
    private final com.mbridge.msdk.foundation.same.net.stack.b c;

    public a(com.mbridge.msdk.foundation.same.net.stack.b bVar, com.mbridge.msdk.foundation.same.net.c cVar) {
        this.c = bVar;
        this.b = cVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01de  */
    @Override // com.mbridge.msdk.foundation.same.net.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.mbridge.msdk.foundation.same.net.f.c a(com.mbridge.msdk.foundation.same.net.i<?> r17) throws com.mbridge.msdk.foundation.same.net.b.a {
        /*
            Method dump skipped, instructions count: 735
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.same.net.f.a.a(com.mbridge.msdk.foundation.same.net.i):com.mbridge.msdk.foundation.same.net.f.c");
    }

    private void a(i<?> iVar, com.mbridge.msdk.foundation.same.net.b.a aVar, long j) throws com.mbridge.msdk.foundation.same.net.b.a {
        if (iVar != null && aVar != null) {
            try {
                l n = iVar.n();
                if (n != null) {
                    long f = n.f();
                    if (n.a(aVar) && j < f) {
                        this.b.e(iVar);
                        return;
                    }
                }
            } catch (Exception unused) {
            }
            throw aVar;
        }
        throw new com.mbridge.msdk.foundation.same.net.b.a(4, null);
    }
}
