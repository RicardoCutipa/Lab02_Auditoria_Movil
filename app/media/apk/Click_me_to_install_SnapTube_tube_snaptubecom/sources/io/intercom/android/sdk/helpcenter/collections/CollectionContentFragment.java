package io.intercom.android.sdk.helpcenter.collections;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import io.intercom.android.sdk.Injector;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.databinding.IntercomFragmentHelpCenterBinding;
import io.intercom.android.sdk.helpcenter.api.HelpCenterApi;
import io.intercom.android.sdk.helpcenter.collections.CollectionViewState;
import io.intercom.android.sdk.helpcenter.collections.HelpCenterViewModel;
import io.intercom.android.sdk.helpcenter.collections.IntercomHelpCenterActivity;
import io.intercom.android.sdk.helpcenter.component.HelpCenterUiComponentsKt;
import io.intercom.android.sdk.helpcenter.sections.CollectionContentAdapter;
import io.intercom.android.sdk.helpcenter.sections.CollectionContentItemDecoration;
import io.intercom.android.sdk.utilities.extensions.ViewExtensionsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.b;
import kotlin.jvm.JvmStatic;
import o.cr3;
import o.dd8;
import o.i14;
import o.it3;
import o.k24;
import o.nf1;
import o.tu2;
import o.vu2;
import o.zd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 <2\u00020\u0001:\u0001<B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0003J!\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u0003R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001b\u0010\u000f\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010#\u001a\u0004\b,\u0010-R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00060.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00102\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u001b\u00108\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u0010#\u001a\u0004\b6\u00107R\u0014\u0010;\u001a\u00020\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:¨\u0006="}, d2 = {"Lio/intercom/android/sdk/helpcenter/collections/CollectionContentFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Lio/intercom/android/sdk/helpcenter/collections/CollectionViewState$Content;", "content", "Lo/dd8;", "renderContent", "(Lio/intercom/android/sdk/helpcenter/collections/CollectionViewState$Content;)V", "", "Lio/intercom/android/sdk/helpcenter/collections/ArticleSectionRow;", "articleSections", "renderSingleCollection", "(Ljava/util/List;)V", "", "collectionId", "requestArticlesListData", "(Ljava/lang/String;)V", "", "isFromSearchBrowse", "()Z", "onStart", "onStop", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "Lio/intercom/android/sdk/databinding/IntercomFragmentHelpCenterBinding;", "_binding", "Lio/intercom/android/sdk/databinding/IntercomFragmentHelpCenterBinding;", "Lio/intercom/android/sdk/helpcenter/collections/CollectionsListArgs;", "args$delegate", "Lo/i14;", "getArgs", "()Lio/intercom/android/sdk/helpcenter/collections/CollectionsListArgs;", "args", "", "Lo/it3;", "jobs", "Ljava/util/List;", "collectionId$delegate", "getCollectionId", "()Ljava/lang/String;", "Lkotlin/Function0;", "onFullHelpCenterClick", "Lo/tu2;", "Lio/intercom/android/sdk/helpcenter/sections/CollectionContentAdapter;", "sectionsAdapter", "Lio/intercom/android/sdk/helpcenter/sections/CollectionContentAdapter;", "Lio/intercom/android/sdk/helpcenter/collections/HelpCenterViewModel;", "viewModel$delegate", "getViewModel", "()Lio/intercom/android/sdk/helpcenter/collections/HelpCenterViewModel;", "viewModel", "getBinding", "()Lio/intercom/android/sdk/databinding/IntercomFragmentHelpCenterBinding;", "binding", "Companion", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1})
/* loaded from: classes5.dex */
public final class CollectionContentFragment extends Fragment {
    @NotNull
    private static final String COLLECTION_ID = "COLLECTION_ID";
    @NotNull
    public static final Companion Companion = new Companion(null);
    @Nullable
    private IntercomFragmentHelpCenterBinding _binding;
    @NotNull
    private final i14 args$delegate;
    @NotNull
    private final i14 collectionId$delegate;
    @NotNull
    private final List<it3> jobs;
    @NotNull
    private final tu2 onFullHelpCenterClick;
    @NotNull
    private final CollectionContentAdapter sectionsAdapter;
    @NotNull
    private final i14 viewModel$delegate;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lio/intercom/android/sdk/helpcenter/collections/CollectionContentFragment$Companion;", "", "()V", CollectionContentFragment.COLLECTION_ID, "", "newInstance", "Lio/intercom/android/sdk/helpcenter/collections/CollectionContentFragment;", "collectionId", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {
        private Companion() {
        }

        @JvmStatic
        @NotNull
        public final CollectionContentFragment newInstance(@NotNull String str) {
            cr3.f(str, "collectionId");
            CollectionContentFragment collectionContentFragment = new CollectionContentFragment();
            Bundle bundle = new Bundle();
            bundle.putString(CollectionContentFragment.COLLECTION_ID, str);
            dd8 dd8Var = dd8.a;
            collectionContentFragment.setArguments(bundle);
            return collectionContentFragment;
        }

        public /* synthetic */ Companion(nf1 nf1Var) {
            this();
        }
    }

    public CollectionContentFragment() {
        super(R.layout.intercom_fragment_help_center);
        this.args$delegate = b.b(new tu2() { // from class: io.intercom.android.sdk.helpcenter.collections.CollectionContentFragment$args$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final CollectionsListArgs invoke() {
                IntercomHelpCenterActivity.Companion companion = IntercomHelpCenterActivity.Companion;
                Intent intent = CollectionContentFragment.this.requireActivity().getIntent();
                cr3.e(intent, "requireActivity().intent");
                return companion.getArguments(intent);
            }
        });
        this.jobs = new ArrayList();
        this.collectionId$delegate = b.b(new tu2() { // from class: io.intercom.android.sdk.helpcenter.collections.CollectionContentFragment$collectionId$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final String invoke() {
                String string;
                Bundle arguments = CollectionContentFragment.this.getArguments();
                return (arguments == null || (string = arguments.getString("COLLECTION_ID")) == null) ? "" : string;
            }
        });
        tu2 tu2Var = new tu2() { // from class: io.intercom.android.sdk.helpcenter.collections.CollectionContentFragment$onFullHelpCenterClick$1
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m482invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m482invoke() {
                IntercomHelpCenterActivity.Companion companion = IntercomHelpCenterActivity.Companion;
                Context requireContext = CollectionContentFragment.this.requireContext();
                cr3.e(requireContext, "requireContext()");
                CollectionContentFragment.this.startActivity(IntercomHelpCenterActivity.Companion.buildIntent$default(companion, requireContext, null, null, 6, null));
            }
        };
        this.onFullHelpCenterClick = tu2Var;
        this.sectionsAdapter = new CollectionContentAdapter(new vu2() { // from class: io.intercom.android.sdk.helpcenter.collections.CollectionContentFragment$sectionsAdapter$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull String str) {
                HelpCenterViewModel viewModel;
                cr3.f(str, "articleId");
                viewModel = CollectionContentFragment.this.getViewModel();
                viewModel.onArticleClicked(str);
            }
        }, tu2Var);
        this.viewModel$delegate = b.b(new tu2() { // from class: io.intercom.android.sdk.helpcenter.collections.CollectionContentFragment$viewModel$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final HelpCenterViewModel invoke() {
                CollectionsListArgs args;
                HelpCenterViewModel.Companion companion = HelpCenterViewModel.Companion;
                FragmentActivity requireActivity = CollectionContentFragment.this.requireActivity();
                cr3.e(requireActivity, "requireActivity()");
                HelpCenterApi helpCenterApi = Injector.get().getHelpCenterApi();
                cr3.e(helpCenterApi, "get().helpCenterApi");
                args = CollectionContentFragment.this.getArgs();
                return companion.create(requireActivity, helpCenterApi, args.getMetricPlace());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CollectionsListArgs getArgs() {
        return (CollectionsListArgs) this.args$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IntercomFragmentHelpCenterBinding getBinding() {
        IntercomFragmentHelpCenterBinding intercomFragmentHelpCenterBinding = this._binding;
        if (intercomFragmentHelpCenterBinding != null) {
            return intercomFragmentHelpCenterBinding;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getCollectionId() {
        return (String) this.collectionId$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HelpCenterViewModel getViewModel() {
        return (HelpCenterViewModel) this.viewModel$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isFromSearchBrowse() {
        return cr3.a(getArgs().getMetricPlace(), "search_browse");
    }

    @JvmStatic
    @NotNull
    public static final CollectionContentFragment newInstance(@NotNull String str) {
        return Companion.newInstance(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void renderContent(CollectionViewState.Content content) {
        HelpCenterUiComponentsKt.showContent(getBinding());
        if (content instanceof CollectionViewState.Content.CollectionContent) {
            renderSingleCollection(((CollectionViewState.Content.CollectionContent) content).getSectionsUiModel());
        }
    }

    private final void renderSingleCollection(List<? extends ArticleSectionRow> list) {
        IntercomFragmentHelpCenterBinding binding = getBinding();
        binding.collectionListRecyclerView.setAdapter(this.sectionsAdapter);
        RecyclerView recyclerView = binding.collectionListRecyclerView;
        cr3.e(recyclerView, "collectionListRecyclerView");
        ViewExtensionsKt.clearDecorations(recyclerView);
        RecyclerView recyclerView2 = binding.collectionListRecyclerView;
        Context requireContext = requireContext();
        cr3.e(requireContext, "requireContext()");
        recyclerView2.addItemDecoration(new CollectionContentItemDecoration(requireContext));
        this.sectionsAdapter.updateItems(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void requestArticlesListData(String str) {
        getViewModel().fetchSingleCollection(str);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        it3 d;
        it3 d2;
        super.onStart();
        List<it3> list = this.jobs;
        d = zd0.d(k24.a(this), null, null, new CollectionContentFragment$onStart$1(this, null), 3, null);
        list.add(d);
        List<it3> list2 = this.jobs;
        d2 = zd0.d(k24.a(this), null, null, new CollectionContentFragment$onStart$2(this, null), 3, null);
        list2.add(d2);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        for (it3 it3Var : this.jobs) {
            it3.a.a(it3Var, null, 1, null);
        }
        this.jobs.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        this._binding = IntercomFragmentHelpCenterBinding.bind(view);
        IntercomFragmentHelpCenterBinding binding = getBinding();
        FragmentActivity requireActivity = requireActivity();
        cr3.e(requireActivity, "requireActivity()");
        HelpCenterUiComponentsKt.setupBehaviour(binding, requireActivity, isFromSearchBrowse());
        String collectionId = getCollectionId();
        cr3.e(collectionId, "collectionId");
        requestArticlesListData(collectionId);
    }
}
