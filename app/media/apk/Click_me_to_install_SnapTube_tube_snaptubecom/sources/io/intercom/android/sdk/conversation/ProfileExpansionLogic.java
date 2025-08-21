package io.intercom.android.sdk.conversation;

import io.intercom.android.sdk.models.Conversation;
import io.intercom.android.sdk.models.Part;
/* loaded from: classes5.dex */
class ProfileExpansionLogic {
    private static boolean hasNoUserReplies(Conversation conversation) {
        boolean z = false;
        for (Part part : conversation.getParts()) {
            if (part.isAdmin()) {
                z = true;
            }
            if (z && !part.isAdmin()) {
                return false;
            }
        }
        return true;
    }

    private static boolean hasOnlyUserParts(Conversation conversation) {
        for (Part part : conversation.getParts()) {
            if (part.isAdmin()) {
                return false;
            }
        }
        return true;
    }

    public boolean shouldExpandProfile(Conversation conversation) {
        if (!hasOnlyUserParts(conversation) && !hasNoUserReplies(conversation)) {
            return false;
        }
        return true;
    }
}
