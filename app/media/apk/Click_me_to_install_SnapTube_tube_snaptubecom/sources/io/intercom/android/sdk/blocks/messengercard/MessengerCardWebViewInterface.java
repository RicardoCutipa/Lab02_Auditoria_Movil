package io.intercom.android.sdk.blocks.messengercard;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.appcompat.app.AlertDialog;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.ads.mraid.SnapAdConstants;
import io.intercom.android.sdk.activities.IntercomSheetActivity;
import io.intercom.android.sdk.helpcenter.articles.ArticleActivity;
import io.intercom.android.sdk.helpcenter.collections.IntercomHelpCenterActivity;
import io.intercom.android.sdk.metrics.MetricTracker;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import o.b03;
/* loaded from: classes5.dex */
class MessengerCardWebViewInterface {
    private static final String HEIGHT_CHANGE_EVENT = "HEIGHT_CHANGE_EVENT";
    private static final String INPUT_TEXT = "INPUT_TEXT";
    private static final Double MESSENGER_APP_ID_ARTICLE_SEARCH = Double.valueOf(27.0d);
    private static final String METRIC_EVENT = "METRIC_EVENT";
    private static final String OPEN_SHEET = "OPEN_SHEET";
    private static final String OPEN_URL = "OPEN_URL";
    private final Activity activity;
    private final String conversationId;
    private final b03 gson;
    private final Boolean isHomescreen;
    private final View loadingView;
    private final MetricTracker metricTracker;
    private final int primaryColor;
    private final WebView webView;

    public MessengerCardWebViewInterface(WebView webView, View view, b03 b03Var, @ColorInt int i, MetricTracker metricTracker, String str, boolean z, Activity activity) {
        this.webView = webView;
        this.loadingView = view;
        this.gson = b03Var;
        this.primaryColor = i;
        this.metricTracker = metricTracker;
        this.conversationId = str;
        this.isHomescreen = Boolean.valueOf(z);
        this.activity = activity;
    }

    private void displayArticle(String str, Context context) {
        String str2;
        if (this.isHomescreen.booleanValue()) {
            str2 = MetricTracker.Place.MESSENGER_HOME_APP;
        } else {
            str2 = "conversation";
        }
        context.startActivity(ArticleActivity.buildIntent(context, new ArticleActivity.ArticleActivityArguments(str, str2)));
    }

    private String getStringFromMap(Map<String, Object> map, String str) {
        if (map.containsKey(str)) {
            return String.valueOf(map.get(str));
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openSheet(Map<String, Object> map, Context context) {
        Map<String, Object> hashMap;
        String str = (String) map.get("url");
        if (map.containsKey(SnapAdConstants.KEY_PARAMS)) {
            hashMap = (Map) map.get(SnapAdConstants.KEY_PARAMS);
        } else {
            hashMap = new HashMap<>();
        }
        String stringFromMap = getStringFromMap(hashMap, "uri");
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(stringFromMap)) {
            if ("article-link".equals(getStringFromMap(hashMap, "action_id")) && hashMap.containsKey("values")) {
                String stringFromMap2 = getStringFromMap((Map) hashMap.get("values"), "article_id");
                if (!TextUtils.isEmpty(stringFromMap2)) {
                    displayArticle(stringFromMap2, context);
                    return;
                }
            }
            context.startActivity(IntercomSheetActivity.buildIntent(context, str, hashMap, stringFromMap, this.conversationId));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openUrl(Map<String, Object> map, Context context) {
        context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse((String) map.get("url"))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showTextInputDialog(Map<String, Object> map, Context context) {
        AlertDialog create = new MessengerCardAlertDialogBuilder(context, map, this.primaryColor, this.webView).create();
        create.show();
        create.getWindow().setSoftInputMode(5);
        create.getButton(-2).setTextColor(this.primaryColor);
        create.getButton(-1).setTextColor(this.primaryColor);
    }

    @JavascriptInterface
    public void handleAction(String str) {
        final MessengerCardWebViewAction messengerCardWebViewAction = (MessengerCardWebViewAction) this.gson.k(str, MessengerCardWebViewAction.class);
        final Map<String, Object> payload = messengerCardWebViewAction.getPayload();
        String type = messengerCardWebViewAction.getType();
        if (type != null && payload != null) {
            char c = 65535;
            switch (type.hashCode()) {
                case 279273946:
                    if (type.equals(OPEN_URL)) {
                        c = 0;
                        break;
                    }
                    break;
                case 387980611:
                    if (type.equals(HEIGHT_CHANGE_EVENT)) {
                        c = 1;
                        break;
                    }
                    break;
                case 899662635:
                    if (type.equals("METRIC_EVENT")) {
                        c = 2;
                        break;
                    }
                    break;
                case 1901318306:
                    if (type.equals(INPUT_TEXT)) {
                        c = 3;
                        break;
                    }
                    break;
                case 2092140298:
                    if (type.equals(OPEN_SHEET)) {
                        c = 4;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    this.webView.post(new Runnable() { // from class: io.intercom.android.sdk.blocks.messengercard.MessengerCardWebViewInterface.1
                        @Override // java.lang.Runnable
                        public void run() {
                            MessengerCardWebViewInterface messengerCardWebViewInterface = MessengerCardWebViewInterface.this;
                            messengerCardWebViewInterface.openUrl(payload, messengerCardWebViewInterface.activity);
                        }
                    });
                    return;
                case 1:
                    if (this.loadingView.getVisibility() == 0) {
                        this.webView.post(new Runnable() { // from class: io.intercom.android.sdk.blocks.messengercard.MessengerCardWebViewInterface.4
                            @Override // java.lang.Runnable
                            public void run() {
                                MessengerCardWebViewInterface.this.loadingView.setVisibility(8);
                                MessengerCardWebViewInterface.this.webView.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
                            }
                        });
                        return;
                    }
                    return;
                case 2:
                    this.webView.post(new Runnable() { // from class: io.intercom.android.sdk.blocks.messengercard.MessengerCardWebViewInterface.5
                        @Override // java.lang.Runnable
                        public void run() {
                            Map<String, Object> map;
                            Map<String, Object> payload2 = messengerCardWebViewAction.getPayload();
                            String str2 = (String) payload2.get("action");
                            String str3 = (String) payload2.get("object");
                            String str4 = (String) payload2.get("place");
                            if (payload2.get(TtmlNode.TAG_METADATA) instanceof Map) {
                                map = (Map) payload2.get(TtmlNode.TAG_METADATA);
                            } else {
                                map = null;
                            }
                            MessengerCardWebViewInterface.this.metricTracker.messengerCardWebViewEvent(str2, str3, str4, map, MessengerCardWebViewInterface.this.isHomescreen.booleanValue());
                        }
                    });
                    return;
                case 3:
                    this.webView.post(new Runnable() { // from class: io.intercom.android.sdk.blocks.messengercard.MessengerCardWebViewInterface.3
                        @Override // java.lang.Runnable
                        public void run() {
                            if (MessengerCardWebViewInterface.MESSENGER_APP_ID_ARTICLE_SEARCH.equals((Double) payload.get("messengerAppId"))) {
                                MessengerCardWebViewInterface.this.webView.getContext().startActivity(IntercomHelpCenterActivity.buildIntent(MessengerCardWebViewInterface.this.webView.getContext(), Collections.emptyList(), MetricTracker.Place.LEGACY_ARTICLE_SEARCH_APP));
                                return;
                            }
                            MessengerCardWebViewInterface messengerCardWebViewInterface = MessengerCardWebViewInterface.this;
                            messengerCardWebViewInterface.showTextInputDialog(payload, messengerCardWebViewInterface.activity);
                        }
                    });
                    return;
                case 4:
                    this.webView.post(new Runnable() { // from class: io.intercom.android.sdk.blocks.messengercard.MessengerCardWebViewInterface.2
                        @Override // java.lang.Runnable
                        public void run() {
                            MessengerCardWebViewInterface messengerCardWebViewInterface = MessengerCardWebViewInterface.this;
                            messengerCardWebViewInterface.openSheet(payload, messengerCardWebViewInterface.activity);
                        }
                    });
                    return;
                default:
                    return;
            }
        }
    }
}
