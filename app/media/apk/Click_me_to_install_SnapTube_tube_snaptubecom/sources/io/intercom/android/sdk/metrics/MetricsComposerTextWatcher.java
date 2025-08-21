package io.intercom.android.sdk.metrics;

import android.text.Editable;
import android.text.TextUtils;
import io.intercom.android.sdk.utilities.SimpleTextWatcher;
/* loaded from: classes5.dex */
public class MetricsComposerTextWatcher extends SimpleTextWatcher {
    private final String closedConversationId;
    private String conversationId;
    private boolean hasTrackedEvent;
    private final MetricTracker metricTracker;

    public MetricsComposerTextWatcher(MetricTracker metricTracker, String str) {
        this.metricTracker = metricTracker;
        this.closedConversationId = str;
    }

    @Override // io.intercom.android.sdk.utilities.SimpleTextWatcher, android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (!this.hasTrackedEvent && editable.length() != 0) {
            if (TextUtils.isEmpty(this.conversationId)) {
                if (TextUtils.isEmpty(this.closedConversationId)) {
                    this.metricTracker.typeInNewConversation();
                } else {
                    this.metricTracker.typeInNewFollowUpConversation(this.closedConversationId);
                }
            } else {
                this.metricTracker.typeInConversation(this.conversationId);
            }
            this.hasTrackedEvent = true;
        }
    }

    public void reset() {
        this.hasTrackedEvent = false;
    }

    public void setConversationId(String str) {
        this.conversationId = str;
    }
}
