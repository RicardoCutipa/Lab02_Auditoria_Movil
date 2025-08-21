package io.intercom.android.sdk.models;

import androidx.annotation.Nullable;
import io.intercom.android.sdk.models.Config;
import io.intercom.android.sdk.models.User;
/* loaded from: classes5.dex */
public abstract class BaseResponse {
    private final Config config;
    private final boolean hasConversations;
    private final User user;

    /* loaded from: classes5.dex */
    public static abstract class Builder {
        @Nullable
        Config.Builder config;
        boolean has_conversations;
        @Nullable
        User.Builder user;

        public abstract BaseResponse build();
    }

    public BaseResponse(Builder builder) {
        Config build;
        User build2;
        Config.Builder builder2 = builder.config;
        if (builder2 == null) {
            build = Config.NULL;
        } else {
            build = builder2.build();
        }
        this.config = build;
        this.hasConversations = builder.has_conversations;
        User.Builder builder3 = builder.user;
        if (builder3 == null) {
            build2 = User.NULL;
        } else {
            build2 = builder3.build();
        }
        this.user = build2;
    }

    public Config getConfig() {
        return this.config;
    }

    public User getUser() {
        return this.user;
    }

    public boolean hasConversations() {
        return this.hasConversations;
    }
}
