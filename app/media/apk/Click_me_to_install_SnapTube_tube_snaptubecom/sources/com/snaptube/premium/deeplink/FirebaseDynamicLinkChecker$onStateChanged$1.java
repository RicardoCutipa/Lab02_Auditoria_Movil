package com.snaptube.premium.deeplink;

import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import o.dd8;
import o.vn5;
import o.vu2;
import org.jetbrains.annotations.Nullable;
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class FirebaseDynamicLinkChecker$onStateChanged$1 extends FunctionReferenceImpl implements vu2 {
    public FirebaseDynamicLinkChecker$onStateChanged$1(Object obj) {
        super(1, obj, FirebaseDynamicLinkChecker.class, "onFetchDynamicLinkSuccess", "onFetchDynamicLinkSuccess(Lcom/google/firebase/dynamiclinks/PendingDynamicLinkData;)V", 0);
    }

    @Override // o.vu2
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((vn5) obj);
        return dd8.a;
    }

    public final void invoke(@Nullable vn5 vn5Var) {
        ((FirebaseDynamicLinkChecker) this.receiver).n(vn5Var);
    }
}
