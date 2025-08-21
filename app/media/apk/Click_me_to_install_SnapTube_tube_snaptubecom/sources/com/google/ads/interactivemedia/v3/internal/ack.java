package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import android.os.AsyncTask;
import com.google.ads.interactivemedia.v3.api.ImaSdkSettings;
import com.google.ads.interactivemedia.v3.api.StreamDisplayContainer;
import com.google.ads.interactivemedia.v3.api.StreamRequest;
import com.google.ads.interactivemedia.v3.impl.data.TestingConfiguration;
/* loaded from: classes2.dex */
final class ack extends AsyncTask<Void, Void, String> {
    private final StreamRequest a;
    private final String b;
    private final /* synthetic */ ach c;

    public ack(ach achVar, StreamRequest streamRequest, String str) {
        this.c = achVar;
        this.a = streamRequest;
        this.b = str;
    }

    private final String a() {
        Object obj;
        afm afmVar;
        afm afmVar2;
        Context context;
        String a;
        Context context2;
        Context context3;
        obj = this.c.j;
        synchronized (obj) {
            try {
                afmVar = this.c.i;
                if (afmVar == null) {
                    ach achVar = this.c;
                    context3 = this.c.c;
                    achVar.i = new afm(afl.a("a.3.11.3", context3));
                }
                afmVar2 = this.c.i;
                afi a2 = afmVar2.a();
                context = this.c.c;
                a = a2.a(context);
            } catch (Throwable th) {
                throw th;
            }
        }
        ach achVar2 = this.c;
        context2 = achVar2.c;
        achVar2.k = new aet(context2);
        return a;
    }

    @Override // android.os.AsyncTask
    public final /* synthetic */ String doInBackground(Void[] voidArr) {
        return a();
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
        StreamDisplayContainer a;
        aeb aebVar;
        String str2 = str;
        StreamRequest streamRequest = this.a;
        c = this.c.c();
        d = this.c.d();
        imaSdkSettings = this.c.l;
        e = this.c.e();
        context = this.c.c;
        testingConfiguration = this.c.m;
        boolean a2 = aes.a(context, testingConfiguration);
        aetVar = this.c.k;
        a = this.c.a(this.a);
        ado adoVar = new ado(adq.adsLoader, adr.requestStream, this.b, com.google.ads.interactivemedia.v3.impl.data.y.createFromStreamRequest(streamRequest, c, d, imaSdkSettings, e, a2, str2, aetVar, a));
        aebVar = this.c.b;
        aebVar.b(adoVar);
    }
}
