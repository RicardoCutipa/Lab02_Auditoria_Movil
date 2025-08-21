package com.snaptube.ads.feedback;

import dagger.internal.InjectedFieldSignature;
import o.ae;
import o.qa;
import o.yp4;
/* loaded from: classes3.dex */
public abstract class a implements yp4 {
    @InjectedFieldSignature("com.snaptube.ads.feedback.AdFeedbackDataManager.mAdNetworkProvider")
    public static void a(AdFeedbackDataManager adFeedbackDataManager, qa qaVar) {
        adFeedbackDataManager.b = qaVar;
    }

    @InjectedFieldSignature("com.snaptube.ads.feedback.AdFeedbackDataManager.mAdsDelegate")
    public static void b(AdFeedbackDataManager adFeedbackDataManager, ae aeVar) {
        adFeedbackDataManager.a = aeVar;
    }
}
