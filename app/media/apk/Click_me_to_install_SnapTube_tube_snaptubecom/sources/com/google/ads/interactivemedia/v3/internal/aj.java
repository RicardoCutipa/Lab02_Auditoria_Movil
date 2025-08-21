package com.google.ads.interactivemedia.v3.internal;

import android.os.AsyncTask;
/* loaded from: classes2.dex */
public abstract class aj extends AsyncTask<Object, Void, String> {
    private ak a;
    protected final al d;

    public aj(al alVar) {
        this.d = alVar;
    }

    public final void a(ak akVar) {
        this.a = akVar;
    }

    @Override // android.os.AsyncTask
    /* renamed from: a */
    public void onPostExecute(String str) {
        ak akVar = this.a;
        if (akVar != null) {
            akVar.a();
        }
    }
}
