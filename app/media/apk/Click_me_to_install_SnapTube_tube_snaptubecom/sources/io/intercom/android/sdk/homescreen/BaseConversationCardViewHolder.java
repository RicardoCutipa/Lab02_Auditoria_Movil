package io.intercom.android.sdk.homescreen;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import io.intercom.android.sdk.Provider;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.identity.AppConfig;
import io.intercom.android.sdk.utilities.ColorUtils;
/* loaded from: classes5.dex */
public abstract class BaseConversationCardViewHolder extends RecyclerView.a0 {
    final Provider<AppConfig> appConfigProvider;
    private HomeClickListener clickListener;
    View.OnClickListener onNewConversationClicked;
    View.OnClickListener onSeePreviousClicked;

    public BaseConversationCardViewHolder(View view, Provider<AppConfig> provider, HomeClickListener homeClickListener) {
        super(view);
        this.onNewConversationClicked = new View.OnClickListener() { // from class: io.intercom.android.sdk.homescreen.BaseConversationCardViewHolder.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                BaseConversationCardViewHolder.this.clickListener.onNewConversationClicked();
            }
        };
        this.onSeePreviousClicked = new View.OnClickListener() { // from class: io.intercom.android.sdk.homescreen.BaseConversationCardViewHolder.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                BaseConversationCardViewHolder.this.clickListener.onSeePreviousClicked();
            }
        };
        this.appConfigProvider = provider;
        this.clickListener = homeClickListener;
    }

    public void applyAllConversationButtonStyle(TextView textView) {
        ColorUtils.setTextColorPrimaryOrBlack(textView, this.appConfigProvider.get());
    }

    public void applyCardBorderStyle(View view) {
        ColorUtils.updateInnerBorderColor(this.appConfigProvider.get(), view);
    }

    public void showOrHideNewConversationButton(TextView textView) {
        int i;
        if (this.appConfigProvider.get().isInboundMessages()) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
    }

    public void updateButtonBackgroundColor(TextView textView, @ColorInt int i) {
        ViewCompat.setBackgroundTintList(textView, ColorStateList.valueOf(i));
    }

    public void updateOlderConversationUnreadState(TextView textView, boolean z) {
        if (z) {
            textView.setCompoundDrawablesWithIntrinsicBounds(ContextCompat.getDrawable(textView.getContext(), R.drawable.intercom_unread_dot), (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }
}
