package com.dayuwuxian.clean.ui.photo;

import kotlin.coroutines.Continuation;
import o.jo2;
/* loaded from: classes2.dex */
public final class PhotoResultFragment$subscribeViewModel$2$1 implements jo2 {
    public final /* synthetic */ PhotoResultFragment a;

    public PhotoResultFragment$subscribeViewModel$2$1(PhotoResultFragment photoResultFragment) {
        this.a = photoResultFragment;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(int r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.dayuwuxian.clean.ui.photo.PhotoResultFragment$subscribeViewModel$2$1$emit$1
            if (r0 == 0) goto L13
            r0 = r7
            com.dayuwuxian.clean.ui.photo.PhotoResultFragment$subscribeViewModel$2$1$emit$1 r0 = (com.dayuwuxian.clean.ui.photo.PhotoResultFragment$subscribeViewModel$2$1$emit$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.dayuwuxian.clean.ui.photo.PhotoResultFragment$subscribeViewModel$2$1$emit$1 r0 = new com.dayuwuxian.clean.ui.photo.PhotoResultFragment$subscribeViewModel$2$1$emit$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = o.dr3.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            int r6 = r0.I$0
            java.lang.Object r0 = r0.L$0
            com.dayuwuxian.clean.ui.photo.PhotoResultFragment r0 = (com.dayuwuxian.clean.ui.photo.PhotoResultFragment) r0
            kotlin.c.b(r7)
            goto L63
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            kotlin.c.b(r7)
            com.dayuwuxian.clean.ui.photo.PhotoResultFragment r7 = r5.a
            o.gs2 r7 = com.dayuwuxian.clean.ui.photo.PhotoResultFragment.X2(r7)
            android.widget.TextView r7 = r7.F
            java.lang.String r2 = o.r92.m(r6)
            r7.setText(r2)
            com.dayuwuxian.clean.ui.photo.PhotoResultFragment r7 = r5.a
            com.dayuwuxian.clean.viewmodel.PhotoHomeViewModel r2 = r7.f3()
            o.io2 r2 = r2.i0()
            r0.L$0 = r7
            r0.I$0 = r6
            r0.label = r3
            java.lang.Object r0 = o.mo2.v(r2, r0)
            if (r0 != r1) goto L60
            return r1
        L60:
            r4 = r0
            r0 = r7
            r7 = r4
        L63:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L6e
            if (r6 > 0) goto L6e
            goto L6f
        L6e:
            r3 = 0
        L6f:
            com.dayuwuxian.clean.ui.photo.PhotoResultFragment.c3(r0, r3)
            o.dd8 r6 = o.dd8.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dayuwuxian.clean.ui.photo.PhotoResultFragment$subscribeViewModel$2$1.a(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // o.jo2
    public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
        return a(((Number) obj).intValue(), continuation);
    }
}
