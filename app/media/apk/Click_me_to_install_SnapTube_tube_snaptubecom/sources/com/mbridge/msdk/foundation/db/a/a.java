package com.mbridge.msdk.foundation.db.a;

import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.db.h;
import com.mbridge.msdk.foundation.db.m;
import com.mbridge.msdk.foundation.same.a.b;
import java.util.Collection;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public final class a {
    private b a;
    private m b;

    /* renamed from: com.mbridge.msdk.foundation.db.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static class C0292a {
        private static a a = new a();
    }

    private a() {
        this.a = new b(1000);
        try {
            m a = m.a(h.a(c.m().c()));
            this.b = a;
            a(a.a(), false);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public final void a(JSONObject jSONObject, final boolean z) {
        if (jSONObject != null) {
            Iterator<String> keys = jSONObject.keys();
            final b bVar = new b(100);
            while (keys.hasNext()) {
                String next = keys.next();
                JSONObject optJSONObject = jSONObject.optJSONObject(next);
                this.a.a(next, optJSONObject);
                bVar.a(next, optJSONObject);
            }
            com.mbridge.msdk.foundation.same.f.b.b().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.db.a.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (z && a.this.b != null) {
                        for (String str : bVar.a()) {
                            a.this.b.a(str, a.this.a.b(str));
                        }
                    }
                }
            });
        }
    }

    public final JSONArray b() {
        return new JSONArray((Collection) this.a.a());
    }

    public static a a() {
        return C0292a.a;
    }

    public final JSONObject a(String str) {
        m mVar;
        JSONObject b = this.a.b(str);
        if (b == null && (mVar = this.b) != null) {
            JSONObject a = mVar.a(str);
            if (a != null) {
                this.a.a(str, a);
            }
            return a;
        }
        return b;
    }
}
