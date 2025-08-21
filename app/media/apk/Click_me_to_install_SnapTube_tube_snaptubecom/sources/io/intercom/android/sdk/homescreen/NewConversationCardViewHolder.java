package io.intercom.android.sdk.homescreen;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import io.intercom.android.sdk.Provider;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.databinding.IntercomNewConversationCardAvatarsBinding;
import io.intercom.android.sdk.databinding.IntercomNewConversationCardBinding;
import io.intercom.android.sdk.homescreen.CardState;
import io.intercom.android.sdk.homescreen.NewConversationCardViewHolder;
import io.intercom.android.sdk.identity.AppConfig;
import io.intercom.android.sdk.models.TeamPresence;
import io.intercom.android.sdk.utilities.BackgroundUtils;
import io.intercom.android.sdk.utilities.ColorUtils;
import io.intercom.android.sdk.utilities.FontUtils;
import io.intercom.android.sdk.utilities.extensions.ViewExtensionsKt;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u000fJ\u001d\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001d\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lio/intercom/android/sdk/homescreen/NewConversationCardViewHolder;", "Lio/intercom/android/sdk/homescreen/BaseConversationCardViewHolder;", "Landroid/view/View;", "itemView", "Lio/intercom/android/sdk/Provider;", "Lio/intercom/android/sdk/identity/AppConfig;", "appConfigProvider", "Lio/intercom/android/sdk/homescreen/HomeClickListener;", "clickListener", "<init>", "(Landroid/view/View;Lio/intercom/android/sdk/Provider;Lio/intercom/android/sdk/homescreen/HomeClickListener;)V", "Landroid/widget/TextView;", "newConversationCardExpectationHours", "Lo/dd8;", "applyExpectationHoursDrawableStyle", "(Landroid/widget/TextView;)V", "newConversationButton", "applyNewConversationButtonFilled", "applyNewConversationButtonOutlined", "Lio/intercom/android/sdk/models/TeamPresence;", "teamPresence", "Lio/intercom/android/sdk/homescreen/CardState$NewConversationCard;", "newConversationCard", "bind", "(Lio/intercom/android/sdk/models/TeamPresence;Lio/intercom/android/sdk/homescreen/CardState$NewConversationCard;)V", "Lio/intercom/android/sdk/homescreen/HomeClickListener;", "getClickListener", "()Lio/intercom/android/sdk/homescreen/HomeClickListener;", "Lio/intercom/android/sdk/databinding/IntercomNewConversationCardBinding;", "binding", "Lio/intercom/android/sdk/databinding/IntercomNewConversationCardBinding;", "getBinding", "()Lio/intercom/android/sdk/databinding/IntercomNewConversationCardBinding;", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1})
/* loaded from: classes5.dex */
public final class NewConversationCardViewHolder extends BaseConversationCardViewHolder {
    @NotNull
    private final IntercomNewConversationCardBinding binding;
    @NotNull
    private final HomeClickListener clickListener;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    /* loaded from: classes5.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CardState.NewConversationCard.NewConversationButtonStyle.values().length];
            iArr[CardState.NewConversationCard.NewConversationButtonStyle.FILLED.ordinal()] = 1;
            iArr[CardState.NewConversationCard.NewConversationButtonStyle.OUTLINE.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewConversationCardViewHolder(@NotNull View view, @NotNull Provider<AppConfig> provider, @NotNull HomeClickListener homeClickListener) {
        super(view, provider, homeClickListener);
        cr3.f(view, "itemView");
        cr3.f(provider, "appConfigProvider");
        cr3.f(homeClickListener, "clickListener");
        this.clickListener = homeClickListener;
        IntercomNewConversationCardBinding bind = IntercomNewConversationCardBinding.bind(view);
        cr3.e(bind, "bind(itemView)");
        this.binding = bind;
    }

    private final void applyExpectationHoursDrawableStyle(TextView textView) {
        ColorUtils.updateLeftDrawableColor(textView, ColorUtils.primaryOrDarkColor(textView.getContext(), this.appConfigProvider.get()));
    }

    private final void applyNewConversationButtonFilled(TextView textView) {
        FontUtils.setRobotoMediumTypeface(textView);
        updateButtonBackgroundColor(textView, this.appConfigProvider.get().getPrimaryColor());
        int whiteOrDarkColor = ColorUtils.whiteOrDarkColor(textView.getContext(), this.appConfigProvider.get().primaryColorRenderDarkText());
        textView.setTextColor(whiteOrDarkColor);
        ColorUtils.updateLeftDrawableColor(textView, whiteOrDarkColor);
    }

    private final void applyNewConversationButtonOutlined(TextView textView) {
        FontUtils.setRobotoMediumTypeface(textView);
        AppConfig appConfig = this.appConfigProvider.get();
        int primaryColor = appConfig.getPrimaryColor();
        Context context = textView.getContext();
        if (appConfig.primaryColorRenderDarkText()) {
            updateButtonBackgroundColor(textView, primaryColor);
        } else {
            BackgroundUtils.setRippleButtonStroke(context, textView.getBackground(), R.id.background, primaryColor);
        }
        int primaryOrDarkColor = ColorUtils.primaryOrDarkColor(context, appConfig);
        ColorUtils.updateLeftDrawableColor(textView, primaryOrDarkColor);
        textView.setTextColor(primaryOrDarkColor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bind$lambda-2$lambda-0  reason: not valid java name */
    public static final void m504bind$lambda2$lambda0(NewConversationCardViewHolder newConversationCardViewHolder, View view) {
        cr3.f(newConversationCardViewHolder, "this$0");
        newConversationCardViewHolder.getClickListener().onNewConversationClicked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bind$lambda-2$lambda-1  reason: not valid java name */
    public static final void m505bind$lambda2$lambda1(NewConversationCardViewHolder newConversationCardViewHolder, View view) {
        cr3.f(newConversationCardViewHolder, "this$0");
        newConversationCardViewHolder.getClickListener().onSeePreviousClicked();
    }

    public final void bind(@NotNull TeamPresence teamPresence, @NotNull CardState.NewConversationCard newConversationCard) {
        cr3.f(teamPresence, "teamPresence");
        cr3.f(newConversationCard, "newConversationCard");
        applyCardBorderStyle(this.itemView);
        IntercomNewConversationCardBinding intercomNewConversationCardBinding = this.binding;
        CardState.NewConversationCard.ExpectedResponseDelay expectedResponseDelay = newConversationCard.getExpectedResponseDelay();
        if (expectedResponseDelay instanceof CardState.NewConversationCard.BotExpectedResponseDelay) {
            intercomNewConversationCardBinding.botExpectationTitle.setText(((CardState.NewConversationCard.BotExpectedResponseDelay) newConversationCard.getExpectedResponseDelay()).getHeader());
        } else if (expectedResponseDelay instanceof CardState.NewConversationCard.TeammateExpectedResponseDelay) {
            intercomNewConversationCardBinding.newConversationCardExpectationTitle.setText(((CardState.NewConversationCard.TeammateExpectedResponseDelay) newConversationCard.getExpectedResponseDelay()).getHeader());
            String expectedResponseDelayDetails = teamPresence.getExpectedResponseDelayDetails();
            cr3.e(expectedResponseDelayDetails, "teamPresence.expectedResponseDelayDetails");
            if (expectedResponseDelayDetails.length() == 0) {
                TextView textView = intercomNewConversationCardBinding.newConversationCardExpectationHours;
                cr3.e(textView, "newConversationCardExpectationHours");
                ViewExtensionsKt.hide(textView);
            } else {
                intercomNewConversationCardBinding.newConversationCardExpectationHours.setText(teamPresence.getExpectedResponseDelayDetails());
                TextView textView2 = intercomNewConversationCardBinding.newConversationCardExpectationHours;
                cr3.e(textView2, "newConversationCardExpectationHours");
                applyExpectationHoursDrawableStyle(textView2);
            }
        }
        IntercomNewConversationCardAvatarsBinding intercomNewConversationCardAvatarsBinding = intercomNewConversationCardBinding.newConversationCardAvatars;
        cr3.e(intercomNewConversationCardAvatarsBinding, "newConversationCardAvatars");
        NewConversationCardViewHolderKt.renderTeamPresence(intercomNewConversationCardAvatarsBinding, teamPresence);
        intercomNewConversationCardBinding.newConversationButton.setOnClickListener(new View.OnClickListener() { // from class: o.g45
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NewConversationCardViewHolder.m504bind$lambda2$lambda0(NewConversationCardViewHolder.this, view);
            }
        });
        if (newConversationCard.getHasOlderConversations()) {
            Group group = intercomNewConversationCardBinding.seeAllLayout;
            cr3.e(group, "seeAllLayout");
            ViewExtensionsKt.show(group);
            intercomNewConversationCardBinding.newConversationSeePrevious.setOnClickListener(new View.OnClickListener() { // from class: o.h45
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    NewConversationCardViewHolder.m505bind$lambda2$lambda1(NewConversationCardViewHolder.this, view);
                }
            });
            ColorUtils.setTextColorPrimaryOrDark(intercomNewConversationCardBinding.newConversationSeePrevious, this.appConfigProvider.get());
            updateOlderConversationUnreadState(intercomNewConversationCardBinding.newConversationSeePrevious, newConversationCard.getHasOlderUnreadConversations());
        } else {
            Group group2 = intercomNewConversationCardBinding.seeAllLayout;
            cr3.e(group2, "seeAllLayout");
            ViewExtensionsKt.hide(group2);
        }
        if (newConversationCard.getAreTeammateElementsVisible()) {
            Group group3 = intercomNewConversationCardBinding.newConversationTeammateElements;
            cr3.e(group3, "newConversationTeammateElements");
            ViewExtensionsKt.show(group3);
            TextView textView3 = intercomNewConversationCardBinding.botExpectationTitle;
            cr3.e(textView3, "botExpectationTitle");
            ViewExtensionsKt.hide(textView3);
        } else {
            Group group4 = intercomNewConversationCardBinding.newConversationTeammateElements;
            cr3.e(group4, "newConversationTeammateElements");
            ViewExtensionsKt.hide(group4);
            TextView textView4 = intercomNewConversationCardBinding.botExpectationTitle;
            cr3.e(textView4, "botExpectationTitle");
            ViewExtensionsKt.show(textView4);
        }
        intercomNewConversationCardBinding.newConversationCardTitle.setText(newConversationCard.getCardTitle());
        intercomNewConversationCardBinding.newConversationButton.setText(newConversationCard.getStartConversationButtonText());
        intercomNewConversationCardBinding.newConversationButton.setCompoundDrawablesRelativeWithIntrinsicBounds(newConversationCard.getStartConversationButtonIcon(), 0, 0, 0);
        int i = WhenMappings.$EnumSwitchMapping$0[newConversationCard.getNewConversationButtonStyle().ordinal()];
        if (i != 1) {
            if (i == 2) {
                TextView textView5 = intercomNewConversationCardBinding.newConversationButton;
                cr3.e(textView5, "newConversationButton");
                applyNewConversationButtonOutlined(textView5);
                return;
            }
            return;
        }
        TextView textView6 = intercomNewConversationCardBinding.newConversationButton;
        cr3.e(textView6, "newConversationButton");
        applyNewConversationButtonFilled(textView6);
    }

    @NotNull
    public final IntercomNewConversationCardBinding getBinding() {
        return this.binding;
    }

    @NotNull
    public final HomeClickListener getClickListener() {
        return this.clickListener;
    }
}
