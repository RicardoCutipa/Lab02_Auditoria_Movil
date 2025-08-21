package io.intercom.android.sdk.homescreen;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.intercom.commons.utilities.TimeProvider;
import io.intercom.android.sdk.Injector;
import io.intercom.android.sdk.Provider;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.actions.Actions;
import io.intercom.android.sdk.api.Api;
import io.intercom.android.sdk.conversation.IntercomLinkPresenter;
import io.intercom.android.sdk.identity.AppConfig;
import io.intercom.android.sdk.identity.UserIdentity;
import io.intercom.android.sdk.imageloader.WallpaperLoader;
import io.intercom.android.sdk.metrics.MetricTracker;
import io.intercom.android.sdk.state.State;
import io.intercom.android.sdk.store.Selectors;
import io.intercom.android.sdk.store.Store;
import io.intercom.android.sdk.utilities.ColorUtils;
import io.intercom.android.sdk.utilities.StoreUtils;
import io.intercom.android.sdk.utilities.WindowUtils;
import io.intercom.android.sdk.views.HomeToolbar;
import io.intercom.android.sdk.views.IntercomLinkView;
import io.intercom.android.sdk.views.decoration.HomeItemDecoration;
import java.util.ArrayList;
import java.util.List;
import o.b03;
import o.fe0;
/* loaded from: classes5.dex */
public class HomeFragment extends HomeFragmentBase implements IntercomLinkPresenter.IntercomLinkHost {
    private static final int OFFSCREEN_ITEM_CACHE = 4;
    private Api api;
    private Provider<AppConfig> appConfigProvider;
    private fe0 bus;
    private List<Object> cardList = new ArrayList();
    private View closeBackground;
    private b03 gson;
    private HomePresenter homePresenter;
    private View linkContainer;
    private IntercomLinkView linkView;
    private HomeClickListener listener;
    private MetricTracker metricTracker;
    private RecyclerView recyclerView;
    private int startLocationY;
    private int statusHeight;
    private Store<State> store;
    @Nullable
    private Store.Subscription subscription;
    private TimeProvider timeProvider;
    private HomeToolbar toolbar;
    private View toolbarContent;
    private UserIdentity userIdentity;
    private WallpaperLoader wallpaperLoader;

    private void animateHeaderIn() {
        this.toolbar.animateIn(this.toolbarContent);
    }

    public static HomeFragment newInstance() {
        return new HomeFragment();
    }

    private void setUpCardList(Provider<AppConfig> provider, Store<State> store, TimeProvider timeProvider, fe0 fe0Var, b03 b03Var, MetricTracker metricTracker, UserIdentity userIdentity) {
        this.homePresenter = new HomePresenter(store, provider, this.cardList, metricTracker);
        this.recyclerView.addItemDecoration(new HomeItemDecoration(getContext(), this.cardList));
        this.recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.recyclerView.setItemViewCacheSize(4);
        this.recyclerView.setItemAnimator(null);
    }

    private void setUpCloseButton(AppConfig appConfig, View view) {
        ColorUtils.setImageColorWhiteOrBlack((ImageView) view.findViewById(R.id.intercom_toolbar_close), appConfig.secondaryColorRenderDarkText());
        view.setOnClickListener(new View.OnClickListener() { // from class: io.intercom.android.sdk.homescreen.HomeFragment.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                HomeFragment.this.listener.onCloseClicked();
            }
        });
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop() + this.statusHeight, view.getPaddingRight(), view.getPaddingBottom());
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height += this.statusHeight;
        view.setLayoutParams(layoutParams);
    }

    private void setUpLinkView(Provider<AppConfig> provider, Api api, View view, String str, String str2) {
        this.linkView = (IntercomLinkView) view.findViewById(R.id.intercom_link);
        this.linkContainer = view.findViewById(R.id.intercom_home_link_container);
        new IntercomLinkPresenter(this.linkView, provider, api, "", str, str2, true).setup(this);
        if (provider.get().shouldShowIntercomLink()) {
            this.linkContainer.setVisibility(0);
            RecyclerView recyclerView = this.recyclerView;
            recyclerView.setPadding(recyclerView.getPaddingLeft(), this.recyclerView.getPaddingTop(), this.recyclerView.getPaddingRight(), this.recyclerView.getPaddingBottom() + getResources().getDimensionPixelSize(R.dimen.intercom_link_height));
            return;
        }
        this.linkContainer.setVisibility(8);
    }

    private void setUpScrollListener() {
        if (Build.VERSION.SDK_INT >= 23) {
            this.recyclerView.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: io.intercom.android.sdk.homescreen.HomeFragment.1
                @Override // android.view.View.OnScrollChangeListener
                public void onScrollChange(View view, int i, int i2, int i3, int i4) {
                    HomeFragment.this.homePresenter.renderHeaderScrollChange(HomeFragment.this.recyclerView, HomeFragment.this.startLocationY, HomeFragment.this.closeBackground, HomeFragment.this.toolbarContent);
                }
            });
        } else {
            this.recyclerView.addOnScrollListener(new RecyclerView.q() { // from class: io.intercom.android.sdk.homescreen.HomeFragment.2
                @Override // androidx.recyclerview.widget.RecyclerView.q
                public void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
                    super.onScrolled(recyclerView, i, i2);
                    HomeFragment.this.homePresenter.renderHeaderScrollChange(recyclerView, HomeFragment.this.startLocationY, HomeFragment.this.closeBackground, HomeFragment.this.toolbarContent);
                }
            });
        }
    }

    private void setUpToolbar(Provider<AppConfig> provider) {
        int secondaryColor = provider.get().getSecondaryColor();
        this.toolbar.setBackgroundColor(secondaryColor);
        WallpaperLoader create = WallpaperLoader.create(getContext(), provider);
        this.wallpaperLoader = create;
        this.toolbar.loadWallpaper(create);
        this.toolbar.setBackgroundColor(secondaryColor);
        this.toolbar.updateToolbarColors(provider.get());
        View view = this.toolbarContent;
        view.setPadding(view.getPaddingLeft(), this.toolbarContent.getPaddingTop() + this.statusHeight, this.toolbarContent.getPaddingRight(), this.toolbarContent.getPaddingBottom());
        this.toolbar.updateContent(provider.get());
        animateHeaderIn();
        updateRecyclerViewPosition();
    }

    private void updateRecyclerViewPosition() {
        this.startLocationY = (this.recyclerView.getPaddingTop() + this.toolbar.getContentHeight(this.toolbarContent)) - getResources().getDimensionPixelSize(R.dimen.intercom_home_screen_overlap);
        RecyclerView recyclerView = this.recyclerView;
        recyclerView.setPadding(recyclerView.getPaddingLeft(), this.startLocationY, this.recyclerView.getPaddingRight(), this.recyclerView.getPaddingBottom());
    }

    @Override // io.intercom.android.sdk.conversation.IntercomLinkPresenter.IntercomLinkHost
    public void addBottomPadding(int i) {
    }

    @Override // io.intercom.android.sdk.conversation.IntercomLinkPresenter.IntercomLinkHost
    public boolean isAtBottom() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        try {
            this.listener = (HomeClickListener) context;
        } catch (ClassCastException unused) {
            throw new ClassCastException(context + " must implement ConversationCardClickListener");
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, Bundle bundle) {
        Injector injector = Injector.get();
        this.api = injector.getApi();
        this.appConfigProvider = injector.getAppConfigProvider();
        this.store = injector.getStore();
        this.timeProvider = injector.getTimeProvider();
        this.bus = injector.getBus();
        this.gson = injector.getGson();
        this.metricTracker = injector.getMetricTracker();
        this.userIdentity = injector.getUserIdentity();
        View inflate = layoutInflater.inflate(R.layout.intercom_fragment_home, viewGroup, false);
        this.statusHeight = WindowUtils.getStatusBarHeight(getResources());
        this.toolbar = (HomeToolbar) inflate.findViewById(R.id.intercom_toolbar);
        this.toolbarContent = inflate.findViewById(R.id.toolbar_content_container);
        this.recyclerView = (RecyclerView) inflate.findViewById(R.id.card_list);
        this.closeBackground = inflate.findViewById(R.id.intercom_close_background);
        setUpToolbar(this.appConfigProvider);
        setUpScrollListener();
        setUpCloseButton(this.appConfigProvider.get(), inflate.findViewById(R.id.intercom_home_close_container));
        setUpLinkView(this.appConfigProvider, this.api, inflate, injector.getAppIdentity().appId(), this.userIdentity.getIntercomId());
        setUpCardList(this.appConfigProvider, this.store, this.timeProvider, this.bus, this.gson, this.metricTracker, this.userIdentity);
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.toolbar.closeWallpaperLoader(this.wallpaperLoader);
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        this.store.dispatch(Actions.homeOpened());
        super.onResume();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        this.subscription = this.store.subscribeToChanges(Selectors.INBOX, Selectors.TEAM_PRESENCE, this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        StoreUtils.safeUnsubscribe(this.subscription);
        super.onStop();
    }
}
