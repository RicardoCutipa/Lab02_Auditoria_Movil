package com.bytedance.sdk.openadsdk;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.ypP;
import java.util.Map;
import o.g05;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class AdSlot {
    public static final int TYPE_BANNER = 1;
    public static final int TYPE_CACHED_SPLASH = 4;
    public static final int TYPE_FEED = 5;
    public static final int TYPE_FULL_SCREEN_VIDEO = 8;
    public static final int TYPE_INTERACTION_AD = 2;
    public static final int TYPE_OPEN_AD = 3;
    public static final int TYPE_REWARD_VIDEO = 7;
    private String AJB;
    private String EW;
    private String Jjt;
    private Map<String, Object> MsH;
    private String Mw;
    private int NP;
    private String PS;
    private boolean PVN;
    private int Ps;
    private String UtC;
    private boolean Wd;
    private String XiW;
    private String YB;
    private float Zd;
    private int bTk;
    private String dZO;
    private boolean dms;
    private String du;
    private JSONArray fH;
    private int fg;
    private int lc;
    private float oA;
    private boolean oIF;
    private int phC;
    private int rHn;
    private Bundle rkJ;
    private int seu;
    private int ypP;

    /* loaded from: classes.dex */
    public static class Builder {
        private int AJB;
        private String EW;
        private String Jjt;
        private String Mw;
        private String PS;
        private String Ps;
        private String UtC;
        private String Wd;
        private float YB;
        private String dZO;
        private boolean dms;
        private Bundle phC;
        private int rHn;
        private float ypP;
        private int NP = 640;
        private int lc = 320;
        private final boolean Zd = true;
        private int oA = 1;
        private final String bTk = "";
        private final int oIF = 0;
        private String seu = "defaultUser";
        private boolean du = true;
        private Map<String, Object> fg = null;

        public AdSlot build() {
            AdSlot adSlot = new AdSlot();
            adSlot.EW = this.EW;
            adSlot.bTk = this.oA;
            adSlot.oIF = true;
            adSlot.NP = this.NP;
            adSlot.lc = this.lc;
            float f = this.YB;
            if (f <= 0.0f) {
                adSlot.Zd = this.NP;
                adSlot.oA = this.lc;
            } else {
                adSlot.Zd = f;
                adSlot.oA = this.ypP;
            }
            adSlot.dZO = "";
            adSlot.seu = 0;
            adSlot.AJB = this.dZO;
            adSlot.YB = this.seu;
            adSlot.ypP = this.AJB;
            adSlot.dms = this.du;
            adSlot.Wd = this.dms;
            adSlot.Jjt = this.Wd;
            adSlot.Mw = this.Jjt;
            adSlot.PS = this.Mw;
            adSlot.UtC = this.PS;
            adSlot.du = this.UtC;
            adSlot.MsH = this.fg;
            adSlot.XiW = this.Ps;
            adSlot.rHn = this.rHn;
            return adSlot;
        }

        public Builder isExpressAd(boolean z) {
            this.dms = z;
            return this;
        }

        public Builder setAdCount(int i) {
            if (i <= 0) {
                i = 1;
            }
            if (i > 20) {
                i = 20;
            }
            this.oA = i;
            return this;
        }

        public Builder setAdId(String str) {
            this.Jjt = str;
            return this;
        }

        public Builder setCodeId(String str) {
            this.EW = str;
            return this;
        }

        public Builder setCreativeId(String str) {
            this.Mw = str;
            return this;
        }

        public Builder setDurationSlotType(int i) {
            this.rHn = i;
            return this;
        }

        public Builder setExpressViewAcceptedSize(float f, float f2) {
            this.YB = f;
            this.ypP = f2;
            return this;
        }

        public Builder setExt(String str) {
            this.PS = str;
            return this;
        }

        public Builder setImageAcceptedSize(int i, int i2) {
            this.NP = i;
            this.lc = i2;
            return this;
        }

        public Builder setIsAutoPlay(boolean z) {
            this.du = z;
            return this;
        }

        public Builder setLinkId(String str) {
            this.Ps = str;
            return this;
        }

        public Builder setMediaExtra(String str) {
            this.dZO = str;
            return this;
        }

        public Builder setNativeAdType(int i) {
            this.AJB = i;
            return this;
        }

        public Builder setNetworkExtrasBundle(Bundle bundle) {
            this.phC = bundle;
            return this;
        }

        public Builder setRequestExtraMap(Map<String, Object> map) {
            this.fg = map;
            return this;
        }

        @Deprecated
        public Builder setRewardAmount(int i) {
            return this;
        }

        @Deprecated
        public Builder setRewardName(String str) {
            return this;
        }

        @Deprecated
        public Builder setSupportDeepLink(boolean z) {
            return this;
        }

        public Builder setUserData(String str) {
            this.UtC = str;
            return this;
        }

        public Builder setUserID(String str) {
            this.seu = str;
            return this;
        }

        public Builder withBid(String str) {
            if (TextUtils.isEmpty(str)) {
                return this;
            }
            if (ypP.Zd()) {
                g05.a(str);
            }
            this.Wd = str;
            return this;
        }
    }

    public static int getPosition(int i) {
        if (i != 1) {
            if (i != 2) {
                return (i == 3 || i == 4 || i == 7 || i == 8) ? 5 : 3;
            }
            return 4;
        }
        return 2;
    }

    public static AdSlot getSlot(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        Builder builder = new Builder();
        try {
            int optInt = jSONObject.optInt("mImgAcceptedWidth", 640);
            int optInt2 = jSONObject.optInt("mImgAcceptedHeight", 320);
            double optDouble = jSONObject.optDouble("mExpressViewAcceptedWidth", 0.0d);
            double optDouble2 = jSONObject.optDouble("mExpressViewAcceptedHeight", 0.0d);
            builder.setCodeId(jSONObject.optString("mCodeId", null));
            builder.setAdCount(jSONObject.optInt("mAdCount", 1));
            builder.setIsAutoPlay(jSONObject.optBoolean("mIsAutoPlay"));
            builder.setImageAcceptedSize(optInt, optInt2);
            builder.setExpressViewAcceptedSize(Double.valueOf(optDouble).floatValue(), Double.valueOf(optDouble2).floatValue());
            builder.setSupportDeepLink(jSONObject.optBoolean("mSupportDeepLink", false));
            builder.setRewardName(jSONObject.optString("mRewardName", null));
            builder.setRewardAmount(jSONObject.optInt("mRewardAmount"));
            builder.setMediaExtra(jSONObject.optString("mMediaExtra", null));
            builder.setUserID(jSONObject.optString("mUserID", null));
            builder.setNativeAdType(jSONObject.optInt("mNativeAdType"));
            builder.isExpressAd(jSONObject.optBoolean("mIsExpressAd"));
            builder.withBid(jSONObject.optString("mBidAdm"));
            builder.setAdId(jSONObject.optString("mAdId"));
            builder.setCreativeId(jSONObject.optString("mCreativeId"));
            builder.setExt(jSONObject.optString("mExt"));
            builder.setMediaExtra(jSONObject.optString("mMediaExtra"));
        } catch (Exception unused) {
        }
        AdSlot build = builder.build();
        build.setDurationSlotType(jSONObject.optInt("mDurationSlotType"));
        return build;
    }

    public int getAdCount() {
        return this.bTk;
    }

    public String getAdId() {
        return this.Mw;
    }

    public String getBidAdm() {
        return this.Jjt;
    }

    public JSONArray getBiddingTokens() {
        return this.fH;
    }

    public String getCodeId() {
        return this.EW;
    }

    public String getCreativeId() {
        return this.PS;
    }

    public int getDurationSlotType() {
        return this.rHn;
    }

    public float getExpressViewAcceptedHeight() {
        return this.oA;
    }

    public float getExpressViewAcceptedWidth() {
        return this.Zd;
    }

    public String getExt() {
        return this.UtC;
    }

    public int getImgAcceptedHeight() {
        return this.lc;
    }

    public int getImgAcceptedWidth() {
        return this.NP;
    }

    public int getIsRotateBanner() {
        return this.fg;
    }

    public String getLinkId() {
        return this.XiW;
    }

    public String getMediaExtra() {
        return this.AJB;
    }

    public int getNativeAdType() {
        return this.ypP;
    }

    public Bundle getNetworkExtrasBundle() {
        return this.rkJ;
    }

    @Nullable
    public Map<String, Object> getRequestExtraMap() {
        return this.MsH;
    }

    @Deprecated
    public int getRewardAmount() {
        return this.seu;
    }

    @Deprecated
    public String getRewardName() {
        return this.dZO;
    }

    public int getRotateOrder() {
        return this.Ps;
    }

    public int getRotateTime() {
        return this.phC;
    }

    public String getUserData() {
        return this.du;
    }

    public String getUserID() {
        return this.YB;
    }

    public boolean isAutoPlay() {
        return this.dms;
    }

    public boolean isExpressAd() {
        return this.Wd;
    }

    public boolean isPreload() {
        return this.PVN;
    }

    public boolean isSupportDeepLink() {
        return this.oIF;
    }

    public void setAdCount(int i) {
        this.bTk = i;
    }

    public void setBiddingTokens(JSONArray jSONArray) {
        this.fH = jSONArray;
    }

    public void setDurationSlotType(int i) {
        this.rHn = i;
    }

    public void setIsRotateBanner(int i) {
        this.fg = i;
    }

    public void setNativeAdType(int i) {
        this.ypP = i;
    }

    public void setPreload(boolean z) {
        this.PVN = z;
    }

    public void setRotateOrder(int i) {
        this.Ps = i;
    }

    public void setRotateTime(int i) {
        this.phC = i;
    }

    public void setUserData(String str) {
        this.du = str;
    }

    public JSONObject toJsonObj() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mCodeId", this.EW);
            jSONObject.put("mAdCount", this.bTk);
            jSONObject.put("mIsAutoPlay", this.dms);
            jSONObject.put("mImgAcceptedWidth", this.NP);
            jSONObject.put("mImgAcceptedHeight", this.lc);
            jSONObject.put("mExpressViewAcceptedWidth", this.Zd);
            jSONObject.put("mExpressViewAcceptedHeight", this.oA);
            jSONObject.put("mSupportDeepLink", this.oIF);
            jSONObject.put("mRewardName", this.dZO);
            jSONObject.put("mRewardAmount", this.seu);
            jSONObject.put("mMediaExtra", this.AJB);
            jSONObject.put("mUserID", this.YB);
            jSONObject.put("mNativeAdType", this.ypP);
            jSONObject.put("mIsExpressAd", this.Wd);
            jSONObject.put("mAdId", this.Mw);
            jSONObject.put("mCreativeId", this.PS);
            jSONObject.put("mExt", this.UtC);
            jSONObject.put("mBidAdm", this.Jjt);
            jSONObject.put("mUserData", this.du);
            jSONObject.put("mDurationSlotType", this.rHn);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public String toString() {
        return super.toString();
    }

    private AdSlot() {
        this.dms = true;
        this.Wd = false;
        this.fg = 0;
        this.phC = 0;
        this.Ps = 0;
    }
}
