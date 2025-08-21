package com.dayuwuxian.clean.ui.photo;

import com.dayuwuxian.clean.viewmodel.PhotoScanViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import o.dd8;
import o.tu2;
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes2.dex */
public /* synthetic */ class ScreenShotFragment$initView$1$2 extends FunctionReferenceImpl implements tu2 {
    public ScreenShotFragment$initView$1$2(Object obj) {
        super(0, obj, PhotoScanViewModel.class, "undoDeleteItem", "undoDeleteItem()V", 0);
    }

    @Override // o.tu2
    public /* bridge */ /* synthetic */ Object invoke() {
        m32invoke();
        return dd8.a;
    }

    /* renamed from: invoke  reason: collision with other method in class */
    public final void m32invoke() {
        ((PhotoScanViewModel) this.receiver).Z0();
    }
}
