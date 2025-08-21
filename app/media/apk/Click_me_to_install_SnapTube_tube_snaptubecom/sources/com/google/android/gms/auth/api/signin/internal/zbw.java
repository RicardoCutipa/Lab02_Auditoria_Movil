package com.google.android.gms.auth.api.signin.internal;

import android.os.Bundle;
import com.google.android.gms.common.api.GoogleApiClient;
import o.g54;
import o.i54;
/* loaded from: classes2.dex */
final class zbw implements i54.a {
    final /* synthetic */ SignInHubActivity zba;

    public /* synthetic */ zbw(SignInHubActivity signInHubActivity, zbv zbvVar) {
        this.zba = signInHubActivity;
    }

    @Override // o.i54.a
    public final g54 onCreateLoader(int i, Bundle bundle) {
        return new zbc(this.zba, GoogleApiClient.getAllClients());
    }

    @Override // o.i54.a
    public final /* bridge */ /* synthetic */ void onLoadFinished(g54 g54Var, Object obj) {
        Void r3 = (Void) obj;
        SignInHubActivity signInHubActivity = this.zba;
        signInHubActivity.setResult(SignInHubActivity.zba(signInHubActivity), SignInHubActivity.zbb(signInHubActivity));
        this.zba.finish();
    }

    @Override // o.i54.a
    public final void onLoaderReset(g54 g54Var) {
    }
}
