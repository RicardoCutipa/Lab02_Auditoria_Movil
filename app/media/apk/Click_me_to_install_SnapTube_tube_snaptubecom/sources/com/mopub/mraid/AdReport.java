package com.mopub.mraid;

import android.os.Build;
import androidx.annotation.NonNull;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import o.gt0;
/* loaded from: classes3.dex */
public class AdReport implements Serializable {
    private static final long serialVersionUID = 1;
    private final AdResponse mAdResponse;
    private final String mAdUnitId;
    private final Locale mDeviceLocale;
    private final String mDeviceModel;
    private final String mSdkVersion;

    public AdReport(@NonNull String str, @NonNull gt0 gt0Var, @NonNull AdResponse adResponse) {
        this.mAdUnitId = str;
        throw null;
    }

    public final void a(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(" : ");
        sb.append(str2);
        sb.append("\n");
    }

    public final String b(long j) {
        if (j != -1) {
            return new SimpleDateFormat("M/d/yy hh:mm:ss a z", Locale.US).format(new Date(j));
        }
        return null;
    }

    public String getDspCreativeId() {
        return this.mAdResponse.getDspCreativeId();
    }

    public String getResponseString() {
        return this.mAdResponse.getStringBody();
    }

    public String toString() {
        String locale;
        StringBuilder sb = new StringBuilder();
        a(sb, "sdk_version", this.mSdkVersion);
        a(sb, CampaignEx.JSON_KEY_CREATIVE_ID, this.mAdResponse.getDspCreativeId());
        a(sb, "platform_version", Integer.toString(Build.VERSION.SDK_INT));
        a(sb, "device_model", this.mDeviceModel);
        a(sb, "ad_unit_id", this.mAdUnitId);
        Locale locale2 = this.mDeviceLocale;
        if (locale2 == null) {
            locale = null;
        } else {
            locale = locale2.toString();
        }
        a(sb, "device_locale", locale);
        a(sb, "network_type", this.mAdResponse.getNetworkType());
        a(sb, "platform", "android");
        a(sb, CampaignEx.JSON_KEY_TIMESTAMP, b(this.mAdResponse.getTimestamp()));
        a(sb, "ad_type", this.mAdResponse.getAdType());
        Integer width = this.mAdResponse.getWidth();
        Integer height = this.mAdResponse.getHeight();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("{");
        if (width == null) {
            width = MBridgeConstans.ENDCARD_URL_TYPE_PL;
        }
        sb2.append(width);
        sb2.append(", ");
        if (height == null) {
            height = MBridgeConstans.ENDCARD_URL_TYPE_PL;
        }
        sb2.append(height);
        sb2.append("}");
        a(sb, "ad_size", sb2.toString());
        return sb.toString();
    }
}
