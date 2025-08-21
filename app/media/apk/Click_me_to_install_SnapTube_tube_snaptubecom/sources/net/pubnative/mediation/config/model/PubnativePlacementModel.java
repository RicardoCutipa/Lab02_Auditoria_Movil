package net.pubnative.mediation.config.model;

import java.util.List;
/* loaded from: classes5.dex */
public class PubnativePlacementModel {
    private static final String TAG = "PubnativePlacementModel";
    public String ad_format_code;
    public PubnativeDeliveryRuleModel delivery_rule;
    public List<PubnativePriorityRuleModel> priority_rules;

    /* loaded from: classes5.dex */
    public interface AdFormatCode {
        public static final String NATIVE_BANNER = "banner";
        public static final String NATIVE_ICON = "icon";
        public static final String VIDEO = "video";
    }
}
