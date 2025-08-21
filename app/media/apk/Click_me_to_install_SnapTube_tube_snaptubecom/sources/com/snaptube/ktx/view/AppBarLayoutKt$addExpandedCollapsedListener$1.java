package com.snaptube.ktx.view;

import android.view.View;
import com.google.android.material.appbar.AppBarLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import o.cr3;
import o.dd8;
import o.vu2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/view/View;", "it", "Lo/dd8;", "invoke", "(Landroid/view/View;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
/* loaded from: classes3.dex */
final class AppBarLayoutKt$addExpandedCollapsedListener$1 extends Lambda implements vu2 {
    final /* synthetic */ AppBarLayout.d $offsetChangedListener;
    final /* synthetic */ AppBarLayout $this_addExpandedCollapsedListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppBarLayoutKt$addExpandedCollapsedListener$1(AppBarLayout appBarLayout, AppBarLayout.d dVar) {
        super(1);
        this.$this_addExpandedCollapsedListener = appBarLayout;
        this.$offsetChangedListener = dVar;
    }

    @Override // o.vu2
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((View) obj);
        return dd8.a;
    }

    public final void invoke(@NotNull View view) {
        cr3.f(view, "it");
        this.$this_addExpandedCollapsedListener.p(this.$offsetChangedListener);
    }
}
