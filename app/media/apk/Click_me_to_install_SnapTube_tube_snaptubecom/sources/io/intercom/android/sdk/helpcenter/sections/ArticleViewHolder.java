package io.intercom.android.sdk.helpcenter.sections;

import android.view.View;
import android.widget.TextView;
import com.mbridge.msdk.MBridgeConstans;
import io.intercom.android.sdk.databinding.IntercomArticleListItemBinding;
import io.intercom.android.sdk.helpcenter.collections.ArticleSectionRow;
import io.intercom.android.sdk.helpcenter.sections.ArticleViewHolder;
import io.intercom.android.sdk.helpcenter.utils.RtlUtilKt;
import kotlin.Metadata;
import o.cr3;
import o.vu2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lio/intercom/android/sdk/helpcenter/sections/ArticleViewHolder;", "Lio/intercom/android/sdk/helpcenter/sections/ArticleSectionsViewHolder;", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lkotlin/Function1;", "", "Lo/dd8;", "onClick", "<init>", "(Landroid/view/View;Lo/vu2;)V", "Lio/intercom/android/sdk/helpcenter/collections/ArticleSectionRow;", "articleSectionRow", "bind", "(Lio/intercom/android/sdk/helpcenter/collections/ArticleSectionRow;)V", "Landroid/view/View;", "getView", "()Landroid/view/View;", "Lo/vu2;", "getOnClick", "()Lo/vu2;", "Lio/intercom/android/sdk/databinding/IntercomArticleListItemBinding;", "binding", "Lio/intercom/android/sdk/databinding/IntercomArticleListItemBinding;", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1})
/* loaded from: classes5.dex */
public final class ArticleViewHolder extends ArticleSectionsViewHolder {
    @NotNull
    private final IntercomArticleListItemBinding binding;
    @NotNull
    private final vu2 onClick;
    @NotNull
    private final View view;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArticleViewHolder(@NotNull View view, @NotNull vu2 vu2Var) {
        super(view);
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(vu2Var, "onClick");
        this.view = view;
        this.onClick = vu2Var;
        IntercomArticleListItemBinding bind = IntercomArticleListItemBinding.bind(view);
        cr3.e(bind, "bind(view)");
        this.binding = bind;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bind$lambda-1$lambda-0  reason: not valid java name */
    public static final void m496bind$lambda1$lambda0(ArticleViewHolder articleViewHolder, ArticleSectionRow.ArticleRow articleRow, View view) {
        cr3.f(articleViewHolder, "this$0");
        cr3.f(articleRow, "$this_with");
        articleViewHolder.getOnClick().invoke(articleRow.getId());
    }

    @Override // io.intercom.android.sdk.helpcenter.sections.ArticleSectionsViewHolder
    public void bind(@NotNull ArticleSectionRow articleSectionRow) {
        cr3.f(articleSectionRow, "articleSectionRow");
        final ArticleSectionRow.ArticleRow articleRow = (ArticleSectionRow.ArticleRow) articleSectionRow;
        TextView textView = this.binding.intercomArticleTitle;
        cr3.e(textView, "binding.intercomArticleTitle");
        RtlUtilKt.setMaxWidthToScreen(textView);
        this.binding.intercomArticleTitle.setText(articleRow.getTitle());
        this.binding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: o.gu
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ArticleViewHolder.m496bind$lambda1$lambda0(ArticleViewHolder.this, articleRow, view);
            }
        });
    }

    @NotNull
    public final vu2 getOnClick() {
        return this.onClick;
    }

    @NotNull
    public final View getView() {
        return this.view;
    }
}
