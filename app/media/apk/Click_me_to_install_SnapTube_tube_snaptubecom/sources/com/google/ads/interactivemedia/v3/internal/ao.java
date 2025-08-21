package com.google.ads.interactivemedia.v3.internal;

import android.text.TextUtils;
import java.util.HashSet;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public final class ao extends ai {
    public ao(al alVar, HashSet<String> hashSet, JSONObject jSONObject, double d) {
        super(alVar, hashSet, jSONObject, d);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.aj, android.os.AsyncTask
    /* renamed from: a */
    public final void onPostExecute(String str) {
        j a;
        if (!TextUtils.isEmpty(str) && (a = j.a()) != null) {
            for (e eVar : a.b()) {
                if (((ai) this).a.contains(eVar.f())) {
                    eVar.e().a(str, this.c);
                }
            }
        }
        super.onPostExecute(str);
    }

    @Override // android.os.AsyncTask
    public final /* synthetic */ String doInBackground(Object[] objArr) {
        if (z.b(this.b, this.d.a())) {
            return null;
        }
        this.d.a(this.b);
        return this.b.toString();
    }
}
