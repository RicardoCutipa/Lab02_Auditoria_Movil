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
import io.intercom.android.sdk.helpcenter.utils.PaddedDividerItemDecoration;
import io.intercom.android.sdk.metrics.MetricTracker;
import io.intercom.android.sdk.utilities.extensions.ViewExtensionsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.b;
import kotlin.collections.CollectionsKt___CollectionsKt;
import o.cr3;
import o.dd8;
import o.i14;
import o.k24;
import o.tu2;
import o.vu0;
import o.vu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J!\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0003R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u00198FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\"R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00060$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010,\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lio/intercom/android/sdk/helpcenter/collections/CollectionsListFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Lio/intercom/android/sdk/helpcenter/collections/CollectionViewState$Content;", "content", "Lo/dd8;", "renderContent", "(Lio/intercom/android/sdk/helpcenter/collections/CollectionViewState$Content;)V", "", "Lio/intercom/android/sdk/helpcenter/collections/CollectionListRow;", "collectionsList", "renderCollections", "(Ljava/util/List;)V", "requestCollectionListData", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "Lio/intercom/android/sdk/databinding/IntercomFragmentHelpCenterBinding;", "_binding", "Lio/intercom/android/sdk/databinding/IntercomFragmentHelpCenterBinding;", "Lio/intercom/android/sdk/helpcenter/collections/CollectionsListArgs;", "args$delegate", "Lo/i14;", "getArgs", "()Lio/intercom/android/sdk/helpcenter/collections/CollectionsListArgs;", "args", "Lio/intercom/android/sdk/helpcenter/collections/HelpCenterViewModel;", "viewModel$delegate", "getViewModel", "()Lio/intercom/android/sdk/helpcenter/collections/HelpCenterViewModel;", "viewModel", "Lkotlin/Function0;", "onFullHelpCenterClick", "Lo/tu2;", "Lio/intercom/android/sdk/helpcenter/collections/CollectionsListAdapter;", "collectionListAdapter", "Lio/intercom/android/sdk/helpcenter/collections/CollectionsListAdapter;", "getBinding", "()Lio/intercom/android/sdk/databinding/IntercomFragmentHelpCenterBinding;", "binding", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1})
/* loaded from: classes5.dex */
public final class CollectionsListFragment extends Fragment {
    @Nullable
    private IntercomFragmentHelpCenterBinding _binding;
    @NotNull
    private final i14 args$delegate;
    @NotNull
    private final CollectionsListAdapter collectionListAdapter;
    @NotNull
    private final tu2 onFullHelpCenterClick;
    @NotNull
    private final i14 viewModel$delegate;

    public CollectionsListFragment() {
        super(R.layout.intercom_fragment_help_center);
        this.args$delegate = b.b(new tu2() { // from class: io.intercom.android.sdk.helpcenter.collections.CollectionsListFragment$args$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final CollectionsListArgs invoke() {
                IntercomHelpCenterActivity.Companion companion = IntercomHelpCenterActivity.Companion;
                Intent intent = CollectionsListFragment.this.requireActivity().getIntent();
                cr3.e(intent, "requireActivity().intent");
                return companion.getArguments(intent);
            }
        });
        this.viewModel$delegate = b.b(new tu2() { // from class: io.intercom.android.sdk.helpcenter.collections.CollectionsListFragment$viewModel$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final HelpCenterViewModel invoke() {
                HelpCenterViewModel.Companion companion = HelpCenterViewModel.Companion;
                FragmentActivity requireActivity = CollectionsListFragment.this.requireActivity();
                cr3.e(requireActivity, "requireActivity()");
                HelpCenterApi helpCenterApi = Injector.get().getHelpCenterApi();
                cr3.e(helpCenterApi, "get().helpCenterApi");
                return companion.create(requireActivity, helpCenterApi, CollectionsListFragment.this.getArgs().getMetricPlace());
            }
        });
        tu2 tu2Var = new tu2() { // from class: io.intercom.android.sdk.helpcenter.collections.CollectionsListFragment$onFullHelpCenterClick$1
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m485invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m485invoke() {
                IntercomHelpCenterActivity.Companion companion = IntercomHelpCenterActivity.Companion;
                Context requireContext = CollectionsListFragment.this.requireContext();
                cr3.e(requireContext, "requireContext()");
                CollectionsListFragment.this.startActivity(companion.buildIntent(requireContext, vu0.j(), MetricTracker.Place.COLLECTION_LIST));
            }
        };
        this.onFullHelpCenterClick = tu2Var;
        this.collectionListAdapter = new CollectionsListAdapter(new vu2() { // from class: io.intercom.android.sdk.helpcenter.collections.CollectionsListFragment$collectionListAdapter$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull String str) {
                cr3.f(str, "it");
                if (CollectionsListFragment.this.getActivity() instanceof IntercomHelpCenterActivity) {
                    FragmentActivity activity = CollectionsListFragment.this.getActivity();
                    if (activity == null) {
                        throw new NullPointerException("null cannot be cast to non-null type io.intercom.android.sdk.helpcenter.collections.IntercomHelpCenterActivity");
                    }
                    ((IntercomHelpCenterActivity) activity).displayCollection(str);
                }
            }
        }, tu2Var);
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
    public final HelpCenterViewModel getViewModel() {
        return (HelpCenterViewModel) this.viewModel$delegate.getValue();
    }

    private final void renderCollections(List<? extends CollectionListRow> list) {
        IntercomFragmentHelpCenterBinding binding = getBinding();
        binding.collectionListRecyclerView.setAdapter(this.collectionListAdapter);
        RecyclerView recyclerView = binding.collectionListRecyclerView;
        cr3.e(recyclerView, "collectionListRecyclerView");
        ViewExtensionsKt.clearDecorations(recyclerView);
        RecyclerView recyclerView2 = binding.collectionListRecyclerView;
        Context requireContext = requireContext();
        cr3.e(requireContext, "requireContext()");
        recyclerView2.addItemDecoration(new PaddedDividerItemDecoration(requireContext));
        this.collectionListAdapter.updateItems(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void renderContent(CollectionViewState.Content content) {
        HelpCenterUiComponentsKt.showContent(getBinding());
        if (content instanceof CollectionViewState.Content.CollectionListContent) {
            renderCollections(((CollectionViewState.Content.CollectionListContent) content).getCollections());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void requestCollectionListData() {
        getViewModel().fetchCollections(CollectionsKt___CollectionsKt.O0(getArgs().getCollectionIds()));
    }

    @NotNull
    public final CollectionsListArgs getArgs() {
        return (CollectionsListArgs) this.args$delegate.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        this._binding = IntercomFragmentHelpCenterBinding.bind(view);
        IntercomFragmentHelpCenterBinding binding = getBinding();
        FragmentActivity requireActivity = requireActivity();
        cr3.e(requireActivity, "requireActivity()");
        HelpCenterUiComponentsKt.setupBehaviour(binding, requireActivity, cr3.a(getArgs().getMetricPlace(), "search_browse"));
        k24.a(this).f(new CollectionsListFragment$onViewCreated$1(this, null));
        k24.a(this).f(new CollectionsListFragment$onViewCreated$2(this, null));
        requestCollectionListData();
    }
}
