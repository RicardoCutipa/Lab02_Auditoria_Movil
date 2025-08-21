package com.google.ads.interactivemedia.v3.internal;

import java.util.HashSet;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public final class an extends ai {
    public an(al alVar, HashSet<String> hashSet, JSONObject jSONObject, double d) {
        super(alVar, hashSet, jSONObject, d);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.aj, android.os.AsyncTask
    /* renamed from: a */
    public final void onPostExecute(String str) {
        j a = j.a();
        if (a != null) {
            for (e eVar : a.b()) {
                if (((ai) this).a.contains(eVar.f())) {
                    eVar.e().b(str, this.c);
                }
            }
        }
        super.onPostExecute(str);
    }

    @Override // android.os.AsyncTask
    public final /* synthetic */ String doInBackground(Object[] objArr) {
        return this.b.toString();
    }
}
