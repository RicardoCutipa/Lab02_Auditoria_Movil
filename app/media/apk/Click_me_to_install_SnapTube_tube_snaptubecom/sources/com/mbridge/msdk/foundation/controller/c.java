package com.mbridge.msdk.foundation.controller;

import com.mbridge.msdk.foundation.controller.a;
/* loaded from: classes3.dex */
public class c extends a {
    private static volatile c f;

    private c() {
    }

    public static c m() {
        if (f == null) {
            synchronized (c.class) {
                try {
                    if (f == null) {
                        f = new c();
                    }
                } finally {
                }
            }
        }
        return f;
    }

    @Override // com.mbridge.msdk.foundation.controller.a
    public final void a(a.InterfaceC0290a interfaceC0290a) {
    }
}
