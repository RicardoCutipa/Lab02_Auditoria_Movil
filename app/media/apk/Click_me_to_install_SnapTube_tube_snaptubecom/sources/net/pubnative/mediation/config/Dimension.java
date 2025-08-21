package net.pubnative.mediation.config;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lnet/pubnative/mediation/config/Dimension;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "PACKAGE_NAME", "CREATIVE_ID", "VIDEO_URL", "IMAGE_URL", "mediation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public enum Dimension {
    PACKAGE_NAME(CampaignEx.JSON_KEY_PACKAGE_NAME),
    CREATIVE_ID(CampaignEx.JSON_KEY_CREATIVE_ID),
    VIDEO_URL(CampaignEx.JSON_KEY_VIDEO_URL),
    IMAGE_URL(CampaignEx.JSON_KEY_IMAGE_URL);
    
    @NotNull
    private final String value;

    Dimension(String str) {
        this.value = str;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
