package com.mbridge.msdk.foundation.same.net;

import android.content.Context;
/* loaded from: classes3.dex */
public final class n {
    private static n a;
    private j b;
    private com.mbridge.msdk.foundation.same.net.e.b c;
    private j d;

    private n() {
    }

    public static void a(i iVar) {
        b().a(iVar);
    }

    private static j b() {
        n nVar = a;
        if (nVar != null) {
            j jVar = nVar.d;
            if (jVar != null) {
                return jVar;
            }
            nVar.d = new j(com.mbridge.msdk.foundation.controller.c.m().c());
            return a.d;
        }
        n nVar2 = new n();
        a = nVar2;
        if (nVar2.d == null) {
            nVar2.d = new j(com.mbridge.msdk.foundation.controller.c.m().c());
        }
        return a.d;
    }

    public static com.mbridge.msdk.foundation.same.net.e.b a() {
        n nVar = a;
        if (nVar != null) {
            com.mbridge.msdk.foundation.same.net.e.b bVar = nVar.c;
            if (bVar != null) {
                return bVar;
            }
            nVar.c = new com.mbridge.msdk.foundation.same.net.e.b(b(), 3);
            return a.c;
        }
        n nVar2 = new n();
        a = nVar2;
        if (nVar2.c == null) {
            nVar2.c = new com.mbridge.msdk.foundation.same.net.e.b(b(), 3);
        }
        return a.c;
    }

    public static void b(i iVar) {
        n nVar = a;
        if (nVar != null) {
            if (nVar.b == null) {
                nVar.b = new j(com.mbridge.msdk.foundation.controller.c.m().c(), null);
            }
        } else {
            n nVar2 = new n();
            a = nVar2;
            if (nVar2.b == null) {
                nVar2.b = new j(com.mbridge.msdk.foundation.controller.c.m().c(), null);
            }
        }
        a.b.a(iVar);
    }

    public static void a(Context context) {
        if (a == null) {
            n nVar = new n();
            a = nVar;
            nVar.d = new j(context.getApplicationContext());
            a.c = new com.mbridge.msdk.foundation.same.net.e.b(b(), 3);
        }
    }
}
