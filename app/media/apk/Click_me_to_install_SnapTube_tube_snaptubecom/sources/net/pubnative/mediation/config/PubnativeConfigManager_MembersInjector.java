package net.pubnative.mediation.config;

import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import net.pubnative.mediation.dragger.PubnativeMediationDelegate;
import o.a76;
import o.yp4;
@DaggerGenerated
@QualifierMetadata
/* loaded from: classes5.dex */
public final class PubnativeConfigManager_MembersInjector implements yp4 {
    private final a76 pubnativeMediationDelegateProvider;

    public PubnativeConfigManager_MembersInjector(a76 a76Var) {
        this.pubnativeMediationDelegateProvider = a76Var;
    }

    public static yp4 create(a76 a76Var) {
        return new PubnativeConfigManager_MembersInjector(a76Var);
    }

    @InjectedFieldSignature("net.pubnative.mediation.config.PubnativeConfigManager.pubnativeMediationDelegate")
    public static void injectPubnativeMediationDelegate(PubnativeConfigManager pubnativeConfigManager, PubnativeMediationDelegate pubnativeMediationDelegate) {
        pubnativeConfigManager.pubnativeMediationDelegate = pubnativeMediationDelegate;
    }

    public void injectMembers(PubnativeConfigManager pubnativeConfigManager) {
        injectPubnativeMediationDelegate(pubnativeConfigManager, (PubnativeMediationDelegate) this.pubnativeMediationDelegateProvider.get());
    }
}
