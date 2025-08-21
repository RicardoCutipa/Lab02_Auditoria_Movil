package io.intercom.android.sdk.models;

import androidx.annotation.Nullable;
import io.intercom.android.nexus.NexusConfig;
import java.util.Set;
/* loaded from: classes5.dex */
final class AutoValue_Config extends Config {
    private final boolean accessToTeammateEnabled;
    private final Set<String> getFeatures;
    private final String getHelpCenterBaseColor;
    private final String getHelpCenterLocale;
    private final String getHelpCenterUrl;
    private final Set<String> getHelpCenterUrls;
    private final boolean getIdentityVerificationEnabled;
    private final String getLauncherLogoUrl;
    private final String getLocale;
    private final String getMessenger4Background;
    private final String getMessengerBackground;
    private final String getMessengerLogoUrl;
    private final String getName;
    private final long getNewSessionThreshold;
    private final String getPrimaryColor;
    private final int getRateLimitCount;
    private final long getRateLimitPeriod;
    private final NexusConfig getRealTimeConfig;
    private final String getSecondaryColor;
    private final long getSoftResetTimeout;
    private final String getTeamGreeting;
    private final String getTeamIntro;
    private final long getUserUpdateCacheMaxAge;
    private final String getWelcomeMessage;
    private final boolean helpCenterRequireSearch;
    private final boolean isAttachmentsEnabled;
    private final boolean isAudioEnabled;
    private final boolean isBackgroundRequestsEnabled;
    private final boolean isFirstRequest;
    private final boolean isGifsEnabled;
    private final boolean isHelpCenterColorRenderDarkText;
    private final boolean isInboundMessages;
    private final boolean isMetricsEnabled;
    private final boolean isPrimaryColorRenderDarkText;
    private final boolean isSecondaryColorRenderDarkText;
    private final boolean isShowPoweredBy;
    private final String temporaryExpectationsMessage;

    public AutoValue_Config(String str, @Nullable String str2, @Nullable String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, boolean z, boolean z2, boolean z3, boolean z4, String str13, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, long j, int i, long j2, long j3, long j4, NexusConfig nexusConfig, String str14, Set<String> set, @Nullable String str15, Set<String> set2, boolean z12, boolean z13, boolean z14) {
        if (str != null) {
            this.getName = str;
            this.getPrimaryColor = str2;
            this.getSecondaryColor = str3;
            if (str4 != null) {
                this.getWelcomeMessage = str4;
                if (str5 != null) {
                    this.getMessengerBackground = str5;
                    if (str6 != null) {
                        this.getMessenger4Background = str6;
                        if (str7 != null) {
                            this.getLocale = str7;
                            if (str8 != null) {
                                this.getHelpCenterLocale = str8;
                                if (str9 != null) {
                                    this.getLauncherLogoUrl = str9;
                                    if (str10 != null) {
                                        this.getMessengerLogoUrl = str10;
                                        if (str11 != null) {
                                            this.getTeamIntro = str11;
                                            if (str12 != null) {
                                                this.getTeamGreeting = str12;
                                                this.isFirstRequest = z;
                                                this.isInboundMessages = z2;
                                                this.isAttachmentsEnabled = z3;
                                                this.isGifsEnabled = z4;
                                                if (str13 != null) {
                                                    this.temporaryExpectationsMessage = str13;
                                                    this.isShowPoweredBy = z5;
                                                    this.isAudioEnabled = z6;
                                                    this.isMetricsEnabled = z7;
                                                    this.isBackgroundRequestsEnabled = z8;
                                                    this.isPrimaryColorRenderDarkText = z9;
                                                    this.isSecondaryColorRenderDarkText = z10;
                                                    this.isHelpCenterColorRenderDarkText = z11;
                                                    this.getRateLimitPeriod = j;
                                                    this.getRateLimitCount = i;
                                                    this.getUserUpdateCacheMaxAge = j2;
                                                    this.getSoftResetTimeout = j3;
                                                    this.getNewSessionThreshold = j4;
                                                    if (nexusConfig != null) {
                                                        this.getRealTimeConfig = nexusConfig;
                                                        if (str14 != null) {
                                                            this.getHelpCenterUrl = str14;
                                                            if (set != null) {
                                                                this.getHelpCenterUrls = set;
                                                                this.getHelpCenterBaseColor = str15;
                                                                if (set2 != null) {
                                                                    this.getFeatures = set2;
                                                                    this.getIdentityVerificationEnabled = z12;
                                                                    this.accessToTeammateEnabled = z13;
                                                                    this.helpCenterRequireSearch = z14;
                                                                    return;
                                                                }
                                                                throw new NullPointerException("Null getFeatures");
                                                            }
                                                            throw new NullPointerException("Null getHelpCenterUrls");
                                                        }
                                                        throw new NullPointerException("Null getHelpCenterUrl");
                                                    }
                                                    throw new NullPointerException("Null getRealTimeConfig");
                                                }
                                                throw new NullPointerException("Null temporaryExpectationsMessage");
                                            }
                                            throw new NullPointerException("Null getTeamGreeting");
                                        }
                                        throw new NullPointerException("Null getTeamIntro");
                                    }
                                    throw new NullPointerException("Null getMessengerLogoUrl");
                                }
                                throw new NullPointerException("Null getLauncherLogoUrl");
                            }
                            throw new NullPointerException("Null getHelpCenterLocale");
                        }
                        throw new NullPointerException("Null getLocale");
                    }
                    throw new NullPointerException("Null getMessenger4Background");
                }
                throw new NullPointerException("Null getMessengerBackground");
            }
            throw new NullPointerException("Null getWelcomeMessage");
        }
        throw new NullPointerException("Null getName");
    }

    @Override // io.intercom.android.sdk.models.Config
    public boolean accessToTeammateEnabled() {
        return this.accessToTeammateEnabled;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Config)) {
            return false;
        }
        Config config = (Config) obj;
        if (this.getName.equals(config.getName()) && ((str = this.getPrimaryColor) != null ? str.equals(config.getPrimaryColor()) : config.getPrimaryColor() == null) && ((str2 = this.getSecondaryColor) != null ? str2.equals(config.getSecondaryColor()) : config.getSecondaryColor() == null) && this.getWelcomeMessage.equals(config.getWelcomeMessage()) && this.getMessengerBackground.equals(config.getMessengerBackground()) && this.getMessenger4Background.equals(config.getMessenger4Background()) && this.getLocale.equals(config.getLocale()) && this.getHelpCenterLocale.equals(config.getHelpCenterLocale()) && this.getLauncherLogoUrl.equals(config.getLauncherLogoUrl()) && this.getMessengerLogoUrl.equals(config.getMessengerLogoUrl()) && this.getTeamIntro.equals(config.getTeamIntro()) && this.getTeamGreeting.equals(config.getTeamGreeting()) && this.isFirstRequest == config.isFirstRequest() && this.isInboundMessages == config.isInboundMessages() && this.isAttachmentsEnabled == config.isAttachmentsEnabled() && this.isGifsEnabled == config.isGifsEnabled() && this.temporaryExpectationsMessage.equals(config.temporaryExpectationsMessage()) && this.isShowPoweredBy == config.isShowPoweredBy() && this.isAudioEnabled == config.isAudioEnabled() && this.isMetricsEnabled == config.isMetricsEnabled() && this.isBackgroundRequestsEnabled == config.isBackgroundRequestsEnabled() && this.isPrimaryColorRenderDarkText == config.isPrimaryColorRenderDarkText() && this.isSecondaryColorRenderDarkText == config.isSecondaryColorRenderDarkText() && this.isHelpCenterColorRenderDarkText == config.isHelpCenterColorRenderDarkText() && this.getRateLimitPeriod == config.getRateLimitPeriod() && this.getRateLimitCount == config.getRateLimitCount() && this.getUserUpdateCacheMaxAge == config.getUserUpdateCacheMaxAge() && this.getSoftResetTimeout == config.getSoftResetTimeout() && this.getNewSessionThreshold == config.getNewSessionThreshold() && this.getRealTimeConfig.equals(config.getRealTimeConfig()) && this.getHelpCenterUrl.equals(config.getHelpCenterUrl()) && this.getHelpCenterUrls.equals(config.getHelpCenterUrls()) && ((str3 = this.getHelpCenterBaseColor) != null ? str3.equals(config.getHelpCenterBaseColor()) : config.getHelpCenterBaseColor() == null) && this.getFeatures.equals(config.getFeatures()) && this.getIdentityVerificationEnabled == config.getIdentityVerificationEnabled() && this.accessToTeammateEnabled == config.accessToTeammateEnabled() && this.helpCenterRequireSearch == config.helpCenterRequireSearch()) {
            return true;
        }
        return false;
    }

    @Override // io.intercom.android.sdk.models.Config
    public Set<String> getFeatures() {
        return this.getFeatures;
    }

    @Override // io.intercom.android.sdk.models.Config
    @Nullable
    public String getHelpCenterBaseColor() {
        return this.getHelpCenterBaseColor;
    }

    @Override // io.intercom.android.sdk.models.Config
    public String getHelpCenterLocale() {
        return this.getHelpCenterLocale;
    }

    @Override // io.intercom.android.sdk.models.Config
    public String getHelpCenterUrl() {
        return this.getHelpCenterUrl;
    }

    @Override // io.intercom.android.sdk.models.Config
    public Set<String> getHelpCenterUrls() {
        return this.getHelpCenterUrls;
    }

    @Override // io.intercom.android.sdk.models.Config
    public boolean getIdentityVerificationEnabled() {
        return this.getIdentityVerificationEnabled;
    }

    @Override // io.intercom.android.sdk.models.Config
    public String getLauncherLogoUrl() {
        return this.getLauncherLogoUrl;
    }

    @Override // io.intercom.android.sdk.models.Config
    public String getLocale() {
        return this.getLocale;
    }

    @Override // io.intercom.android.sdk.models.Config
    public String getMessenger4Background() {
        return this.getMessenger4Background;
    }

    @Override // io.intercom.android.sdk.models.Config
    public String getMessengerBackground() {
        return this.getMessengerBackground;
    }

    @Override // io.intercom.android.sdk.models.Config
    public String getMessengerLogoUrl() {
        return this.getMessengerLogoUrl;
    }

    @Override // io.intercom.android.sdk.models.Config
    public String getName() {
        return this.getName;
    }

    @Override // io.intercom.android.sdk.models.Config
    public long getNewSessionThreshold() {
        return this.getNewSessionThreshold;
    }

    @Override // io.intercom.android.sdk.models.Config
    @Nullable
    public String getPrimaryColor() {
        return this.getPrimaryColor;
    }

    @Override // io.intercom.android.sdk.models.Config
    public int getRateLimitCount() {
        return this.getRateLimitCount;
    }

    @Override // io.intercom.android.sdk.models.Config
    public long getRateLimitPeriod() {
        return this.getRateLimitPeriod;
    }

    @Override // io.intercom.android.sdk.models.Config
    public NexusConfig getRealTimeConfig() {
        return this.getRealTimeConfig;
    }

    @Override // io.intercom.android.sdk.models.Config
    @Nullable
    public String getSecondaryColor() {
        return this.getSecondaryColor;
    }

    @Override // io.intercom.android.sdk.models.Config
    public long getSoftResetTimeout() {
        return this.getSoftResetTimeout;
    }

    @Override // io.intercom.android.sdk.models.Config
    public String getTeamGreeting() {
        return this.getTeamGreeting;
    }

    @Override // io.intercom.android.sdk.models.Config
    public String getTeamIntro() {
        return this.getTeamIntro;
    }

    @Override // io.intercom.android.sdk.models.Config
    public long getUserUpdateCacheMaxAge() {
        return this.getUserUpdateCacheMaxAge;
    }

    @Override // io.intercom.android.sdk.models.Config
    public String getWelcomeMessage() {
        return this.getWelcomeMessage;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int hashCode3 = (this.getName.hashCode() ^ 1000003) * 1000003;
        String str = this.getPrimaryColor;
        int i14 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i15 = (hashCode3 ^ hashCode) * 1000003;
        String str2 = this.getSecondaryColor;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int hashCode4 = (((((((((((((((((((i15 ^ hashCode2) * 1000003) ^ this.getWelcomeMessage.hashCode()) * 1000003) ^ this.getMessengerBackground.hashCode()) * 1000003) ^ this.getMessenger4Background.hashCode()) * 1000003) ^ this.getLocale.hashCode()) * 1000003) ^ this.getHelpCenterLocale.hashCode()) * 1000003) ^ this.getLauncherLogoUrl.hashCode()) * 1000003) ^ this.getMessengerLogoUrl.hashCode()) * 1000003) ^ this.getTeamIntro.hashCode()) * 1000003) ^ this.getTeamGreeting.hashCode()) * 1000003;
        int i16 = 1237;
        if (this.isFirstRequest) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i17 = (hashCode4 ^ i) * 1000003;
        if (this.isInboundMessages) {
            i2 = 1231;
        } else {
            i2 = 1237;
        }
        int i18 = (i17 ^ i2) * 1000003;
        if (this.isAttachmentsEnabled) {
            i3 = 1231;
        } else {
            i3 = 1237;
        }
        int i19 = (i18 ^ i3) * 1000003;
        if (this.isGifsEnabled) {
            i4 = 1231;
        } else {
            i4 = 1237;
        }
        int hashCode5 = (((i19 ^ i4) * 1000003) ^ this.temporaryExpectationsMessage.hashCode()) * 1000003;
        if (this.isShowPoweredBy) {
            i5 = 1231;
        } else {
            i5 = 1237;
        }
        int i20 = (hashCode5 ^ i5) * 1000003;
        if (this.isAudioEnabled) {
            i6 = 1231;
        } else {
            i6 = 1237;
        }
        int i21 = (i20 ^ i6) * 1000003;
        if (this.isMetricsEnabled) {
            i7 = 1231;
        } else {
            i7 = 1237;
        }
        int i22 = (i21 ^ i7) * 1000003;
        if (this.isBackgroundRequestsEnabled) {
            i8 = 1231;
        } else {
            i8 = 1237;
        }
        int i23 = (i22 ^ i8) * 1000003;
        if (this.isPrimaryColorRenderDarkText) {
            i9 = 1231;
        } else {
            i9 = 1237;
        }
        int i24 = (i23 ^ i9) * 1000003;
        if (this.isSecondaryColorRenderDarkText) {
            i10 = 1231;
        } else {
            i10 = 1237;
        }
        int i25 = (i24 ^ i10) * 1000003;
        if (this.isHelpCenterColorRenderDarkText) {
            i11 = 1231;
        } else {
            i11 = 1237;
        }
        long j = this.getRateLimitPeriod;
        long j2 = this.getUserUpdateCacheMaxAge;
        long j3 = this.getSoftResetTimeout;
        long j4 = this.getNewSessionThreshold;
        int hashCode6 = (((((((((((((((((i25 ^ i11) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ this.getRateLimitCount) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003) ^ ((int) (j4 ^ (j4 >>> 32)))) * 1000003) ^ this.getRealTimeConfig.hashCode()) * 1000003) ^ this.getHelpCenterUrl.hashCode()) * 1000003) ^ this.getHelpCenterUrls.hashCode()) * 1000003;
        String str3 = this.getHelpCenterBaseColor;
        if (str3 != null) {
            i14 = str3.hashCode();
        }
        int hashCode7 = (((hashCode6 ^ i14) * 1000003) ^ this.getFeatures.hashCode()) * 1000003;
        if (this.getIdentityVerificationEnabled) {
            i12 = 1231;
        } else {
            i12 = 1237;
        }
        int i26 = (hashCode7 ^ i12) * 1000003;
        if (this.accessToTeammateEnabled) {
            i13 = 1231;
        } else {
            i13 = 1237;
        }
        int i27 = (i26 ^ i13) * 1000003;
        if (this.helpCenterRequireSearch) {
            i16 = 1231;
        }
        return i27 ^ i16;
    }

    @Override // io.intercom.android.sdk.models.Config
    public boolean helpCenterRequireSearch() {
        return this.helpCenterRequireSearch;
    }

    @Override // io.intercom.android.sdk.models.Config
    public boolean isAttachmentsEnabled() {
        return this.isAttachmentsEnabled;
    }

    @Override // io.intercom.android.sdk.models.Config
    public boolean isAudioEnabled() {
        return this.isAudioEnabled;
    }

    @Override // io.intercom.android.sdk.models.Config
    public boolean isBackgroundRequestsEnabled() {
        return this.isBackgroundRequestsEnabled;
    }

    @Override // io.intercom.android.sdk.models.Config
    public boolean isFirstRequest() {
        return this.isFirstRequest;
    }

    @Override // io.intercom.android.sdk.models.Config
    public boolean isGifsEnabled() {
        return this.isGifsEnabled;
    }

    @Override // io.intercom.android.sdk.models.Config
    public boolean isHelpCenterColorRenderDarkText() {
        return this.isHelpCenterColorRenderDarkText;
    }

    @Override // io.intercom.android.sdk.models.Config
    public boolean isInboundMessages() {
        return this.isInboundMessages;
    }

    @Override // io.intercom.android.sdk.models.Config
    public boolean isMetricsEnabled() {
        return this.isMetricsEnabled;
    }

    @Override // io.intercom.android.sdk.models.Config
    public boolean isPrimaryColorRenderDarkText() {
        return this.isPrimaryColorRenderDarkText;
    }

    @Override // io.intercom.android.sdk.models.Config
    public boolean isSecondaryColorRenderDarkText() {
        return this.isSecondaryColorRenderDarkText;
    }

    @Override // io.intercom.android.sdk.models.Config
    public boolean isShowPoweredBy() {
        return this.isShowPoweredBy;
    }

    @Override // io.intercom.android.sdk.models.Config
    public String temporaryExpectationsMessage() {
        return this.temporaryExpectationsMessage;
    }

    public String toString() {
        return "Config{getName=" + this.getName + ", getPrimaryColor=" + this.getPrimaryColor + ", getSecondaryColor=" + this.getSecondaryColor + ", getWelcomeMessage=" + this.getWelcomeMessage + ", getMessengerBackground=" + this.getMessengerBackground + ", getMessenger4Background=" + this.getMessenger4Background + ", getLocale=" + this.getLocale + ", getHelpCenterLocale=" + this.getHelpCenterLocale + ", getLauncherLogoUrl=" + this.getLauncherLogoUrl + ", getMessengerLogoUrl=" + this.getMessengerLogoUrl + ", getTeamIntro=" + this.getTeamIntro + ", getTeamGreeting=" + this.getTeamGreeting + ", isFirstRequest=" + this.isFirstRequest + ", isInboundMessages=" + this.isInboundMessages + ", isAttachmentsEnabled=" + this.isAttachmentsEnabled + ", isGifsEnabled=" + this.isGifsEnabled + ", temporaryExpectationsMessage=" + this.temporaryExpectationsMessage + ", isShowPoweredBy=" + this.isShowPoweredBy + ", isAudioEnabled=" + this.isAudioEnabled + ", isMetricsEnabled=" + this.isMetricsEnabled + ", isBackgroundRequestsEnabled=" + this.isBackgroundRequestsEnabled + ", isPrimaryColorRenderDarkText=" + this.isPrimaryColorRenderDarkText + ", isSecondaryColorRenderDarkText=" + this.isSecondaryColorRenderDarkText + ", isHelpCenterColorRenderDarkText=" + this.isHelpCenterColorRenderDarkText + ", getRateLimitPeriod=" + this.getRateLimitPeriod + ", getRateLimitCount=" + this.getRateLimitCount + ", getUserUpdateCacheMaxAge=" + this.getUserUpdateCacheMaxAge + ", getSoftResetTimeout=" + this.getSoftResetTimeout + ", getNewSessionThreshold=" + this.getNewSessionThreshold + ", getRealTimeConfig=" + this.getRealTimeConfig + ", getHelpCenterUrl=" + this.getHelpCenterUrl + ", getHelpCenterUrls=" + this.getHelpCenterUrls + ", getHelpCenterBaseColor=" + this.getHelpCenterBaseColor + ", getFeatures=" + this.getFeatures + ", getIdentityVerificationEnabled=" + this.getIdentityVerificationEnabled + ", accessToTeammateEnabled=" + this.accessToTeammateEnabled + ", helpCenterRequireSearch=" + this.helpCenterRequireSearch + "}";
    }
}
