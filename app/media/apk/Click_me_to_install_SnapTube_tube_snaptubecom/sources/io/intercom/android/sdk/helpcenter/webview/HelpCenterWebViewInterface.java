package io.intercom.android.sdk.helpcenter.webview;

import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.intercom.android.sdk.api.Api;
import io.intercom.android.sdk.helpcenter.utils.ConstantsKt;
import io.intercom.android.sdk.helpcenter.webview.HelpCenterWebViewInterface;
import io.intercom.android.sdk.metrics.MetricTracker;
import java.util.HashMap;
import java.util.Map;
import o.b03;
/* loaded from: classes5.dex */
public class HelpCenterWebViewInterface {
    public static final String METRIC_EVENT = "METRIC_EVENT";
    public static final String TRACK_REACTION = "TRACK_REACTION";
    private final Api api;
    private final b03 gson;
    private final boolean isFromSearchBrowse;
    private final MetricTracker metricTracker;
    private final WebView webView;

    public HelpCenterWebViewInterface(WebView webView, b03 b03Var, MetricTracker metricTracker, Api api, boolean z) {
        this.webView = webView;
        this.gson = b03Var;
        this.metricTracker = metricTracker;
        this.api = api;
        this.isFromSearchBrowse = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleAction$0(Map map) {
        String str = (String) map.get("action");
        String str2 = (String) map.get("object");
        String str3 = (String) map.get("place");
        HashMap hashMap = new HashMap();
        if (map.get(TtmlNode.TAG_METADATA) instanceof Map) {
            hashMap.putAll((Map) map.get(TtmlNode.TAG_METADATA));
        }
        if (this.isFromSearchBrowse) {
            hashMap.put(ConstantsKt.KEY_ARTICLE_SOURCE, "search_browse");
        }
        this.metricTracker.educateWebviewMetric(str, str2, str3, hashMap, MetricTracker.Context.FROM_HELP_CENTER_WEBVIEW);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleAction$1(Map map) {
        Double d = (Double) map.get("article_id");
        Double d2 = (Double) map.get("article_content_id");
        Double d3 = (Double) map.get("reaction_index");
        if (d != null && d2 != null && d3 != null) {
            this.api.reactToLink(String.valueOf(d.intValue()), String.valueOf(d2.intValue()), d3.intValue(), true);
        }
    }

    @JavascriptInterface
    public void handleAction(String str) {
        HelpCenterWebViewAction helpCenterWebViewAction = (HelpCenterWebViewAction) this.gson.k(str, HelpCenterWebViewAction.class);
        String type = helpCenterWebViewAction.getType();
        final Map<String, Object> value = helpCenterWebViewAction.getValue();
        if (type != null && value != null) {
            if (!type.equals(TRACK_REACTION)) {
                if (type.equals(METRIC_EVENT)) {
                    this.webView.post(new Runnable() { // from class: o.r23
                        @Override // java.lang.Runnable
                        public final void run() {
                            HelpCenterWebViewInterface.this.lambda$handleAction$0(value);
                        }
                    });
                    return;
                }
                return;
            }
            this.webView.post(new Runnable() { // from class: o.s23
                @Override // java.lang.Runnable
                public final void run() {
                    HelpCenterWebViewInterface.this.lambda$handleAction$1(value);
                }
            });
        }
    }
}
