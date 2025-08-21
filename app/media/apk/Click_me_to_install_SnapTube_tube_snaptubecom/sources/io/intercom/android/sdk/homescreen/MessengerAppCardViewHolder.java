package io.intercom.android.sdk.homescreen;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.recyclerview.widget.RecyclerView;
import io.intercom.android.sdk.Provider;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.blocks.messengercard.CardWebView;
import io.intercom.android.sdk.blocks.messengercard.MessengerCardWebViewPresenter;
import io.intercom.android.sdk.identity.AppConfig;
import io.intercom.android.sdk.metrics.MetricTracker;
import io.intercom.android.sdk.utilities.ColorUtils;
import o.b03;
import o.fe0;
/* loaded from: classes5.dex */
public class MessengerAppCardViewHolder extends RecyclerView.a0 {
    private final Activity activity;
    private final Provider<AppConfig> appConfigProvider;
    private final fe0 bus;
    private final b03 gson;
    private final ProgressBar loadingView;
    private final MetricTracker metricTracker;
    private final CardWebView webView;

    public MessengerAppCardViewHolder(View view, fe0 fe0Var, Provider<AppConfig> provider, b03 b03Var, MetricTracker metricTracker, Activity activity) {
        super(view);
        CardWebView createCardWebView = MessengerCardWebViewPresenter.createCardWebView(view.getContext());
        this.webView = createCardWebView;
        ((FrameLayout) view).addView(createCardWebView);
        createCardWebView.setLayoutParams(new FrameLayout.LayoutParams(-1, createCardWebView.getResources().getDimensionPixelSize(R.dimen.intercom_home_app_card_min_height)));
        this.loadingView = (ProgressBar) view.findViewById(R.id.loading_view);
        this.bus = fe0Var;
        this.appConfigProvider = provider;
        this.gson = b03Var;
        this.metricTracker = metricTracker;
        this.activity = activity;
        ColorUtils.updateInnerBorderColor(provider.get(), (FrameLayout) view.findViewById(R.id.messenger_card_layout));
    }

    public void bindCard(String str) {
        int primaryOrDarkColor = ColorUtils.primaryOrDarkColor(this.webView.getContext(), this.appConfigProvider.get());
        CardWebView cardWebView = this.webView;
        new MessengerCardWebViewPresenter(cardWebView, this.loadingView, str, this.bus, primaryOrDarkColor, this.gson, this.metricTracker, cardWebView.getContext().getCacheDir(), "", true, this.activity).setUpWebView();
        if (!TextUtils.isEmpty(str)) {
            this.webView.loadUrl(str);
        }
    }
}
