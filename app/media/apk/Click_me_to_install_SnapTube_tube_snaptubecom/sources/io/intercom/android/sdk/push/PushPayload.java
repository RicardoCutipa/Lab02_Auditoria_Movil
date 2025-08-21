package io.intercom.android.sdk.push;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.intercom.android.sdk.Intercom;
@AutoValue
/* loaded from: classes5.dex */
public abstract class PushPayload {
    private static final String MESSAGE_TYPE = "message";
    private static final String PUSH_ONLY = "push_only";

    public static PushPayload create(@Nullable Bundle bundle) {
        if (bundle == null) {
            return create(Bundle.EMPTY);
        }
        return new AutoValue_PushPayload(stringOrEmpty(bundle, "conversation_id"), stringOrEmpty(bundle, "message"), stringOrEmpty(bundle, "body"), stringOrEmpty(bundle, "author_name"), stringOrEmpty(bundle, CampaignEx.JSON_KEY_IMAGE_URL), stringOrEmpty(bundle, "app_name"), stringOrEmpty(bundle, "receiver"), stringOrEmpty(bundle, "conversation_part_type"), stringOrEmpty(bundle, "intercom_push_type"), stringOrEmpty(bundle, "uri"), stringOrEmpty(bundle, "push_only_conv_id"), stringOrEmpty(bundle, "instance_id"), stringOrEmpty(bundle, "title"), bundle.getInt("intercom_priority_type", 1));
    }

    private static String stringOrEmpty(Bundle bundle, String str) {
        return bundle.getString(str, "");
    }

    public abstract String getAppName();

    public abstract String getAuthorName();

    public abstract String getBody();

    public abstract String getConversationId();

    public abstract String getConversationPartType();

    public abstract String getImageUrl();

    public abstract String getInstanceId();

    public abstract String getIntercomPushType();

    public abstract String getMessage();

    public abstract int getPriority();

    public abstract String getPushOnlyConversationId();

    public abstract String getReceiver();

    public abstract String getTitle();

    public abstract String getUri();

    public boolean isFirstPart() {
        return "message".equals(getConversationPartType());
    }

    public boolean isIntercomPush() {
        if (!getIntercomPushType().isEmpty() && Intercom.PUSH_RECEIVER.equals(getReceiver())) {
            return true;
        }
        return false;
    }

    public boolean isPushOnly() {
        return PUSH_ONLY.equals(getIntercomPushType());
    }

    public String messageOrBody() {
        if (getMessage().isEmpty()) {
            return getBody();
        }
        return getMessage();
    }
}
