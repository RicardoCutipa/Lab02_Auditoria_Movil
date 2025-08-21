package io.intercom.android.sdk.homescreen;

import android.content.res.ColorStateList;
import android.view.View;
import androidx.core.widget.TextViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import io.intercom.android.sdk.databinding.IntercomShowPreviousConversationCardBinding;
import io.intercom.android.sdk.homescreen.ShowPreviousConversationsCardViewHolder;
import io.intercom.android.sdk.identity.AppConfig;
import io.intercom.android.sdk.utilities.ColorUtils;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lio/intercom/android/sdk/homescreen/ShowPreviousConversationsCardViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lio/intercom/android/sdk/databinding/IntercomShowPreviousConversationCardBinding;", "binding", "Lio/intercom/android/sdk/identity/AppConfig;", "appConfig", "Lio/intercom/android/sdk/homescreen/HomeClickListener;", "homeClickListener", "<init>", "(Lio/intercom/android/sdk/databinding/IntercomShowPreviousConversationCardBinding;Lio/intercom/android/sdk/identity/AppConfig;Lio/intercom/android/sdk/homescreen/HomeClickListener;)V", "Lio/intercom/android/sdk/databinding/IntercomShowPreviousConversationCardBinding;", "getBinding", "()Lio/intercom/android/sdk/databinding/IntercomShowPreviousConversationCardBinding;", "Lio/intercom/android/sdk/identity/AppConfig;", "getAppConfig", "()Lio/intercom/android/sdk/identity/AppConfig;", "Lio/intercom/android/sdk/homescreen/HomeClickListener;", "getHomeClickListener", "()Lio/intercom/android/sdk/homescreen/HomeClickListener;", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1})
/* loaded from: classes5.dex */
public final class ShowPreviousConversationsCardViewHolder extends RecyclerView.a0 {
    @NotNull
    private final AppConfig appConfig;
    @NotNull
    private final IntercomShowPreviousConversationCardBinding binding;
    @NotNull
    private final HomeClickListener homeClickListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShowPreviousConversationsCardViewHolder(@NotNull IntercomShowPreviousConversationCardBinding intercomShowPreviousConversationCardBinding, @NotNull AppConfig appConfig, @NotNull HomeClickListener homeClickListener) {
        super(intercomShowPreviousConversationCardBinding.getRoot());
        cr3.f(intercomShowPreviousConversationCardBinding, "binding");
        cr3.f(appConfig, "appConfig");
        cr3.f(homeClickListener, "homeClickListener");
        this.binding = intercomShowPreviousConversationCardBinding;
        this.appConfig = appConfig;
        this.homeClickListener = homeClickListener;
        ColorUtils.updateInnerBorderColor(getAppConfig(), intercomShowPreviousConversationCardBinding.getRoot());
        TextViewCompat.h(intercomShowPreviousConversationCardBinding.intercomTextviewSeePrevious, ColorStateList.valueOf(getAppConfig().getPrimaryColor()));
        intercomShowPreviousConversationCardBinding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: o.z97
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShowPreviousConversationsCardViewHolder.m506lambda1$lambda0(ShowPreviousConversationsCardViewHolder.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: lambda-1$lambda-0  reason: not valid java name */
    public static final void m506lambda1$lambda0(ShowPreviousConversationsCardViewHolder showPreviousConversationsCardViewHolder, View view) {
        cr3.f(showPreviousConversationsCardViewHolder, "this$0");
        showPreviousConversationsCardViewHolder.getHomeClickListener().onSeePreviousClicked();
    }

    @NotNull
    public final AppConfig getAppConfig() {
        return this.appConfig;
    }

    @NotNull
    public final IntercomShowPreviousConversationCardBinding getBinding() {
        return this.binding;
    }

    @NotNull
    public final HomeClickListener getHomeClickListener() {
        return this.homeClickListener;
    }
}
