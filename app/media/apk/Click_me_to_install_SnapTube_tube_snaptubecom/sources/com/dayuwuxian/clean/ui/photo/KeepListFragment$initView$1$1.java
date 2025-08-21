package com.dayuwuxian.clean.ui.photo;

import com.dayuwuxian.clean.viewmodel.PhotoScanViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import o.dd8;
import o.tu2;
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes2.dex */
public /* synthetic */ class KeepListFragment$initView$1$1 extends FunctionReferenceImpl implements tu2 {
    public KeepListFragment$initView$1$1(Object obj) {
        super(0, obj, PhotoScanViewModel.class, "deleteKeepPhotos", "deleteKeepPhotos()V", 0);
    }

    @Override // o.tu2
    public /* bridge */ /* synthetic */ Object invoke() {
        m24invoke();
        return dd8.a;
    }

    /* renamed from: invoke  reason: collision with other method in class */
    public final void m24invoke() {
        ((PhotoScanViewModel) this.receiver).r0();
    }
}
