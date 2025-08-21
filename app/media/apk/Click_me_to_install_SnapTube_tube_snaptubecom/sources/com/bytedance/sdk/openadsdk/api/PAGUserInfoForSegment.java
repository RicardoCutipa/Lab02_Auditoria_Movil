package com.bytedance.sdk.openadsdk.api;

import android.text.TextUtils;
import android.util.Log;
import java.util.Map;
/* loaded from: classes.dex */
public class PAGUserInfoForSegment {
    public static final String GENDER_FEMALE = "female";
    public static final String GENDER_MALE = "male";
    public static final String GENDER_UNKNOWN = "unknown";
    public static final String TAG = "PAGMediationSDK";
    private String EW;
    private String NP;
    private int Zd;
    private String bTk;
    private String lc;
    private String oA;
    private Map<String, String> oIF;

    /* loaded from: classes.dex */
    public static class Builder {
        private Map<String, String> oIF;
        private String EW = "";
        private String NP = "";
        private String lc = "";
        private int Zd = 0;
        private String oA = "";
        private String bTk = "";

        public static boolean checkValid(String str) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return str.matches("[A-Za-z0-9-_]{1,100}");
        }

        public PAGUserInfoForSegment build() {
            return new PAGUserInfoForSegment(this);
        }

        public Builder setAge(int i) {
            this.Zd = i;
            return this;
        }

        public Builder setChannel(String str) {
            if (checkValid(str)) {
                this.NP = str;
            } else {
                Log.e(PAGUserInfoForSegment.TAG, "There is an illegal input in the traffic packet channel field");
            }
            return this;
        }

        public Builder setCustomInfos(Map<String, String> map) {
            this.oIF = map;
            if (map != null && map.size() > 0) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (entry != null) {
                        if (!checkValid(entry.getKey())) {
                            Log.e(PAGUserInfoForSegment.TAG, "flow group" + entry.getKey() + "field is illegal input");
                        } else if (!checkValid(entry.getValue())) {
                            Log.e(PAGUserInfoForSegment.TAG, "flow group" + entry.getKey() + "field value" + entry.getValue() + "in an illegal input");
                        } else {
                            this.oIF.put(entry.getKey(), entry.getValue());
                        }
                    }
                }
            }
            return this;
        }

        public Builder setGender(String str) {
            this.oA = str;
            return this;
        }

        public Builder setSubChannel(String str) {
            if (checkValid(str)) {
                this.lc = str;
            } else {
                Log.e(PAGUserInfoForSegment.TAG, "There is an illegal input in the sub_channel field of the traffic group");
            }
            return this;
        }

        public Builder setUserId(String str) {
            if (checkValid(str)) {
                this.EW = str;
            } else {
                Log.e(PAGUserInfoForSegment.TAG, "There is an illegal input in the user_id field of the traffic group");
            }
            return this;
        }

        public Builder setUserValueGroup(String str) {
            this.bTk = str;
            if (checkValid(str)) {
                this.bTk = str;
            } else {
                Log.e(PAGUserInfoForSegment.TAG, "flow packet user_value_group field existence illegal input");
            }
            return this;
        }
    }

    public int getAge() {
        return this.Zd;
    }

    public String getChannel() {
        return this.NP;
    }

    public Map<String, String> getCustomInfos() {
        return this.oIF;
    }

    public String getGender() {
        return this.oA;
    }

    public String getSubChannel() {
        return this.lc;
    }

    public String getUserId() {
        return this.EW;
    }

    public String getUserValueGroup() {
        return this.bTk;
    }

    private PAGUserInfoForSegment(Builder builder) {
        this.EW = "";
        this.NP = "";
        this.lc = "";
        this.Zd = 0;
        this.oA = "";
        this.bTk = "";
        this.EW = builder.EW;
        this.NP = builder.NP;
        this.lc = builder.lc;
        this.Zd = builder.Zd;
        this.oA = builder.oA;
        this.bTk = builder.bTk;
        this.oIF = builder.oIF;
    }
}
