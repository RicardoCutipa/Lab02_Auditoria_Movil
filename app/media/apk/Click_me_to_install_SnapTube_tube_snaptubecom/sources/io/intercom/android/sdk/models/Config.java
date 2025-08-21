package io.intercom.android.sdk.models;

import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import io.intercom.android.nexus.NexusConfig;
import io.intercom.android.sdk.utilities.NullSafety;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.TimeUnit;
@AutoValue
/* loaded from: classes5.dex */
public abstract class Config {
    public static final long DEFAULT_CACHE_MAX_AGE_MS;
    public static final int DEFAULT_RATE_LIMIT_COUNT = 100;
    public static final long DEFAULT_RATE_LIMIT_PERIOD_MS;
    public static final long DEFAULT_SESSION_TIMEOUT_MS;
    public static final long DEFAULT_SOFT_RESET_TIMEOUT_MS;
    public static final Config NULL;

    /* loaded from: classes5.dex */
    public static final class Builder {
        @Nullable
        Boolean access_to_teammate_enabled;
        @Nullable
        Boolean audio_enabled;
        @Nullable
        Boolean background_requests_enabled;
        @Nullable
        String base_color;
        @Nullable
        Set<String> features;
        @Nullable
        String help_center_base_color;
        @Nullable
        Boolean help_center_color_render_dark_text;
        @Nullable
        String help_center_locale;
        @Nullable
        Boolean help_center_require_search;
        @Nullable
        String help_center_url;
        @Nullable
        Set<String> help_center_urls;
        @Nullable
        Boolean identity_verification_enabled;
        @Nullable
        Boolean inbound_messages;
        @Nullable
        Boolean is_first_request;
        @Nullable
        String launcher_logo_url;
        @Nullable
        Integer local_rate_limit;
        @Nullable
        Long local_rate_limit_period;
        @Nullable
        String locale;
        @Nullable
        String messenger4_background;
        @Nullable
        String messenger_background;
        @Nullable
        String messenger_logo_url;
        @Nullable
        Boolean metrics_enabled;
        @Nullable
        String name;
        @Nullable
        Long new_session_threshold;
        @Nullable
        Boolean primary_color_render_dark_text;
        @Nullable
        NexusConfig.Builder real_time_config;
        @Nullable
        String secondary_color;
        @Nullable
        Boolean secondary_color_render_dark_text;
        @Nullable
        Boolean show_powered_by;
        @Nullable
        Long soft_reset_timeout;
        @Nullable
        String team_greeting;
        @Nullable
        String team_intro;
        @Nullable
        String temporary_expectations_message;
        @Nullable
        Boolean user_conversation_attachments_enabled;
        @Nullable
        Boolean user_conversation_gifs_enabled;
        @Nullable
        Long user_update_dup_cache_max_age;
        @Nullable
        String welcome_message_plain_text;

        public Config build() {
            long millis;
            int intValue;
            long millis2;
            long millis3;
            long millis4;
            NexusConfig build;
            Long l = this.local_rate_limit_period;
            if (l == null) {
                millis = Config.DEFAULT_RATE_LIMIT_PERIOD_MS;
            } else {
                millis = TimeUnit.SECONDS.toMillis(l.longValue());
            }
            long j = millis;
            Integer num = this.local_rate_limit;
            if (num == null) {
                intValue = 100;
            } else {
                intValue = num.intValue();
            }
            Long l2 = this.user_update_dup_cache_max_age;
            if (l2 == null) {
                millis2 = Config.DEFAULT_CACHE_MAX_AGE_MS;
            } else {
                millis2 = TimeUnit.SECONDS.toMillis(l2.longValue());
            }
            long j2 = millis2;
            Long l3 = this.soft_reset_timeout;
            if (l3 == null) {
                millis3 = Config.DEFAULT_SOFT_RESET_TIMEOUT_MS;
            } else {
                millis3 = TimeUnit.SECONDS.toMillis(l3.longValue());
            }
            long j3 = millis3;
            Long l4 = this.new_session_threshold;
            if (l4 == null) {
                millis4 = Config.DEFAULT_SESSION_TIMEOUT_MS;
            } else {
                millis4 = TimeUnit.SECONDS.toMillis(l4.longValue());
            }
            long j4 = millis4;
            NexusConfig.Builder builder = this.real_time_config;
            if (builder == null) {
                build = new NexusConfig();
            } else {
                build = builder.build();
            }
            NexusConfig nexusConfig = build;
            Set<String> set = this.help_center_urls;
            if (set == null) {
                set = Collections.emptySet();
            }
            Set<String> set2 = set;
            Set<String> set3 = this.features;
            if (set3 == null) {
                set3 = Collections.emptySet();
            }
            return new AutoValue_Config(NullSafety.valueOrEmpty(this.name), this.base_color, this.secondary_color, NullSafety.valueOrEmpty(this.welcome_message_plain_text), NullSafety.valueOrEmpty(this.messenger_background), NullSafety.valueOrEmpty(this.messenger4_background), NullSafety.valueOrEmpty(this.locale), NullSafety.valueOrEmpty(this.help_center_locale), NullSafety.valueOrEmpty(this.launcher_logo_url), NullSafety.valueOrEmpty(this.messenger_logo_url), NullSafety.valueOrEmpty(this.team_intro), NullSafety.valueOrEmpty(this.team_greeting), NullSafety.valueOrDefault(this.is_first_request, false), NullSafety.valueOrDefault(this.inbound_messages, false), NullSafety.valueOrDefault(this.user_conversation_attachments_enabled, true), NullSafety.valueOrDefault(this.user_conversation_gifs_enabled, true), NullSafety.valueOrEmpty(this.temporary_expectations_message), NullSafety.valueOrDefault(this.show_powered_by, true), NullSafety.valueOrDefault(this.audio_enabled, true), NullSafety.valueOrDefault(this.metrics_enabled, true), NullSafety.valueOrDefault(this.background_requests_enabled, true), NullSafety.valueOrDefault(this.primary_color_render_dark_text, false), NullSafety.valueOrDefault(this.secondary_color_render_dark_text, false), NullSafety.valueOrDefault(this.help_center_color_render_dark_text, false), j, intValue, j2, j3, j4, nexusConfig, NullSafety.valueOrEmpty(this.help_center_url), set2, this.help_center_base_color, set3, NullSafety.valueOrDefault(this.identity_verification_enabled, false), NullSafety.valueOrDefault(this.access_to_teammate_enabled, true), NullSafety.valueOrDefault(this.help_center_require_search, false));
        }
    }

    static {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        DEFAULT_RATE_LIMIT_PERIOD_MS = timeUnit.toMillis(1L);
        DEFAULT_CACHE_MAX_AGE_MS = timeUnit.toMillis(5L);
        TimeUnit timeUnit2 = TimeUnit.SECONDS;
        DEFAULT_SESSION_TIMEOUT_MS = timeUnit2.toMillis(20L);
        DEFAULT_SOFT_RESET_TIMEOUT_MS = timeUnit2.toMillis(1L);
        NULL = new Builder().build();
    }

    public abstract boolean accessToTeammateEnabled();

    public abstract Set<String> getFeatures();

    @Nullable
    public abstract String getHelpCenterBaseColor();

    public abstract String getHelpCenterLocale();

    public abstract String getHelpCenterUrl();

    public abstract Set<String> getHelpCenterUrls();

    public abstract boolean getIdentityVerificationEnabled();

    public abstract String getLauncherLogoUrl();

    public abstract String getLocale();

    public abstract String getMessenger4Background();

    public abstract String getMessengerBackground();

    public abstract String getMessengerLogoUrl();

    public abstract String getName();

    public abstract long getNewSessionThreshold();

    @Nullable
    public abstract String getPrimaryColor();

    public abstract int getRateLimitCount();

    public abstract long getRateLimitPeriod();

    public abstract NexusConfig getRealTimeConfig();

    @Nullable
    public abstract String getSecondaryColor();

    public abstract long getSoftResetTimeout();

    public abstract String getTeamGreeting();

    public abstract String getTeamIntro();

    public abstract long getUserUpdateCacheMaxAge();

    public abstract String getWelcomeMessage();

    public abstract boolean helpCenterRequireSearch();

    public abstract boolean isAttachmentsEnabled();

    public abstract boolean isAudioEnabled();

    public abstract boolean isBackgroundRequestsEnabled();

    public abstract boolean isFirstRequest();

    public abstract boolean isGifsEnabled();

    public abstract boolean isHelpCenterColorRenderDarkText();

    public abstract boolean isInboundMessages();

    public abstract boolean isMetricsEnabled();

    public abstract boolean isPrimaryColorRenderDarkText();

    public abstract boolean isSecondaryColorRenderDarkText();

    public abstract boolean isShowPoweredBy();

    public abstract String temporaryExpectationsMessage();
}
