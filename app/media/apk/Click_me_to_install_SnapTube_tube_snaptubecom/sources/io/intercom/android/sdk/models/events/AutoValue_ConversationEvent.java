package io.intercom.android.sdk.models.events;

import io.intercom.android.sdk.models.Conversation;
/* loaded from: classes5.dex */
final class AutoValue_ConversationEvent extends ConversationEvent {
    private final boolean attributeUpdated;
    private final Conversation response;

    public AutoValue_ConversationEvent(Conversation conversation, boolean z) {
        if (conversation != null) {
            this.response = conversation;
            this.attributeUpdated = z;
            return;
        }
        throw new NullPointerException("Null response");
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConversationEvent)) {
            return false;
        }
        ConversationEvent conversationEvent = (ConversationEvent) obj;
        if (this.response.equals(conversationEvent.getResponse()) && this.attributeUpdated == conversationEvent.isAttributeUpdated()) {
            return true;
        }
        return false;
    }

    @Override // io.intercom.android.sdk.models.events.ConversationEvent
    public Conversation getResponse() {
        return this.response;
    }

    public int hashCode() {
        int i;
        int hashCode = (this.response.hashCode() ^ 1000003) * 1000003;
        if (this.attributeUpdated) {
            i = 1231;
        } else {
            i = 1237;
        }
        return hashCode ^ i;
    }

    @Override // io.intercom.android.sdk.models.events.ConversationEvent
    public boolean isAttributeUpdated() {
        return this.attributeUpdated;
    }

    public String toString() {
        return "ConversationEvent{response=" + this.response + ", attributeUpdated=" + this.attributeUpdated + "}";
    }
}
