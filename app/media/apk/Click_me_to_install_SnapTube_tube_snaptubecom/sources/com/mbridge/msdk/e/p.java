package com.mbridge.msdk.e;

import android.util.Log;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class p implements l {
    private final g a;

    public p(g gVar) {
        this.a = gVar;
    }

    @Override // com.mbridge.msdk.e.l
    public final void a(e eVar) {
        if (y.a(this.a)) {
            return;
        }
        this.a.a(eVar);
    }

    @Override // com.mbridge.msdk.e.l
    public final void b(e eVar) {
        if (y.a(this.a)) {
            return;
        }
        try {
            h i = eVar.i();
            if (y.b(i)) {
                eVar.a(i.a(eVar));
            }
            this.a.b(eVar);
        } catch (Exception e) {
            if (a.a) {
                Log.e("TrackManager", "process event error", e);
            }
        }
    }

    @Override // com.mbridge.msdk.e.l
    public final long[] a() {
        if (y.a(this.a)) {
            return new long[]{0, 0};
        }
        return this.a.a();
    }
}
