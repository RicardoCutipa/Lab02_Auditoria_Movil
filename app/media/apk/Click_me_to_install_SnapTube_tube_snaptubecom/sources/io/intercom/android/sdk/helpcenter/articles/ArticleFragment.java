package io.intercom.android.sdk.helpcenter.articles;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.mbridge.msdk.MBridgeConstans;
import io.intercom.android.sdk.Injector;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.articles.ArticleWebViewClient;
import io.intercom.android.sdk.databinding.IntercomFragmentHelpCenterArticleBinding;
import io.intercom.android.sdk.databinding.IntercomViewHelpCenterTeamHelpBinding;
import io.intercom.android.sdk.helpcenter.api.HelpCenterApi;
import io.intercom.android.sdk.helpcenter.articles.ArticleActivity;
import io.intercom.android.sdk.helpcenter.articles.ArticleFragment;
import io.intercom.android.sdk.helpcenter.articles.ArticleViewModel;
import io.intercom.android.sdk.helpcenter.articles.ArticleViewState;
import io.intercom.android.sdk.helpcenter.component.TeammateHelpKt;
import io.intercom.android.sdk.helpcenter.webview.HelpCenterWebViewInterface;
import io.intercom.android.sdk.utilities.ColorUtils;
import io.intercom.android.sdk.utilities.extensions.ViewExtensionsKt;
import io.intercom.android.sdk.views.IntercomShimmerLayout;
import kotlin.Metadata;
import kotlin.b;
import kotlin.collections.d;
import kotlin.text.StringsKt__StringsKt;
import o.ca8;
import o.cr3;
import o.i14;
import o.k24;
import o.tu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0010\u0010\u0003J!\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010$\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Lio/intercom/android/sdk/helpcenter/articles/ArticleFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Lo/dd8;", "requestData", "subscribeToStates", "Lio/intercom/android/sdk/helpcenter/articles/ArticleViewState$Error;", "error", "renderErrors", "(Lio/intercom/android/sdk/helpcenter/articles/ArticleViewState$Error;)V", "Lio/intercom/android/sdk/helpcenter/articles/ArticleViewState$Content;", "content", "renderContent", "(Lio/intercom/android/sdk/helpcenter/articles/ArticleViewState$Content;)V", "setCookies", "initViews", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lio/intercom/android/sdk/databinding/IntercomFragmentHelpCenterArticleBinding;", "_binding", "Lio/intercom/android/sdk/databinding/IntercomFragmentHelpCenterArticleBinding;", "Lio/intercom/android/sdk/helpcenter/articles/ArticleActivity$ArticleActivityArguments;", "arguments$delegate", "Lo/i14;", "getArguments", "()Lio/intercom/android/sdk/helpcenter/articles/ArticleActivity$ArticleActivityArguments;", "arguments", "Lio/intercom/android/sdk/helpcenter/articles/ArticleViewModel;", "viewModel$delegate", "getViewModel", "()Lio/intercom/android/sdk/helpcenter/articles/ArticleViewModel;", "viewModel", "getBinding", "()Lio/intercom/android/sdk/databinding/IntercomFragmentHelpCenterArticleBinding;", "binding", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1})
/* loaded from: classes5.dex */
public final class ArticleFragment extends Fragment {
    @Nullable
    private IntercomFragmentHelpCenterArticleBinding _binding;
    @NotNull
    private final i14 arguments$delegate;
    @NotNull
    private final i14 viewModel$delegate;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    /* loaded from: classes5.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ArticleViewState.WebViewStatus.values().length];
            iArr[ArticleViewState.WebViewStatus.Idle.ordinal()] = 1;
            iArr[ArticleViewState.WebViewStatus.Loading.ordinal()] = 2;
            iArr[ArticleViewState.WebViewStatus.Ready.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ArticleFragment() {
        super(R.layout.intercom_fragment_help_center_article);
        this.arguments$delegate = b.b(new tu2() { // from class: io.intercom.android.sdk.helpcenter.articles.ArticleFragment$arguments$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final ArticleActivity.ArticleActivityArguments invoke() {
                ArticleActivity.Companion companion = ArticleActivity.Companion;
                Intent intent = ArticleFragment.this.requireActivity().getIntent();
                cr3.e(intent, "requireActivity().intent");
                return companion.getArguments(intent);
            }
        });
        this.viewModel$delegate = b.b(new tu2() { // from class: io.intercom.android.sdk.helpcenter.articles.ArticleFragment$viewModel$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final ArticleViewModel invoke() {
                ArticleActivity.ArticleActivityArguments arguments;
                ArticleActivity.ArticleActivityArguments arguments2;
                ArticleViewModel.Companion companion = ArticleViewModel.Companion;
                FragmentActivity requireActivity = ArticleFragment.this.requireActivity();
                cr3.e(requireActivity, "requireActivity()");
                HelpCenterApi helpCenterApi = Injector.get().getHelpCenterApi();
                cr3.e(helpCenterApi, "get().helpCenterApi");
                String helpCenterUrl = Injector.get().getAppConfigProvider().get().getHelpCenterUrl();
                cr3.e(helpCenterUrl, "get().appConfigProvider.get().helpCenterUrl");
                arguments = ArticleFragment.this.getArguments();
                String metricPlace = arguments.getMetricPlace();
                arguments2 = ArticleFragment.this.getArguments();
                return companion.create(requireActivity, helpCenterApi, helpCenterUrl, metricPlace, arguments2.isFromSearchBrowse());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ArticleActivity.ArticleActivityArguments getArguments() {
        return (ArticleActivity.ArticleActivityArguments) this.arguments$delegate.getValue();
    }

    private final IntercomFragmentHelpCenterArticleBinding getBinding() {
        IntercomFragmentHelpCenterArticleBinding intercomFragmentHelpCenterArticleBinding = this._binding;
        if (intercomFragmentHelpCenterArticleBinding != null) {
            return intercomFragmentHelpCenterArticleBinding;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ArticleViewModel getViewModel() {
        return (ArticleViewModel) this.viewModel$delegate.getValue();
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private final void initViews() {
        this._binding = IntercomFragmentHelpCenterArticleBinding.bind(requireView());
        IntercomFragmentHelpCenterArticleBinding binding = getBinding();
        binding.articleToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: o.zt
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ArticleFragment.m475initViews$lambda10$lambda6(ArticleFragment.this, view);
            }
        });
        binding.articleWebView.getSettings().setJavaScriptEnabled(true);
        binding.articleWebView.addJavascriptInterface(new HelpCenterWebViewInterface(binding.articleWebView, Injector.get().getGson(), Injector.get().getMetricTracker(), Injector.get().getApiProvider().get(), getArguments().isFromSearchBrowse()), "AndroidHost");
        binding.articleReactions.intercomReactionHappy.setOnClickListener(new View.OnClickListener() { // from class: o.au
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ArticleFragment.m476initViews$lambda10$lambda7(ArticleFragment.this, view);
            }
        });
        binding.articleReactions.intercomReactionNeutral.setOnClickListener(new View.OnClickListener() { // from class: o.bu
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ArticleFragment.m477initViews$lambda10$lambda8(ArticleFragment.this, view);
            }
        });
        binding.articleReactions.intercomReactionSad.setOnClickListener(new View.OnClickListener() { // from class: o.cu
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ArticleFragment.m478initViews$lambda10$lambda9(ArticleFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: initViews$lambda-10$lambda-6  reason: not valid java name */
    public static final void m475initViews$lambda10$lambda6(ArticleFragment articleFragment, View view) {
        cr3.f(articleFragment, "this$0");
        FragmentActivity activity = articleFragment.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: initViews$lambda-10$lambda-7  reason: not valid java name */
    public static final void m476initViews$lambda10$lambda7(ArticleFragment articleFragment, View view) {
        cr3.f(articleFragment, "this$0");
        articleFragment.getViewModel().happyReactionTapped();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: initViews$lambda-10$lambda-8  reason: not valid java name */
    public static final void m477initViews$lambda10$lambda8(ArticleFragment articleFragment, View view) {
        cr3.f(articleFragment, "this$0");
        articleFragment.getViewModel().neutralReactionTapped();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: initViews$lambda-10$lambda-9  reason: not valid java name */
    public static final void m478initViews$lambda10$lambda9(ArticleFragment articleFragment, View view) {
        cr3.f(articleFragment, "this$0");
        articleFragment.getViewModel().sadReactionTapped();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void renderContent(ArticleViewState.Content content) {
        IntercomFragmentHelpCenterArticleBinding binding = getBinding();
        Group group = binding.articleErrorViews;
        cr3.e(group, "articleErrorViews");
        ViewExtensionsKt.hide(group);
        binding.articleReactions.getRoot().setVisibility(content.getReactionState().getReactionComponentVisibility());
        binding.articleTeamHelp.getRoot().setVisibility(content.getReactionState().getReactionComponentVisibility());
        int i = WhenMappings.$EnumSwitchMapping$0[content.getWebViewStatus().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    IntercomShimmerLayout intercomShimmerLayout = binding.articleLoadingView;
                    cr3.e(intercomShimmerLayout, "articleLoadingView");
                    ViewExtensionsKt.hide(intercomShimmerLayout);
                    LinearLayout linearLayout = binding.articleContents;
                    cr3.e(linearLayout, "articleContents");
                    ViewExtensionsKt.show(linearLayout);
                    binding.articleWebView.evaluateJavascript("window.alexandriaArticleContentId", new ValueCallback() { // from class: o.du
                        @Override // android.webkit.ValueCallback
                        public final void onReceiveValue(Object obj) {
                            ArticleFragment.m479renderContent$lambda4$lambda3(ArticleFragment.this, (String) obj);
                        }
                    });
                }
            } else {
                IntercomShimmerLayout intercomShimmerLayout2 = binding.articleLoadingView;
                cr3.e(intercomShimmerLayout2, "articleLoadingView");
                ViewExtensionsKt.show(intercomShimmerLayout2);
                LinearLayout linearLayout2 = binding.articleContents;
                cr3.e(linearLayout2, "articleContents");
                ViewExtensionsKt.hide(linearLayout2);
            }
        } else {
            IntercomShimmerLayout intercomShimmerLayout3 = binding.articleLoadingView;
            cr3.e(intercomShimmerLayout3, "articleLoadingView");
            ViewExtensionsKt.show(intercomShimmerLayout3);
            LinearLayout linearLayout3 = binding.articleContents;
            cr3.e(linearLayout3, "articleContents");
            ViewExtensionsKt.hide(linearLayout3);
            binding.articleWebView.setWebViewClient(new ArticleWebViewClient(content.getArticleUrl(), getViewModel(), Injector.get().getAppConfigProvider().get().getHelpCenterUrls()));
            setCookies();
            binding.articleWebView.loadUrl(content.getArticleUrl(), d.j(ca8.a("MobileClientDisplayType", "AndroidIntercomHeaderless"), ca8.a("MobileClient", "AndroidIntercomWebView"), ca8.a("MobileClientReactionsHidden", "true")));
        }
        binding.articleTeamHelp.getRoot().setVisibility(content.getReactionState().getTeamHelpVisibility());
        IntercomViewHelpCenterTeamHelpBinding intercomViewHelpCenterTeamHelpBinding = binding.articleTeamHelp;
        cr3.e(intercomViewHelpCenterTeamHelpBinding, "articleTeamHelp");
        TeammateHelpKt.renderTeamPresence(intercomViewHelpCenterTeamHelpBinding, content.getTeamPresenceState());
        if (content.getReactionState().getShouldScrollToBottom()) {
            binding.articleReactions.motionLayout.setTransitionListener(new ArticleFragment$renderContent$1$2(binding));
        }
        binding.articleReactions.motionLayout.p1(content.getReactionState().getTransitionState());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: renderContent$lambda-4$lambda-3  reason: not valid java name */
    public static final void m479renderContent$lambda4$lambda3(ArticleFragment articleFragment, String str) {
        cr3.f(articleFragment, "this$0");
        ArticleViewModel viewModel = articleFragment.getViewModel();
        cr3.e(str, "value");
        viewModel.articleContentIdFetched(StringsKt__StringsKt.u0(str, "\""));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void renderErrors(ArticleViewState.Error error) {
        IntercomFragmentHelpCenterArticleBinding binding = getBinding();
        IntercomShimmerLayout intercomShimmerLayout = binding.articleLoadingView;
        cr3.e(intercomShimmerLayout, "articleLoadingView");
        ViewExtensionsKt.hide(intercomShimmerLayout);
        LinearLayout linearLayout = binding.articleContents;
        cr3.e(linearLayout, "articleContents");
        ViewExtensionsKt.hide(linearLayout);
        TextView textView = binding.articleErrorTextView;
        cr3.e(textView, "articleErrorTextView");
        ViewExtensionsKt.show(textView);
        binding.articleErrorTextView.setText(error.getMessage());
        TextView textView2 = binding.articleRetryButton;
        textView2.setVisibility(error.getRetryButtonVisibility());
        textView2.setOnClickListener(new View.OnClickListener() { // from class: o.yt
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ArticleFragment.m480renderErrors$lambda2$lambda1$lambda0(ArticleFragment.this, view);
            }
        });
        textView2.setBackgroundTintList(ColorStateList.valueOf(ColorUtils.buttonBackgroundColorVariant(error.getRetryButtonPrimaryColor())));
        textView2.setTextColor(error.getRetryButtonPrimaryColor());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: renderErrors$lambda-2$lambda-1$lambda-0  reason: not valid java name */
    public static final void m480renderErrors$lambda2$lambda1$lambda0(ArticleFragment articleFragment, View view) {
        cr3.f(articleFragment, "this$0");
        articleFragment.requestData();
    }

    private final void requestData() {
        getViewModel().fragmentLoaded(getArguments().getArticleId());
    }

    private final void setCookies() {
        Injector injector = Injector.get();
        String o2 = cr3.o("intercom-session-", injector.getAppIdentity().appId());
        String encryptedUserId = injector.getUserIdentity().getEncryptedUserId();
        cr3.e(encryptedUserId, "userIdentity.encryptedUserId");
        CookieManager cookieManager = CookieManager.getInstance();
        String helpCenterUrl = injector.getAppConfigProvider().get().getHelpCenterUrl();
        cookieManager.setCookie(helpCenterUrl, o2 + '=' + encryptedUserId);
    }

    private final void subscribeToStates() {
        k24.a(this).f(new ArticleFragment$subscribeToStates$1(this, null));
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        initViews();
        subscribeToStates();
        requestData();
    }
}
