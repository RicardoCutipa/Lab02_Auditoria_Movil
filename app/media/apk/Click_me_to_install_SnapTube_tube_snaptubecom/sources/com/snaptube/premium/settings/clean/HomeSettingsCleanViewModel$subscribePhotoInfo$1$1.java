package com.snaptube.premium.settings.clean;

import o.jo2;
/* loaded from: classes4.dex */
public final class HomeSettingsCleanViewModel$subscribePhotoInfo$1$1 implements jo2 {
    public final /* synthetic */ HomeSettingsCleanViewModel a;

    public HomeSettingsCleanViewModel$subscribePhotoInfo$1$1(HomeSettingsCleanViewModel homeSettingsCleanViewModel) {
        this.a = homeSettingsCleanViewModel;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007f  */
    @Override // o.jo2
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.util.List r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.snaptube.premium.settings.clean.HomeSettingsCleanViewModel$subscribePhotoInfo$1$1$emit$1
            if (r0 == 0) goto L13
            r0 = r9
            com.snaptube.premium.settings.clean.HomeSettingsCleanViewModel$subscribePhotoInfo$1$1$emit$1 r0 = (com.snaptube.premium.settings.clean.HomeSettingsCleanViewModel$subscribePhotoInfo$1$1$emit$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.snaptube.premium.settings.clean.HomeSettingsCleanViewModel$subscribePhotoInfo$1$1$emit$1 r0 = new com.snaptube.premium.settings.clean.HomeSettingsCleanViewModel$subscribePhotoInfo$1$1$emit$1
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = o.dr3.f()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L4c
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r8 = r0.L$0
            o.iz4 r8 = (o.iz4) r8
            kotlin.c.b(r9)     // Catch: java.lang.Throwable -> L31
            goto L80
        L31:
            r9 = move-exception
            goto L8c
        L33:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3b:
            java.lang.Object r8 = r0.L$2
            com.snaptube.premium.settings.clean.HomeSettingsCleanViewModel r8 = (com.snaptube.premium.settings.clean.HomeSettingsCleanViewModel) r8
            java.lang.Object r2 = r0.L$1
            o.iz4 r2 = (o.iz4) r2
            java.lang.Object r4 = r0.L$0
            java.util.List r4 = (java.util.List) r4
            kotlin.c.b(r9)
            r9 = r2
            goto L70
        L4c:
            kotlin.c.b(r9)
            com.dayuwuxian.clean.photo.scan.PhotoScanManager r9 = com.dayuwuxian.clean.photo.scan.PhotoScanManager.a
            boolean r9 = r9.o()
            if (r9 == 0) goto L90
            com.snaptube.premium.settings.clean.HomeSettingsCleanViewModel r9 = r7.a
            o.iz4 r9 = com.snaptube.premium.settings.clean.HomeSettingsCleanViewModel.b0(r9)
            com.snaptube.premium.settings.clean.HomeSettingsCleanViewModel r2 = r7.a
            r0.L$0 = r8
            r0.L$1 = r9
            r0.L$2 = r2
            r0.label = r4
            java.lang.Object r4 = r9.a(r5, r0)
            if (r4 != r1) goto L6e
            return r1
        L6e:
            r4 = r8
            r8 = r2
        L70:
            r0.L$0 = r9     // Catch: java.lang.Throwable -> L88
            r0.L$1 = r5     // Catch: java.lang.Throwable -> L88
            r0.L$2 = r5     // Catch: java.lang.Throwable -> L88
            r0.label = r3     // Catch: java.lang.Throwable -> L88
            java.lang.Object r8 = com.snaptube.premium.settings.clean.HomeSettingsCleanViewModel.k0(r8, r4, r0)     // Catch: java.lang.Throwable -> L88
            if (r8 != r1) goto L7f
            return r1
        L7f:
            r8 = r9
        L80:
            o.dd8 r9 = o.dd8.a     // Catch: java.lang.Throwable -> L31
            r8.b(r5)
            o.dd8 r8 = o.dd8.a
            return r8
        L88:
            r8 = move-exception
            r6 = r9
            r9 = r8
            r8 = r6
        L8c:
            r8.b(r5)
            throw r9
        L90:
            o.dd8 r8 = o.dd8.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.settings.clean.HomeSettingsCleanViewModel$subscribePhotoInfo$1$1.emit(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
