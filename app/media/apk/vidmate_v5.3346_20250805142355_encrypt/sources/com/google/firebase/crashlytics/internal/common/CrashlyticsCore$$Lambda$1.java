package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbHandler;
/* loaded from: classes.dex */
final /* synthetic */ class CrashlyticsCore$$Lambda$1 implements BreadcrumbHandler {

    /* renamed from: a  reason: collision with root package name */
    public final CrashlyticsCore f617a;

    public CrashlyticsCore$$Lambda$1(CrashlyticsCore crashlyticsCore) {
        this.f617a = crashlyticsCore;
    }

    public static BreadcrumbHandler lambdaFactory$(CrashlyticsCore crashlyticsCore) {
        return new CrashlyticsCore$$Lambda$1(crashlyticsCore);
    }

    @Override // com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbHandler
    public void handleBreadcrumb(String str) {
        this.f617a.log(str);
    }
}
