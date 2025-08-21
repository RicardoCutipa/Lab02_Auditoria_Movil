package com.snaptube.premium.vault.ui;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import o.c6;
import o.cr3;
import o.dd8;
import o.tu2;
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lo/dd8;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class ImagePreviewActivity$onDeleteImage$1 extends Lambda implements tu2 {
    final /* synthetic */ String $path;
    final /* synthetic */ ImagePreviewActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagePreviewActivity$onDeleteImage$1(ImagePreviewActivity imagePreviewActivity, String str) {
        super(0);
        this.this$0 = imagePreviewActivity;
        this.$path = str;
    }

    public static final void b(ImagePreviewActivity imagePreviewActivity, String str) {
        cr3.f(imagePreviewActivity, "this$0");
        cr3.f(str, "$path");
        b bVar = imagePreviewActivity.k;
        if (bVar == null) {
            cr3.w("mAdapter");
            bVar = null;
        }
        bVar.D(str);
    }

    @Override // o.tu2
    public /* bridge */ /* synthetic */ Object invoke() {
        m200invoke();
        return dd8.a;
    }

    /* renamed from: invoke  reason: collision with other method in class */
    public final void m200invoke() {
        c6 c6Var;
        c6Var = this.this$0.j;
        if (c6Var == null) {
            cr3.w("mBinding");
            c6Var = null;
        }
        ConstraintLayout b = c6Var.b();
        final ImagePreviewActivity imagePreviewActivity = this.this$0;
        final String str = this.$path;
        b.post(new Runnable() { // from class: com.snaptube.premium.vault.ui.a
            @Override // java.lang.Runnable
            public final void run() {
                ImagePreviewActivity$onDeleteImage$1.b(ImagePreviewActivity.this, str);
            }
        });
    }
}
