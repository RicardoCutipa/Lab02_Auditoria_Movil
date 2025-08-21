package io.intercom.android.sdk.helpcenter.sections;

import android.view.View;
import com.mbridge.msdk.MBridgeConstans;
import io.intercom.android.sdk.databinding.IntercomCollectionFullHelpCenterItemBinding;
import io.intercom.android.sdk.helpcenter.collections.ArticleSectionRow;
import io.intercom.android.sdk.helpcenter.sections.FullHelpCenterViewHolder;
import kotlin.Metadata;
import o.cr3;
import o.tu2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lio/intercom/android/sdk/helpcenter/sections/FullHelpCenterViewHolder;", "Lio/intercom/android/sdk/helpcenter/sections/ArticleSectionsViewHolder;", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lkotlin/Function0;", "Lo/dd8;", "onClick", "<init>", "(Landroid/view/View;Lo/tu2;)V", "Lio/intercom/android/sdk/helpcenter/collections/ArticleSectionRow;", "articleSectionRow", "bind", "(Lio/intercom/android/sdk/helpcenter/collections/ArticleSectionRow;)V", "Landroid/view/View;", "getView", "()Landroid/view/View;", "Lo/tu2;", "getOnClick", "()Lo/tu2;", "Lio/intercom/android/sdk/databinding/IntercomCollectionFullHelpCenterItemBinding;", "binding", "Lio/intercom/android/sdk/databinding/IntercomCollectionFullHelpCenterItemBinding;", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1})
/* loaded from: classes5.dex */
public final class FullHelpCenterViewHolder extends ArticleSectionsViewHolder {
    @NotNull
    private final IntercomCollectionFullHelpCenterItemBinding binding;
    @NotNull
    private final tu2 onClick;
    @NotNull
    private final View view;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullHelpCenterViewHolder(@NotNull View view, @NotNull tu2 tu2Var) {
        super(view);
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(tu2Var, "onClick");
        this.view = view;
        this.onClick = tu2Var;
        IntercomCollectionFullHelpCenterItemBinding bind = IntercomCollectionFullHelpCenterItemBinding.bind(view);
        cr3.e(bind, "bind(view)");
        this.binding = bind;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bind$lambda-0  reason: not valid java name */
    public static final void m497bind$lambda0(FullHelpCenterViewHolder fullHelpCenterViewHolder, View view) {
        cr3.f(fullHelpCenterViewHolder, "this$0");
        fullHelpCenterViewHolder.getOnClick().invoke();
    }

    @Override // io.intercom.android.sdk.helpcenter.sections.ArticleSectionsViewHolder
    public void bind(@NotNull ArticleSectionRow articleSectionRow) {
        cr3.f(articleSectionRow, "articleSectionRow");
        this.binding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: o.gu2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FullHelpCenterViewHolder.m497bind$lambda0(FullHelpCenterViewHolder.this, view);
            }
        });
    }

    @NotNull
    public final tu2 getOnClick() {
        return this.onClick;
    }

    @NotNull
    public final View getView() {
        return this.view;
    }
}
