package net.pubnative.mediation.insights.model;

import android.text.TextUtils;
import com.snaptube.util.ProductionEnv;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.pubnative.library.request.PubnativeRequest;
import net.pubnative.mediation.config.model.RequestTimeModel;
/* loaded from: classes5.dex */
public class PubnativeInsightDataModel {
    private static final String TAG = "net.pubnative.mediation.insights.model.PubnativeInsightDataModel";
    public String ad_format_code;
    public Integer age;
    public List<String> attempted_networks;
    public String connection_type;
    public String creative_url;
    public List<Integer> delivery_segment_ids;
    public String device_name;
    public String education;
    public String gender;
    public Boolean iap;
    public Float iap_total;
    public List<String> interests;
    public List<String> keywords;
    public String network;
    public List<PubnativeInsightNetworkModel> networks;
    public String os_version;
    public String placement_name;
    public String pub_app_bundle_id;
    public String pub_app_version;
    public int retry;
    public String sdk_version;
    public List<String> unreachable_networks;
    public String user_uid;
    public Boolean video_complete;
    public Boolean video_start;

    private boolean isEqual(Object obj, Object obj2) {
        ProductionEnv.v(TAG, "isEqual");
        if (obj != null) {
            return obj.equals(obj2);
        }
        if (obj2 == null) {
            return true;
        }
        return false;
    }

    public void addAttemptedNetwork(String str) {
        String str2 = TAG;
        ProductionEnv.v(str2, "addAttemptedNetwork: " + str);
        if (!TextUtils.isEmpty(str)) {
            if (this.attempted_networks == null) {
                this.attempted_networks = new ArrayList();
            }
            this.attempted_networks.add(str);
        }
    }

    public void addInterest(String str) {
        String str2 = TAG;
        ProductionEnv.v(str2, "addInterest: " + str);
        if (!TextUtils.isEmpty(str)) {
            if (this.interests == null) {
                this.interests = new ArrayList();
            }
            this.interests.add(str);
        }
    }

    public boolean equals(Object obj) {
        ProductionEnv.v(TAG, "equals");
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PubnativeInsightDataModel)) {
            return false;
        }
        PubnativeInsightDataModel pubnativeInsightDataModel = (PubnativeInsightDataModel) obj;
        boolean isEqual = isEqual(this.network, pubnativeInsightDataModel.network);
        if (isEqual) {
            isEqual = isEqual(this.attempted_networks, pubnativeInsightDataModel.attempted_networks);
        }
        if (isEqual) {
            isEqual = isEqual(this.placement_name, pubnativeInsightDataModel.placement_name);
        }
        if (isEqual) {
            isEqual = isEqual(this.pub_app_version, pubnativeInsightDataModel.pub_app_version);
        }
        if (isEqual) {
            isEqual = isEqual(this.pub_app_bundle_id, pubnativeInsightDataModel.pub_app_bundle_id);
        }
        if (isEqual) {
            isEqual = isEqual(this.os_version, pubnativeInsightDataModel.os_version);
        }
        if (isEqual) {
            isEqual = isEqual(this.sdk_version, pubnativeInsightDataModel.sdk_version);
        }
        if (isEqual) {
            isEqual = isEqual(this.user_uid, pubnativeInsightDataModel.user_uid);
        }
        if (isEqual) {
            isEqual = isEqual(this.connection_type, pubnativeInsightDataModel.connection_type);
        }
        if (isEqual) {
            isEqual = isEqual(this.device_name, pubnativeInsightDataModel.device_name);
        }
        if (isEqual) {
            isEqual = isEqual(this.ad_format_code, pubnativeInsightDataModel.ad_format_code);
        }
        if (isEqual) {
            isEqual = isEqual(this.creative_url, pubnativeInsightDataModel.creative_url);
        }
        if (isEqual) {
            isEqual = isEqual(this.video_start, pubnativeInsightDataModel.video_start);
        }
        if (isEqual) {
            isEqual = isEqual(this.video_complete, pubnativeInsightDataModel.video_complete);
        }
        if (isEqual) {
            isEqual = isEqual(this.age, pubnativeInsightDataModel.age);
        }
        if (isEqual) {
            isEqual = isEqual(this.education, pubnativeInsightDataModel.education);
        }
        if (isEqual) {
            isEqual = isEqual(this.interests, pubnativeInsightDataModel.interests);
        }
        if (isEqual) {
            isEqual = isEqual(this.gender, pubnativeInsightDataModel.gender);
        }
        if (isEqual) {
            isEqual = isEqual(this.iap, pubnativeInsightDataModel.iap);
        }
        if (isEqual) {
            return isEqual(this.iap_total, pubnativeInsightDataModel.iap_total);
        }
        return isEqual;
    }

    public Map<String, String> getTrackingParameters() {
        HashMap hashMap = new HashMap();
        Integer num = this.age;
        if (num != null) {
            hashMap.put(PubnativeRequest.Parameters.AGE, String.valueOf(num));
        }
        String str = this.education;
        if (str != null) {
            hashMap.put("education", str);
        }
        String str2 = this.gender;
        if (str2 != null) {
            hashMap.put(PubnativeRequest.Parameters.GENDER, str2);
        }
        List<String> list = this.interests;
        if (list != null) {
            hashMap.put("interests", TextUtils.join(RequestTimeModel.DELIMITER, list));
        }
        List<String> list2 = this.keywords;
        if (list2 != null) {
            hashMap.put(PubnativeRequest.Parameters.KEYWORDS, TextUtils.join(RequestTimeModel.DELIMITER, list2));
        }
        Boolean bool = this.iap;
        if (bool != null) {
            hashMap.put("iap", String.valueOf(bool));
        }
        Float f = this.iap_total;
        if (f != null) {
            hashMap.put("iap_total", String.valueOf(f));
        }
        return hashMap;
    }

    public void reset() {
        ProductionEnv.v(TAG, "reset");
        this.retry = 0;
        this.network = null;
        this.networks = null;
        this.delivery_segment_ids = null;
        this.attempted_networks = null;
        this.unreachable_networks = null;
    }
}
