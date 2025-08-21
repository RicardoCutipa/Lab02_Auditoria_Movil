package io.intercom.android.sdk.helpcenter.component;

import android.app.Activity;
import android.content.res.ColorStateList;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.databinding.IntercomFragmentHelpCenterBinding;
import io.intercom.android.sdk.helpcenter.collections.CollectionViewState;
import io.intercom.android.sdk.helpcenter.component.HelpCenterUiComponentsKt;
import io.intercom.android.sdk.helpcenter.search.IntercomArticleSearchActivity;
import io.intercom.android.sdk.utilities.ColorUtils;
import io.intercom.android.sdk.utilities.extensions.ViewExtensionsKt;
import io.intercom.android.sdk.views.IntercomShimmerLayout;
import kotlin.Metadata;
import o.cr3;
import o.tu2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a)\u0010\b\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\n\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\n\u0010\u0003\u001a#\u0010\u000f\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lio/intercom/android/sdk/databinding/IntercomFragmentHelpCenterBinding;", "Lo/dd8;", "showLoading", "(Lio/intercom/android/sdk/databinding/IntercomFragmentHelpCenterBinding;)V", "Lio/intercom/android/sdk/helpcenter/collections/CollectionViewState$Error;", "errorState", "Lkotlin/Function0;", "onRetry", "showError", "(Lio/intercom/android/sdk/databinding/IntercomFragmentHelpCenterBinding;Lio/intercom/android/sdk/helpcenter/collections/CollectionViewState$Error;Lo/tu2;)V", "showContent", "Landroid/app/Activity;", "activity", "", "isFromSearchBrowse", "setupBehaviour", "(Lio/intercom/android/sdk/databinding/IntercomFragmentHelpCenterBinding;Landroid/app/Activity;Z)V", "intercom-sdk-base_release"}, k = 2, mv = {1, 5, 1})
/* loaded from: classes5.dex */
public final class HelpCenterUiComponentsKt {
    public static final void setupBehaviour(@NotNull IntercomFragmentHelpCenterBinding intercomFragmentHelpCenterBinding, @NotNull final Activity activity, final boolean z) {
        cr3.f(intercomFragmentHelpCenterBinding, "<this>");
        cr3.f(activity, "activity");
        intercomFragmentHelpCenterBinding.collectionListToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: o.o23
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HelpCenterUiComponentsKt.m488setupBehaviour$lambda2(activity, view);
            }
        });
        intercomFragmentHelpCenterBinding.collectionListToolbar.setOnMenuItemClickListener(new Toolbar.h() { // from class: o.p23
            @Override // androidx.appcompat.widget.Toolbar.h
            public final boolean onMenuItemClick(MenuItem menuItem) {
                boolean m489setupBehaviour$lambda3;
                m489setupBehaviour$lambda3 = HelpCenterUiComponentsKt.m489setupBehaviour$lambda3(activity, z, menuItem);
                return m489setupBehaviour$lambda3;
            }
        });
        intercomFragmentHelpCenterBinding.collectionListRecyclerView.setLayoutManager(new LinearLayoutManager(activity));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: setupBehaviour$lambda-2  reason: not valid java name */
    public static final void m488setupBehaviour$lambda2(Activity activity, View view) {
        cr3.f(activity, "$activity");
        activity.onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: setupBehaviour$lambda-3  reason: not valid java name */
    public static final boolean m489setupBehaviour$lambda3(Activity activity, boolean z, MenuItem menuItem) {
        cr3.f(activity, "$activity");
        if (menuItem.getItemId() == R.id.menu_search) {
            activity.startActivity(IntercomArticleSearchActivity.Companion.buildIntent(activity, z));
            return true;
        }
        return false;
    }

    public static final void showContent(@NotNull IntercomFragmentHelpCenterBinding intercomFragmentHelpCenterBinding) {
        cr3.f(intercomFragmentHelpCenterBinding, "<this>");
        IntercomShimmerLayout intercomShimmerLayout = intercomFragmentHelpCenterBinding.collectionListLoadingView;
        cr3.e(intercomShimmerLayout, "collectionListLoadingView");
        ViewExtensionsKt.hide(intercomShimmerLayout);
        Group group = intercomFragmentHelpCenterBinding.collectionListErrorViews;
        cr3.e(group, "collectionListErrorViews");
        ViewExtensionsKt.hide(group);
        RecyclerView recyclerView = intercomFragmentHelpCenterBinding.collectionListRecyclerView;
        cr3.e(recyclerView, "collectionListRecyclerView");
        ViewExtensionsKt.show(recyclerView);
    }

    public static final void showError(@NotNull IntercomFragmentHelpCenterBinding intercomFragmentHelpCenterBinding, @NotNull CollectionViewState.Error error, @NotNull final tu2 tu2Var) {
        cr3.f(intercomFragmentHelpCenterBinding, "<this>");
        cr3.f(error, "errorState");
        cr3.f(tu2Var, "onRetry");
        IntercomShimmerLayout intercomShimmerLayout = intercomFragmentHelpCenterBinding.collectionListLoadingView;
        cr3.e(intercomShimmerLayout, "collectionListLoadingView");
        ViewExtensionsKt.hide(intercomShimmerLayout);
        RecyclerView recyclerView = intercomFragmentHelpCenterBinding.collectionListRecyclerView;
        cr3.e(recyclerView, "collectionListRecyclerView");
        ViewExtensionsKt.hide(recyclerView);
        Group group = intercomFragmentHelpCenterBinding.collectionListErrorViews;
        cr3.e(group, "collectionListErrorViews");
        ViewExtensionsKt.show(group);
        intercomFragmentHelpCenterBinding.collectionListErrorTextView.setText(error.getErrorString());
        TextView textView = intercomFragmentHelpCenterBinding.collectionListRetryButton;
        textView.setVisibility(error.getRetryButtonVisibility());
        textView.setOnClickListener(new View.OnClickListener() { // from class: o.q23
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HelpCenterUiComponentsKt.m490showError$lambda1$lambda0(tu2.this, view);
            }
        });
        textView.setBackgroundTintList(ColorStateList.valueOf(ColorUtils.buttonBackgroundColorVariant(error.getRetryButtonPrimaryColor())));
        textView.setTextColor(ColorStateList.valueOf(error.getRetryButtonPrimaryColor()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: showError$lambda-1$lambda-0  reason: not valid java name */
    public static final void m490showError$lambda1$lambda0(tu2 tu2Var, View view) {
        cr3.f(tu2Var, "$onRetry");
        tu2Var.invoke();
    }

    public static final void showLoading(@NotNull IntercomFragmentHelpCenterBinding intercomFragmentHelpCenterBinding) {
        cr3.f(intercomFragmentHelpCenterBinding, "<this>");
        RecyclerView recyclerView = intercomFragmentHelpCenterBinding.collectionListRecyclerView;
        cr3.e(recyclerView, "collectionListRecyclerView");
        ViewExtensionsKt.hide(recyclerView);
        Group group = intercomFragmentHelpCenterBinding.collectionListErrorViews;
        cr3.e(group, "collectionListErrorViews");
        ViewExtensionsKt.hide(group);
        IntercomShimmerLayout intercomShimmerLayout = intercomFragmentHelpCenterBinding.collectionListLoadingView;
        cr3.e(intercomShimmerLayout, "collectionListLoadingView");
        ViewExtensionsKt.show(intercomShimmerLayout);
    }
}
