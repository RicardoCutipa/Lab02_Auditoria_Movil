package io.intercom.android.sdk.models;

import androidx.annotation.Nullable;
import io.intercom.android.sdk.models.ComposerSuggestions;
import io.intercom.android.sdk.models.TeamPresence;
import io.intercom.android.sdk.models.UsersResponse;
import io.intercom.android.sdk.models.carousel.Carousel;
/* loaded from: classes5.dex */
public class UpdateUserResponse extends UsersResponse {
    private final BotIntro botIntro;
    private final Carousel carousel;
    private final ComposerSuggestions composerSuggestions;
    private final TeamPresence teamPresence;

    public UpdateUserResponse(Builder builder) {
        super(builder);
        TeamPresence build;
        ComposerSuggestions build2;
        TeamPresence.Builder builder2 = builder.team_presence;
        if (builder2 == null) {
            build = new TeamPresence.Builder().build();
        } else {
            build = builder2.build();
        }
        this.teamPresence = build;
        ComposerSuggestions.Builder builder3 = builder.composer_suggestions;
        if (builder3 == null) {
            build2 = new ComposerSuggestions.Builder().build();
        } else {
            build2 = builder3.build();
        }
        this.composerSuggestions = build2;
        Carousel.Builder builder4 = builder.carousel;
        this.carousel = (builder4 == null ? new Carousel.Builder() : builder4).build();
        BotIntro botIntro = builder.bot_intro;
        this.botIntro = botIntro == null ? BotIntro.BOT_INTRO_NULL : botIntro;
    }

    public BotIntro getBotIntro() {
        return this.botIntro;
    }

    public Carousel getCarousel() {
        return this.carousel;
    }

    public ComposerSuggestions getComposerSuggestions() {
        return this.composerSuggestions;
    }

    public TeamPresence getTeamPresence() {
        return this.teamPresence;
    }

    /* loaded from: classes5.dex */
    public static final class Builder extends UsersResponse.Builder {
        @Nullable
        BotIntro bot_intro;
        @Nullable
        Carousel.Builder carousel;
        @Nullable
        ComposerSuggestions.Builder composer_suggestions;
        @Nullable
        TeamPresence.Builder team_presence;

        @Override // io.intercom.android.sdk.models.UsersResponse.Builder, io.intercom.android.sdk.models.BaseResponse.Builder
        public UpdateUserResponse build() {
            return new UpdateUserResponse(this);
        }
    }
}
