package com.dayuwuxian.clean.ui.main;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.dayuwuxian.clean.R$id;
import com.dayuwuxian.clean.R$layout;
import com.dayuwuxian.clean.ui.main.CleanerUpgradeActionProvider;
import com.snaptube.player_guide.PlayerGuideAdPos;
import kotlin.Metadata;
import o.cr3;
import o.n4;
import o.wp0;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/dayuwuxian/clean/ui/main/CleanerUpgradeActionProvider;", "Lo/n4;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/view/View;", "onCreateActionView", "()Landroid/view/View;", "clean_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes2.dex */
public final class CleanerUpgradeActionProvider extends n4 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CleanerUpgradeActionProvider(@NotNull Context context) {
        super(context);
        cr3.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateActionView$lambda$0(CleanerUpgradeActionProvider cleanerUpgradeActionProvider, View view) {
        cr3.f(cleanerUpgradeActionProvider, "this$0");
        if (cleanerUpgradeActionProvider.getContext() instanceof wp0) {
            Context context = cleanerUpgradeActionProvider.getContext();
            cr3.d(context, "null cannot be cast to non-null type com.dayuwuxian.clean.callback.CleanCallback");
            ((wp0) context).R(PlayerGuideAdPos.ClEANER_UPGRADE_CLEAN_HOME_MENU);
        }
    }

    @Override // o.n4
    @NotNull
    public View onCreateActionView() {
        View inflate = LayoutInflater.from(getContext()).inflate(R$layout.cleaner_upgrade_menu, (ViewGroup) null);
        inflate.findViewById(R$id.ll_upgrade).setOnClickListener(new View.OnClickListener() { // from class: o.us0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CleanerUpgradeActionProvider.onCreateActionView$lambda$0(CleanerUpgradeActionProvider.this, view);
            }
        });
        cr3.e(inflate, "actionView");
        return inflate;
    }
}
