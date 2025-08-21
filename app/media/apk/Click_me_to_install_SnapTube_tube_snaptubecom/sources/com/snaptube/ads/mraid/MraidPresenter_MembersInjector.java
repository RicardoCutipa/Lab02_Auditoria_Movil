package com.snaptube.ads.mraid;

import com.snaptube.ads.mraid.download.IDownloadDelegate;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import o.a76;
import o.j83;
import o.o7;
import o.yp4;
import o.zc3;
@DaggerGenerated
@QualifierMetadata
/* loaded from: classes3.dex */
public final class MraidPresenter_MembersInjector implements yp4 {
    public final a76 a;
    public final a76 b;
    public final a76 c;
    public final a76 d;

    public MraidPresenter_MembersInjector(a76 a76Var, a76 a76Var2, a76 a76Var3, a76 a76Var4) {
        this.a = a76Var;
        this.b = a76Var2;
        this.c = a76Var3;
        this.d = a76Var4;
    }

    public static yp4 create(a76 a76Var, a76 a76Var2, a76 a76Var3, a76 a76Var4) {
        return new MraidPresenter_MembersInjector(a76Var, a76Var2, a76Var3, a76Var4);
    }

    @InjectedFieldSignature("com.snaptube.ads.mraid.MraidPresenter.adCache")
    public static void injectAdCache(MraidPresenter mraidPresenter, o7 o7Var) {
        mraidPresenter.adCache = o7Var;
    }

    @InjectedFieldSignature("com.snaptube.ads.mraid.MraidPresenter.adResourceService")
    public static void injectAdResourceService(MraidPresenter mraidPresenter, j83 j83Var) {
        mraidPresenter.adResourceService = j83Var;
    }

    @InjectedFieldSignature("com.snaptube.ads.mraid.MraidPresenter.downloadDelegate")
    public static void injectDownloadDelegate(MraidPresenter mraidPresenter, IDownloadDelegate iDownloadDelegate) {
        mraidPresenter.downloadDelegate = iDownloadDelegate;
    }

    @InjectedFieldSignature("com.snaptube.ads.mraid.MraidPresenter.nativeAdManager")
    public static void injectNativeAdManager(MraidPresenter mraidPresenter, zc3 zc3Var) {
        mraidPresenter.nativeAdManager = zc3Var;
    }

    public void injectMembers(MraidPresenter mraidPresenter) {
        injectNativeAdManager(mraidPresenter, (zc3) this.a.get());
        injectAdCache(mraidPresenter, (o7) this.b.get());
        injectAdResourceService(mraidPresenter, (j83) this.c.get());
        injectDownloadDelegate(mraidPresenter, (IDownloadDelegate) this.d.get());
    }
}
