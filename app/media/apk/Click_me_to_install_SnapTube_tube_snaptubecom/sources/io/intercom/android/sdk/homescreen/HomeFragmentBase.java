package io.intercom.android.sdk.homescreen;

import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import io.intercom.android.sdk.Injector;
import io.intercom.android.sdk.Provider;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.databinding.IntercomFragmentHomeBinding;
import io.intercom.android.sdk.homescreen.HomeFragmentBase;
import io.intercom.android.sdk.homescreen.HomeViewModel;
import io.intercom.android.sdk.homescreen.HomeViewState;
import io.intercom.android.sdk.identity.AppConfig;
import io.intercom.android.sdk.metrics.MetricTracker;
import io.intercom.android.sdk.models.Conversation;
import io.intercom.android.sdk.models.TeamPresence;
import io.intercom.android.sdk.state.InboxState;
import io.intercom.android.sdk.state.State;
import io.intercom.android.sdk.store.Store;
import io.intercom.android.sdk.utilities.BackgroundUtils;
import io.intercom.android.sdk.utilities.ColorUtils;
import io.intercom.android.sdk.utilities.FontUtils;
import io.intercom.android.sdk.utilities.extensions.ViewExtensionsKt;
import io.intercom.android.sdk.views.IntercomErrorView;
import java.util.List;
import kotlin.Metadata;
import kotlin.b;
import o.b03;
import o.cr3;
import o.fe0;
import o.i14;
import o.k24;
import o.tu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0010\u0018\u00002\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0006J\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u0006J!\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001b\u0010!\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0014\u0010$\u001a\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lio/intercom/android/sdk/homescreen/HomeFragmentBase;", "Landroidx/fragment/app/Fragment;", "Lio/intercom/android/sdk/store/Store$Subscriber2;", "Lio/intercom/android/sdk/state/InboxState;", "Lio/intercom/android/sdk/models/TeamPresence;", "<init>", "()V", "Lo/dd8;", "renderEmpty", "renderLoading", "Lio/intercom/android/sdk/homescreen/HomeViewState$Content;", "content", "renderContent", "(Lio/intercom/android/sdk/homescreen/HomeViewState$Content;)V", "renderError", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "inboxState", "teamPresence", "onStateChange", "(Lio/intercom/android/sdk/state/InboxState;Lio/intercom/android/sdk/models/TeamPresence;)V", "Lio/intercom/android/sdk/databinding/IntercomFragmentHomeBinding;", "_binding", "Lio/intercom/android/sdk/databinding/IntercomFragmentHomeBinding;", "Lio/intercom/android/sdk/homescreen/HomeViewModel;", "homeViewModel$delegate", "Lo/i14;", "getHomeViewModel", "()Lio/intercom/android/sdk/homescreen/HomeViewModel;", "homeViewModel", "getBinding", "()Lio/intercom/android/sdk/databinding/IntercomFragmentHomeBinding;", "binding", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1})
/* loaded from: classes5.dex */
public class HomeFragmentBase extends Fragment implements Store.Subscriber2<InboxState, TeamPresence> {
    @Nullable
    private IntercomFragmentHomeBinding _binding;
    @NotNull
    private final i14 homeViewModel$delegate = b.b(new tu2() { // from class: io.intercom.android.sdk.homescreen.HomeFragmentBase$homeViewModel$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final HomeViewModel invoke() {
            HomeViewModel.Companion companion = HomeViewModel.Companion;
            FragmentActivity requireActivity = HomeFragmentBase.this.requireActivity();
            cr3.e(requireActivity, "requireActivity()");
            return companion.create(requireActivity);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public final IntercomFragmentHomeBinding getBinding() {
        IntercomFragmentHomeBinding intercomFragmentHomeBinding = this._binding;
        if (intercomFragmentHomeBinding != null) {
            return intercomFragmentHomeBinding;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HomeViewModel getHomeViewModel() {
        return (HomeViewModel) this.homeViewModel$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void renderContent(HomeViewState.Content content) {
        IntercomFragmentHomeBinding binding = getBinding();
        ProgressBar progressBar = binding.intercomHomeLoader;
        cr3.e(progressBar, "intercomHomeLoader");
        ViewExtensionsKt.hide(progressBar);
        RecyclerView recyclerView = binding.cardList;
        cr3.e(recyclerView, "cardList");
        ViewExtensionsKt.show(recyclerView);
        IntercomErrorView root = binding.intercomHomeError.getRoot();
        cr3.e(root, "intercomHomeError.root");
        ViewExtensionsKt.hide(root);
        Injector injector = Injector.get();
        List<CardState> cards = content.getCards();
        Store<State> store = injector.getStore();
        cr3.e(store, "injector.store");
        Provider<AppConfig> appConfigProvider = injector.getAppConfigProvider();
        cr3.e(appConfigProvider, "injector.appConfigProvider");
        fe0 bus = injector.getBus();
        cr3.e(bus, "injector.bus");
        b03 gson = injector.getGson();
        cr3.e(gson, "injector.gson");
        MetricTracker metricTracker = injector.getMetricTracker();
        cr3.e(metricTracker, "injector.metricTracker");
        FragmentActivity requireActivity = requireActivity();
        cr3.e(requireActivity, "requireActivity()");
        binding.cardList.setAdapter(new HomeCardAdapter(cards, store, appConfigProvider, bus, gson, metricTracker, (HomeClickListener) requireActivity(), requireActivity));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void renderEmpty() {
        IntercomFragmentHomeBinding binding = getBinding();
        IntercomErrorView root = binding.intercomHomeEmpty.getRoot();
        cr3.e(root, "intercomHomeEmpty.root");
        ViewExtensionsKt.show(root);
        RecyclerView recyclerView = binding.cardList;
        cr3.e(recyclerView, "cardList");
        ViewExtensionsKt.hide(recyclerView);
        ProgressBar progressBar = binding.intercomHomeLoader;
        cr3.e(progressBar, "intercomHomeLoader");
        ViewExtensionsKt.hide(progressBar);
        IntercomErrorView root2 = binding.intercomHomeError.getRoot();
        cr3.e(root2, "intercomHomeError.root");
        ViewExtensionsKt.hide(root2);
        TextView textView = (TextView) binding.intercomHomeEmpty.getRoot().findViewById(R.id.close_button);
        textView.setOnClickListener(new View.OnClickListener() { // from class: o.u43
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HomeFragmentBase.m502renderEmpty$lambda1$lambda0(HomeFragmentBase.this, view);
            }
        });
        int primaryOrDarkColor = ColorUtils.primaryOrDarkColor(requireContext(), Injector.get().getAppConfigProvider().get());
        FontUtils.setRobotoMediumTypeface(textView);
        BackgroundUtils.setRippleButtonStroke(requireContext(), textView.getBackground(), R.id.background, primaryOrDarkColor);
        textView.setTextColor(primaryOrDarkColor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: renderEmpty$lambda-1$lambda-0  reason: not valid java name */
    public static final void m502renderEmpty$lambda1$lambda0(HomeFragmentBase homeFragmentBase, View view) {
        cr3.f(homeFragmentBase, "this$0");
        ((HomeClickListener) homeFragmentBase.requireActivity()).onCloseClicked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void renderError() {
        IntercomFragmentHomeBinding binding = getBinding();
        RecyclerView recyclerView = binding.cardList;
        cr3.e(recyclerView, "cardList");
        ViewExtensionsKt.hide(recyclerView);
        ProgressBar progressBar = binding.intercomHomeLoader;
        cr3.e(progressBar, "intercomHomeLoader");
        ViewExtensionsKt.hide(progressBar);
        IntercomErrorView root = binding.intercomHomeError.getRoot();
        cr3.e(root, "intercomHomeError.root");
        ViewExtensionsKt.show(root);
        int primaryOrDarkColor = ColorUtils.primaryOrDarkColor(requireContext(), Injector.get().getAppConfigProvider().get());
        FontUtils.setRobotoMediumTypeface(binding.intercomHomeError.actionButton);
        BackgroundUtils.setRippleButtonStroke(requireContext(), binding.intercomHomeError.actionButton.getBackground(), R.id.background, primaryOrDarkColor);
        binding.intercomHomeError.actionButton.setTextColor(primaryOrDarkColor);
        binding.intercomHomeError.getRoot().setActionButtonClickListener(new View.OnClickListener() { // from class: o.v43
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HomeFragmentBase.m503renderError$lambda5$lambda4(HomeFragmentBase.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: renderError$lambda-5$lambda-4  reason: not valid java name */
    public static final void m503renderError$lambda5$lambda4(HomeFragmentBase homeFragmentBase, View view) {
        cr3.f(homeFragmentBase, "this$0");
        homeFragmentBase.getHomeViewModel().onUiCreated();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void renderLoading() {
        IntercomFragmentHomeBinding binding = getBinding();
        ProgressBar progressBar = binding.intercomHomeLoader;
        cr3.e(progressBar, "intercomHomeLoader");
        ViewExtensionsKt.show(progressBar);
        RecyclerView recyclerView = binding.cardList;
        cr3.e(recyclerView, "cardList");
        ViewExtensionsKt.hide(recyclerView);
        IntercomErrorView root = binding.intercomHomeError.getRoot();
        cr3.e(root, "intercomHomeError.root");
        ViewExtensionsKt.hide(root);
        IntercomErrorView root2 = binding.intercomHomeEmpty.getRoot();
        cr3.e(root2, "intercomHomeEmpty.root");
        ViewExtensionsKt.hide(root2);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        this._binding = IntercomFragmentHomeBinding.bind(view);
        k24.a(this).f(new HomeFragmentBase$onViewCreated$1(this, null));
        getHomeViewModel().onUiCreated();
    }

    @Override // io.intercom.android.sdk.store.Store.Subscriber2
    public void onStateChange(@NotNull InboxState inboxState, @NotNull TeamPresence teamPresence) {
        cr3.f(inboxState, "inboxState");
        cr3.f(teamPresence, "teamPresence");
        if (inboxState.status() != InboxState.Status.SUCCESS || teamPresence.isEmpty()) {
            return;
        }
        HomeViewModel homeViewModel = getHomeViewModel();
        List<Conversation> conversations = inboxState.conversations();
        cr3.e(conversations, "inboxState.conversations()");
        homeViewModel.onRealTimeEvent(conversations);
    }
}
