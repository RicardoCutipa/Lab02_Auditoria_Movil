package io.intercom.android.sdk.blocks.messengercard;

import android.content.Context;
import android.util.AttributeSet;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import com.squareup.otto.Subscribe;
import io.intercom.android.sdk.models.events.CardUpdatedEvent;
import o.fe0;
/* loaded from: classes5.dex */
public class CardWebView extends WebView {
    @Nullable
    private fe0 bus;

    public CardWebView(Context context) {
        super(context);
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        fe0 fe0Var = this.bus;
        if (fe0Var != null) {
            fe0Var.register(this);
        }
    }

    @Subscribe
    public void onCardUpdated(CardUpdatedEvent cardUpdatedEvent) {
        reload();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        fe0 fe0Var = this.bus;
        if (fe0Var != null) {
            fe0Var.unregister(this);
        }
    }

    public void setUp(fe0 fe0Var) {
        this.bus = fe0Var;
    }

    public CardWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CardWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
