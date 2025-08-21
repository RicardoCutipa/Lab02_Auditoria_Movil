package io.intercom.android.sdk.helpcenter.sections;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import io.intercom.android.sdk.databinding.IntercomArticleListItemBinding;
import io.intercom.android.sdk.databinding.IntercomCollectionFullHelpCenterItemBinding;
import io.intercom.android.sdk.databinding.IntercomSectionListItemBinding;
import io.intercom.android.sdk.databinding.IntercomViewHelpCenterTeamHelpBinding;
import io.intercom.android.sdk.helpcenter.collections.ArticleSectionRow;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import o.cr3;
import o.nf1;
import o.tu2;
import o.vu0;
import o.vu2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\"B)\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001c\u001a\u00020\u00052\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019¢\u0006\u0004\b\u001c\u0010\u001dR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001eR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001fR\u001c\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, d2 = {"Lio/intercom/android/sdk/helpcenter/sections/CollectionContentAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lio/intercom/android/sdk/helpcenter/sections/ArticleSectionsViewHolder;", "Lkotlin/Function1;", "", "Lo/dd8;", "onArticleClick", "Lkotlin/Function0;", "onFullHelpCenterClick", "<init>", "(Lo/vu2;Lo/tu2;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lio/intercom/android/sdk/helpcenter/sections/ArticleSectionsViewHolder;", "holder", "position", "onBindViewHolder", "(Lio/intercom/android/sdk/helpcenter/sections/ArticleSectionsViewHolder;I)V", "getItemViewType", "(I)I", "getItemCount", "()I", "", "Lio/intercom/android/sdk/helpcenter/collections/ArticleSectionRow;", "collectionsList", "updateItems", "(Ljava/util/List;)V", "Lo/vu2;", "Lo/tu2;", "items", "Ljava/util/List;", "Companion", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1})
/* loaded from: classes5.dex */
public final class CollectionContentAdapter extends RecyclerView.Adapter {
    public static final int ARTICLE_TYPE = 1;
    @NotNull
    public static final Companion Companion = new Companion(null);
    public static final int FULL_HELP_CENTER_TYPE = 3;
    public static final int SECTION_TYPE = 2;
    public static final int SEND_MESSAGE_TYPE = 4;
    @NotNull
    private List<? extends ArticleSectionRow> items;
    @NotNull
    private final vu2 onArticleClick;
    @NotNull
    private final tu2 onFullHelpCenterClick;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lio/intercom/android/sdk/helpcenter/sections/CollectionContentAdapter$Companion;", "", "()V", "ARTICLE_TYPE", "", "FULL_HELP_CENTER_TYPE", "SECTION_TYPE", "SEND_MESSAGE_TYPE", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(nf1 nf1Var) {
            this();
        }
    }

    public CollectionContentAdapter(@NotNull vu2 vu2Var, @NotNull tu2 tu2Var) {
        cr3.f(vu2Var, "onArticleClick");
        cr3.f(tu2Var, "onFullHelpCenterClick");
        this.onArticleClick = vu2Var;
        this.onFullHelpCenterClick = tu2Var;
        this.items = vu0.j();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.items.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        ArticleSectionRow articleSectionRow = this.items.get(i);
        if (articleSectionRow instanceof ArticleSectionRow.SectionRow) {
            return 2;
        }
        if (articleSectionRow instanceof ArticleSectionRow.ArticleRow) {
            return 1;
        }
        if (articleSectionRow instanceof ArticleSectionRow.FullHelpCenterRow) {
            return 3;
        }
        if (articleSectionRow instanceof ArticleSectionRow.SendMessageRow) {
            return 4;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void updateItems(@NotNull List<? extends ArticleSectionRow> list) {
        cr3.f(list, "collectionsList");
        this.items = list;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull ArticleSectionsViewHolder articleSectionsViewHolder, int i) {
        cr3.f(articleSectionsViewHolder, "holder");
        articleSectionsViewHolder.bind(this.items.get(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public ArticleSectionsViewHolder onCreateViewHolder(@NotNull ViewGroup viewGroup, int i) {
        cr3.f(viewGroup, "parent");
        if (i == 1) {
            ConstraintLayout root = IntercomArticleListItemBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false).getRoot();
            cr3.e(root, "inflate(\n                    LayoutInflater.from(\n                        parent.context\n                    ),\n                    parent,\n                    false\n                ).root");
            return new ArticleViewHolder(root, this.onArticleClick);
        } else if (i == 2) {
            ConstraintLayout root2 = IntercomSectionListItemBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false).getRoot();
            cr3.e(root2, "inflate(\n                    LayoutInflater.from(\n                        parent.context\n                    ),\n                    parent,\n                    false\n                ).root");
            return new SectionViewHolder(root2);
        } else if (i != 3) {
            ConstraintLayout root3 = IntercomViewHelpCenterTeamHelpBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false).getRoot();
            cr3.e(root3, "inflate(\n                    LayoutInflater.from(parent.context),\n                    parent,\n                    false\n                ).root");
            return new SendMessageViewHolder(root3);
        } else {
            TextView root4 = IntercomCollectionFullHelpCenterItemBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false).getRoot();
            cr3.e(root4, "inflate(\n                    LayoutInflater.from(parent.context),\n                    parent,\n                    false\n                ).root");
            return new FullHelpCenterViewHolder(root4, this.onFullHelpCenterClick);
        }
    }
}
