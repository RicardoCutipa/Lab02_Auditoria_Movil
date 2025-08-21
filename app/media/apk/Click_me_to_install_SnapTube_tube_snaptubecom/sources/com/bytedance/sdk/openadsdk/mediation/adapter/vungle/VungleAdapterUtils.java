package com.bytedance.sdk.openadsdk.mediation.adapter.vungle;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.k;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerSize;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerUtils;
import com.bytedance.sdk.openadsdk.mediation.adapter.vungle.VungleExtras;
import com.vungle.ads.VungleError;
import com.vungle.ads.VunglePrivacySettings;
import java.util.ArrayList;
/* loaded from: classes.dex */
public class VungleAdapterUtils {
    public static final int ERROR_AD_NOT_READY = 104;
    public static final int ERROR_CONTEXT_NOT_ACTIVITY = 108;
    public static final int ERROR_ICON_NOT_IMAGEVIEW = 109;
    public static final int ERROR_INVALID_APP_ID = 101;
    public static final int ERROR_INVALID_BANNER_SIZE = 103;
    public static final int ERROR_INVALID_CONTEXT = 106;
    public static final int ERROR_INVALID_PLACEMENT_ID = 102;
    public static final int ERROR_INVALID_SUB_AD_TYPE = 107;
    public static final int ERROR_MREC_SIZE_NOT_MATCHING = 105;
    public static final int ERROR_RETURN_INVALID_BIDDING_TOKEN = 110;
    public static final int ERROR_SDK_NOT_INITIALIZED = 111;
    public static final String KEY_APP_ID = "app_id";
    public static final String KEY_PLACEMENT_ID = "adn_slot_id";
    public static final String KEY_SUB_AD_TYPE = "sub_ad_type";
    private static final String MESSAGE_VERSION = "1.0.0";
    public static final String TAG = "vungle_in_pangle";

    public static int getAdOptionsPosition(Bundle bundle) {
        if (bundle.containsKey(VungleExtras.Keys.KEY_AD_OPTIONS_POSITION)) {
            return bundle.getInt(VungleExtras.Keys.KEY_AD_OPTIONS_POSITION);
        }
        return 1;
    }

    public static PAGMErrorModel getAdapterError(int i) {
        String str;
        switch (i) {
            case 101:
                str = "invalid app id";
                break;
            case 102:
                str = "invalid placement id";
                break;
            case 103:
                str = "invalid banner size";
                break;
            case 104:
                str = "ad not ready";
                break;
            case 105:
                str = "mrec size not matching";
                break;
            case 106:
                str = "invalid context";
                break;
            case 107:
                str = "invalid banner sub ad type";
                break;
            case 108:
                str = "context must be activity";
                break;
            case 109:
                str = "iconView must be ImageView";
                break;
            case 110:
                str = "return invalid bidding token";
                break;
            case 111:
                str = "sdk not initialized";
                break;
            default:
                str = "Mintegral Adapter error Code: ";
                break;
        }
        return new PAGMErrorModel(i, str);
    }

    public static PAGMErrorModel getAdnError(VungleError vungleError) {
        return new PAGMErrorModel(vungleError.getCode(), vungleError.getLocalizedMessage());
    }

    public static PAGMBannerUtils.PAGMBannerCollection getBannerSizeCollection() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new PAGMBannerSize(300, 50));
        arrayList.add(new PAGMBannerSize(320, 50));
        arrayList.add(new PAGMBannerSize(300, (int) k.e.DEFAULT_SWIPE_ANIMATION_DURATION));
        arrayList.add(new PAGMBannerSize(728, 90));
        return new PAGMBannerUtils.PAGMBannerCollection(arrayList);
    }

    public static void updatePrivacyStatus(@NonNull Context context, int i, int i2, int i3) {
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (i3 != -1) {
            if (i3 == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            VunglePrivacySettings.setGDPRStatus(z2, MESSAGE_VERSION);
        }
        if (i != -1) {
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            VunglePrivacySettings.setCCPAStatus(z);
        }
        if (i2 != -1) {
            if (i2 == 1) {
                z3 = true;
            }
            VunglePrivacySettings.setCOPPAStatus(z3);
        }
    }
}
