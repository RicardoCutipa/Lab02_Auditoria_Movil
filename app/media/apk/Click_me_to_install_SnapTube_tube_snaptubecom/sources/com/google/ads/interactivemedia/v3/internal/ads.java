package com.google.ads.interactivemedia.v3.internal;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class ads extends AsyncTask<Void, Void, Void> {
    private final /* synthetic */ String a;
    private final /* synthetic */ aeb b;

    public ads(aeb aebVar, String str) {
        this.b = aebVar;
        this.a = str;
    }

    @Override // android.os.AsyncTask
    public final /* synthetic */ Void doInBackground(Void[] voidArr) {
        Context context;
        Context context2;
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(this.a));
        context = this.b.h;
        if (!(context instanceof Activity)) {
            intent.setFlags(268435456);
        }
        context2 = this.b.h;
        context2.startActivity(intent);
        return null;
    }
}
