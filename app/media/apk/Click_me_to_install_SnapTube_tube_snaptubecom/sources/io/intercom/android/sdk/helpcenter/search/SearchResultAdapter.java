package io.intercom.android.sdk.helpcenter.search;

import android.content.Context;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.databinding.IntercomArticleSearchResultItemBinding;
import io.intercom.android.sdk.databinding.IntercomViewHelpCenterTeamHelpBinding;
import io.intercom.android.sdk.helpcenter.component.TeammateHelpKt;
import io.intercom.android.sdk.helpcenter.search.ArticleSearchResultRow;
import io.intercom.android.sdk.helpcenter.search.SearchResultAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import o.cr3;
import o.f63;
import o.nf1;
import o.vu2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010!\n\u0002\b\u0007\b\u0000\u0018\u0000 *2\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0004*+,-B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0012\u001a\u00020\u00052\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0005¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u001a\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010 \u001a\u00020\u00052\n\u0010\u001e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u0018H\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\"\u0010#R#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0006¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00100'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006."}, d2 = {"Lio/intercom/android/sdk/helpcenter/search/SearchResultAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lio/intercom/android/sdk/helpcenter/search/SearchResultAdapter$SearchResultBaseViewHolder;", "Lkotlin/Function1;", "", "Lo/dd8;", "onClick", "<init>", "(Lo/vu2;)V", "rawText", "Landroid/content/Context;", "context", "Landroid/text/Spanned;", "highlightedText", "(Ljava/lang/String;Landroid/content/Context;)Landroid/text/Spanned;", "", "Lio/intercom/android/sdk/helpcenter/search/ArticleSearchResultRow;", "results", "updateResults", "(Ljava/util/List;)V", "clearData", "()V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lio/intercom/android/sdk/helpcenter/search/SearchResultAdapter$SearchResultBaseViewHolder;", "getItemCount", "()I", "holder", "position", "onBindViewHolder", "(Lio/intercom/android/sdk/helpcenter/search/SearchResultAdapter$SearchResultBaseViewHolder;I)V", "getItemViewType", "(I)I", "Lo/vu2;", "getOnClick", "()Lo/vu2;", "", "searchResults", "Ljava/util/List;", "Companion", "SearchResultBaseViewHolder", "SearchResultViewHolder", "TeammateHelpViewHolder", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1})
/* loaded from: classes5.dex */
public final class SearchResultAdapter extends RecyclerView.Adapter {
    @NotNull
    public static final Companion Companion = new Companion(null);
    public static final int SEARCH_RESULT = 1;
    public static final int TEAMMATE_HELP = 2;
    @NotNull
    private final vu2 onClick;
    @NotNull
    private final List<ArticleSearchResultRow> searchResults;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lio/intercom/android/sdk/helpcenter/search/SearchResultAdapter$Companion;", "", "()V", "SEARCH_RESULT", "", "TEAMMATE_HELP", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(nf1 nf1Var) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b¦\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lio/intercom/android/sdk/helpcenter/search/SearchResultAdapter$SearchResultBaseViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Landroid/view/View;", "itemView", "<init>", "(Lio/intercom/android/sdk/helpcenter/search/SearchResultAdapter;Landroid/view/View;)V", "Lio/intercom/android/sdk/helpcenter/search/ArticleSearchResultRow;", "articleSearchResultRow", "Lo/dd8;", "bind", "(Lio/intercom/android/sdk/helpcenter/search/ArticleSearchResultRow;)V", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1})
    /* loaded from: classes5.dex */
    public abstract class SearchResultBaseViewHolder extends RecyclerView.a0 {
        final /* synthetic */ SearchResultAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SearchResultBaseViewHolder(@NotNull SearchResultAdapter searchResultAdapter, View view) {
            super(view);
            cr3.f(searchResultAdapter, "this$0");
            cr3.f(view, "itemView");
            this.this$0 = searchResultAdapter;
        }

        public abstract void bind(@NotNull ArticleSearchResultRow articleSearchResultRow);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lio/intercom/android/sdk/helpcenter/search/SearchResultAdapter$SearchResultViewHolder;", "Lio/intercom/android/sdk/helpcenter/search/SearchResultAdapter$SearchResultBaseViewHolder;", "Lio/intercom/android/sdk/helpcenter/search/SearchResultAdapter;", "Lio/intercom/android/sdk/databinding/IntercomArticleSearchResultItemBinding;", "binding", "<init>", "(Lio/intercom/android/sdk/helpcenter/search/SearchResultAdapter;Lio/intercom/android/sdk/databinding/IntercomArticleSearchResultItemBinding;)V", "Lio/intercom/android/sdk/helpcenter/search/ArticleSearchResultRow;", "articleSearchResultRow", "Lo/dd8;", "bind", "(Lio/intercom/android/sdk/helpcenter/search/ArticleSearchResultRow;)V", "Lio/intercom/android/sdk/databinding/IntercomArticleSearchResultItemBinding;", "getBinding", "()Lio/intercom/android/sdk/databinding/IntercomArticleSearchResultItemBinding;", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1})
    /* loaded from: classes5.dex */
    public final class SearchResultViewHolder extends SearchResultBaseViewHolder {
        @NotNull
        private final IntercomArticleSearchResultItemBinding binding;
        final /* synthetic */ SearchResultAdapter this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public SearchResultViewHolder(@org.jetbrains.annotations.NotNull io.intercom.android.sdk.helpcenter.search.SearchResultAdapter r3, io.intercom.android.sdk.databinding.IntercomArticleSearchResultItemBinding r4) {
            /*
                r2 = this;
                java.lang.String r0 = "this$0"
                o.cr3.f(r3, r0)
                java.lang.String r0 = "binding"
                o.cr3.f(r4, r0)
                r2.this$0 = r3
                android.widget.FrameLayout r0 = r4.getRoot()
                java.lang.String r1 = "binding.root"
                o.cr3.e(r0, r1)
                r2.<init>(r3, r0)
                r2.binding = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.intercom.android.sdk.helpcenter.search.SearchResultAdapter.SearchResultViewHolder.<init>(io.intercom.android.sdk.helpcenter.search.SearchResultAdapter, io.intercom.android.sdk.databinding.IntercomArticleSearchResultItemBinding):void");
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: bind$lambda-1$lambda-0  reason: not valid java name */
        public static final void m495bind$lambda1$lambda0(SearchResultAdapter searchResultAdapter, ArticleSearchResultRow.ArticleResultRow articleResultRow, View view) {
            cr3.f(searchResultAdapter, "this$0");
            cr3.f(articleResultRow, "$this_with");
            searchResultAdapter.getOnClick().invoke(articleResultRow.getId());
        }

        @Override // io.intercom.android.sdk.helpcenter.search.SearchResultAdapter.SearchResultBaseViewHolder
        public void bind(@NotNull ArticleSearchResultRow articleSearchResultRow) {
            cr3.f(articleSearchResultRow, "articleSearchResultRow");
            final ArticleSearchResultRow.ArticleResultRow articleResultRow = (ArticleSearchResultRow.ArticleResultRow) articleSearchResultRow;
            final SearchResultAdapter searchResultAdapter = this.this$0;
            TextView textView = getBinding().title;
            String o2 = cr3.o("&zwj;", articleResultRow.getTitleText());
            Context context = getBinding().getRoot().getContext();
            cr3.e(context, "binding.root.context");
            textView.setText(searchResultAdapter.highlightedText(o2, context));
            TextView textView2 = getBinding().summary;
            String o3 = cr3.o("&zwj;", articleResultRow.getSummaryText());
            Context context2 = getBinding().getRoot().getContext();
            cr3.e(context2, "binding.root.context");
            textView2.setText(searchResultAdapter.highlightedText(o3, context2));
            getBinding().summary.setVisibility(articleResultRow.getSummaryVisibility());
            getBinding().getRoot().setOnClickListener(new View.OnClickListener() { // from class: o.cz6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SearchResultAdapter.SearchResultViewHolder.m495bind$lambda1$lambda0(SearchResultAdapter.this, articleResultRow, view);
                }
            });
        }

        @NotNull
        public final IntercomArticleSearchResultItemBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lio/intercom/android/sdk/helpcenter/search/SearchResultAdapter$TeammateHelpViewHolder;", "Lio/intercom/android/sdk/helpcenter/search/SearchResultAdapter$SearchResultBaseViewHolder;", "Lio/intercom/android/sdk/helpcenter/search/SearchResultAdapter;", "Lio/intercom/android/sdk/databinding/IntercomViewHelpCenterTeamHelpBinding;", "binding", "<init>", "(Lio/intercom/android/sdk/helpcenter/search/SearchResultAdapter;Lio/intercom/android/sdk/databinding/IntercomViewHelpCenterTeamHelpBinding;)V", "Lio/intercom/android/sdk/helpcenter/search/ArticleSearchResultRow;", "articleSearchResultRow", "Lo/dd8;", "bind", "(Lio/intercom/android/sdk/helpcenter/search/ArticleSearchResultRow;)V", "Lio/intercom/android/sdk/databinding/IntercomViewHelpCenterTeamHelpBinding;", "getBinding", "()Lio/intercom/android/sdk/databinding/IntercomViewHelpCenterTeamHelpBinding;", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1})
    /* loaded from: classes5.dex */
    public final class TeammateHelpViewHolder extends SearchResultBaseViewHolder {
        @NotNull
        private final IntercomViewHelpCenterTeamHelpBinding binding;
        final /* synthetic */ SearchResultAdapter this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public TeammateHelpViewHolder(@org.jetbrains.annotations.NotNull io.intercom.android.sdk.helpcenter.search.SearchResultAdapter r3, io.intercom.android.sdk.databinding.IntercomViewHelpCenterTeamHelpBinding r4) {
            /*
                r2 = this;
                java.lang.String r0 = "this$0"
                o.cr3.f(r3, r0)
                java.lang.String r0 = "binding"
                o.cr3.f(r4, r0)
                r2.this$0 = r3
                androidx.constraintlayout.widget.ConstraintLayout r0 = r4.getRoot()
                java.lang.String r1 = "binding.root"
                o.cr3.e(r0, r1)
                r2.<init>(r3, r0)
                r2.binding = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.intercom.android.sdk.helpcenter.search.SearchResultAdapter.TeammateHelpViewHolder.<init>(io.intercom.android.sdk.helpcenter.search.SearchResultAdapter, io.intercom.android.sdk.databinding.IntercomViewHelpCenterTeamHelpBinding):void");
        }

        @Override // io.intercom.android.sdk.helpcenter.search.SearchResultAdapter.SearchResultBaseViewHolder
        public void bind(@NotNull ArticleSearchResultRow articleSearchResultRow) {
            cr3.f(articleSearchResultRow, "articleSearchResultRow");
            TeammateHelpKt.renderTeamPresence(getBinding(), ((ArticleSearchResultRow.TeammateHelpRow) articleSearchResultRow).getTeamPresenceState());
        }

        @NotNull
        public final IntercomViewHelpCenterTeamHelpBinding getBinding() {
            return this.binding;
        }
    }

    public SearchResultAdapter(@NotNull vu2 vu2Var) {
        cr3.f(vu2Var, "onClick");
        this.onClick = vu2Var;
        this.searchResults = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Spanned highlightedText(String str, Context context) {
        Spanned a = f63.a(str, 0, null, new HighlightTagHandler(ContextCompat.getColor(context, R.color.intercom_help_center_text)));
        cr3.e(a, "fromHtml(rawText, HtmlCompat.FROM_HTML_MODE_LEGACY, null, tagHandler)");
        return a;
    }

    public final void clearData() {
        this.searchResults.clear();
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.searchResults.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        ArticleSearchResultRow articleSearchResultRow = this.searchResults.get(i);
        if (articleSearchResultRow instanceof ArticleSearchResultRow.ArticleResultRow) {
            return 1;
        }
        if (articleSearchResultRow instanceof ArticleSearchResultRow.TeammateHelpRow) {
            return 2;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public final vu2 getOnClick() {
        return this.onClick;
    }

    public final void updateResults(@NotNull List<? extends ArticleSearchResultRow> list) {
        cr3.f(list, "results");
        this.searchResults.clear();
        this.searchResults.addAll(list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull SearchResultBaseViewHolder searchResultBaseViewHolder, int i) {
        cr3.f(searchResultBaseViewHolder, "holder");
        searchResultBaseViewHolder.bind(this.searchResults.get(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public SearchResultBaseViewHolder onCreateViewHolder(@NotNull ViewGroup viewGroup, int i) {
        cr3.f(viewGroup, "parent");
        if (i == 2) {
            IntercomViewHelpCenterTeamHelpBinding inflate = IntercomViewHelpCenterTeamHelpBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
            cr3.e(inflate, "inflate(LayoutInflater.from(parent.context), parent, false)");
            inflate.helpCenterArticleContactDivider.setVisibility(8);
            return new TeammateHelpViewHolder(this, inflate);
        }
        IntercomArticleSearchResultItemBinding inflate2 = IntercomArticleSearchResultItemBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        cr3.e(inflate2, "inflate(LayoutInflater.from(parent.context), parent, false)");
        return new SearchResultViewHolder(this, inflate2);
    }
}
