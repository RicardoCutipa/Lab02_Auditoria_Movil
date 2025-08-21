package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import android.net.Uri;
import android.os.AsyncTask;
import com.google.ads.interactivemedia.v3.api.AdDisplayContainer;
import com.google.ads.interactivemedia.v3.api.AdsRequest;
import com.google.ads.interactivemedia.v3.api.ImaSdkSettings;
import com.google.ads.interactivemedia.v3.impl.data.TestingConfiguration;
/* loaded from: classes2.dex */
final class aci extends AsyncTask<String, Void, String> {
    private final AdsRequest a;
    private final String b;
    private final /* synthetic */ ach c;

    public aci(ach achVar, AdsRequest adsRequest, String str) {
        this.c = achVar;
        this.a = adsRequest;
        this.b = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // android.os.AsyncTask
    /* renamed from: a */
    public final String doInBackground(String... strArr) {
        Object obj;
        afm afmVar;
        Context context;
        afm afmVar2;
        afm afmVar3;
        Context context2;
        Context context3;
        String str = strArr[0];
        obj = this.c.j;
        synchronized (obj) {
            try {
                afmVar = this.c.i;
                if (afmVar == null) {
                    ach achVar = this.c;
                    context3 = this.c.c;
                    achVar.i = new afm(afl.a("a.3.11.3", context3));
                }
                if (str != null) {
                    Uri parse = Uri.parse(str);
                    afmVar2 = this.c.i;
                    if (afmVar2.a(parse)) {
                        try {
                            afmVar3 = this.c.i;
                            context2 = this.c.c;
                            str = afmVar3.a(parse, context2).toString();
                        } catch (afn unused) {
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ach achVar2 = this.c;
        context = achVar2.c;
        achVar2.k = new aet(context);
        return str;
    }

    @Override // android.os.AsyncTask
    public final /* synthetic */ void onPostExecute(String str) {
        String c;
        String d;
        ImaSdkSettings imaSdkSettings;
        acj e;
        Context context;
        TestingConfiguration testingConfiguration;
        aet aetVar;
        AdDisplayContainer a;
        aeb aebVar;
        this.a.setAdTagUrl(str);
        AdsRequest adsRequest = this.a;
        c = this.c.c();
        d = this.c.d();
        imaSdkSettings = this.c.l;
        e = this.c.e();
        context = this.c.c;
        testingConfiguration = this.c.m;
        boolean a2 = aes.a(context, testingConfiguration);
        aetVar = this.c.k;
        a = this.c.a(this.a);
        ado adoVar = new ado(adq.adsLoader, adr.requestAds, this.b, com.google.ads.interactivemedia.v3.impl.data.y.create(adsRequest, c, d, imaSdkSettings, e, a2, aetVar, a));
        aebVar = this.c.b;
        aebVar.b(adoVar);
    }
}
