package com.google.firebase.crashlytics.internal.common;

import java.io.FilenameFilter;
import java.util.concurrent.CountDownLatch;
import s1.a;
import s1.h;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final /* synthetic */ class Utils$$Lambda$1 implements a {

    /* renamed from: a  reason: collision with root package name */
    public final CountDownLatch f674a;

    public Utils$$Lambda$1(CountDownLatch countDownLatch) {
        this.f674a = countDownLatch;
    }

    public static a lambdaFactory$(CountDownLatch countDownLatch) {
        return new Utils$$Lambda$1(countDownLatch);
    }

    @Override // s1.a
    public Object then(h hVar) {
        CountDownLatch countDownLatch = this.f674a;
        FilenameFilter filenameFilter = Utils.f672a;
        countDownLatch.countDown();
        return null;
    }
}
