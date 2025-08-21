package com.dayuwuxian.clean.ui.main;

import android.view.View;
import android.widget.AdapterView;
import com.dayuwuxian.clean.R$id;
import com.dayuwuxian.clean.ui.menu.CleanMenuActionProvider;
import com.dayuwuxian.clean.util.AppUtil;
import com.wandoujia.base.R$string;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import o.cr3;
import o.dd8;
import o.lq4;
import o.vu2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/view/View;", "it", "Lo/dd8;", "invoke", "(Landroid/view/View;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
/* loaded from: classes2.dex */
public final class BaseCleanHomeFragmentDelegate$handleToolbarMenu$1 extends Lambda implements vu2 {
    final /* synthetic */ CleanMenuActionProvider $cleanMenuActionProvider;
    final /* synthetic */ BaseCleanHomeFragmentDelegate this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseCleanHomeFragmentDelegate$handleToolbarMenu$1(BaseCleanHomeFragmentDelegate baseCleanHomeFragmentDelegate, CleanMenuActionProvider cleanMenuActionProvider) {
        super(1);
        this.this$0 = baseCleanHomeFragmentDelegate;
        this.$cleanMenuActionProvider = cleanMenuActionProvider;
    }

    public static final void b(List list, CleanMenuActionProvider cleanMenuActionProvider, AdapterView adapterView, View view, int i, long j) {
        cr3.f(list, "$subMenuList");
        cr3.f(cleanMenuActionProvider, "$cleanMenuActionProvider");
        if (AppUtil.L(R$string.tools_bar_tittle).equals(((lq4) list.get(i)).e())) {
            cleanMenuActionProvider.d();
        }
    }

    @Override // o.vu2
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((View) obj);
        return dd8.a;
    }

    public final void invoke(@NotNull View view) {
        final List F;
        cr3.f(view, "it");
        F = this.this$0.F(this.$cleanMenuActionProvider.b());
        View findViewById = this.this$0.A().requireActivity().findViewById(R$id.iv_clean_menu);
        final CleanMenuActionProvider cleanMenuActionProvider = this.$cleanMenuActionProvider;
        AppUtil.k0(findViewById, F, new AdapterView.OnItemClickListener() { // from class: com.dayuwuxian.clean.ui.main.a
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view2, int i, long j) {
                BaseCleanHomeFragmentDelegate$handleToolbarMenu$1.b(F, cleanMenuActionProvider, adapterView, view2, i, j);
            }
        });
    }
}
