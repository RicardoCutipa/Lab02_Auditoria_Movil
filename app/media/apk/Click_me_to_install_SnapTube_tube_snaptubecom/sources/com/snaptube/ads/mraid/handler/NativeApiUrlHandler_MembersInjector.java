package com.snaptube.ads.mraid.handler;

import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import o.a76;
import o.j83;
import o.qa;
import o.yp4;
@DaggerGenerated
@QualifierMetadata
/* loaded from: classes3.dex */
public final class NativeApiUrlHandler_MembersInjector implements yp4 {
    public final a76 a;
    public final a76 b;

    public NativeApiUrlHandler_MembersInjector(a76 a76Var, a76 a76Var2) {
        this.a = a76Var;
        this.b = a76Var2;
    }

    public static yp4 create(a76 a76Var, a76 a76Var2) {
        return new NativeApiUrlHandler_MembersInjector(a76Var, a76Var2);
    }

    @InjectedFieldSignature("com.snaptube.ads.mraid.handler.NativeApiUrlHandler.adPreloadSource")
    public static void injectAdPreloadSource(NativeApiUrlHandler nativeApiUrlHandler, j83 j83Var) {
        nativeApiUrlHandler.adPreloadSource = j83Var;
    }

    @InjectedFieldSignature("com.snaptube.ads.mraid.handler.NativeApiUrlHandler.networkProvider")
    public static void injectNetworkProvider(NativeApiUrlHandler nativeApiUrlHandler, qa qaVar) {
        nativeApiUrlHandler.networkProvider = qaVar;
    }

    public void injectMembers(NativeApiUrlHandler nativeApiUrlHandler) {
        injectNetworkProvider(nativeApiUrlHandler, (qa) this.a.get());
        injectAdPreloadSource(nativeApiUrlHandler, (j83) this.b.get());
    }
}
