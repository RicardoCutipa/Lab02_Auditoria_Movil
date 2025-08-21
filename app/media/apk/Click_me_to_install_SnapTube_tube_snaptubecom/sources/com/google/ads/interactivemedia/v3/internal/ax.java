package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import android.os.Looper;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public class ax {
    private static sh a;
    private final d b;
    private final d c;
    private final boolean d;

    private ax(d dVar, d dVar2, boolean z) {
        this.b = dVar;
        if (dVar2 == null) {
            this.c = d.NONE;
        } else {
            this.c = dVar2;
        }
        this.d = z;
    }

    public static cn a(Context context, cl clVar, rz rzVar) {
        bw bwVar = new bw();
        Looper a2 = vf.a();
        return new cn(context, clVar, rzVar, bwVar, null, a(context), new cv(), a2);
    }

    private static synchronized sh a(Context context) {
        sh shVar;
        synchronized (ax.class) {
            try {
                if (a == null) {
                    a = new st(context).a();
                }
                shVar = a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return shVar;
    }

    public static ax a(d dVar, d dVar2, boolean z) {
        ho.a(dVar, "Impression owner is null");
        ho.a(dVar);
        return new ax(dVar, dVar2, z);
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        z.a(jSONObject, "impressionOwner", this.b);
        z.a(jSONObject, "videoEventsOwner", this.c);
        z.a(jSONObject, "isolateVerificationScripts", Boolean.valueOf(this.d));
        return jSONObject;
    }
}
