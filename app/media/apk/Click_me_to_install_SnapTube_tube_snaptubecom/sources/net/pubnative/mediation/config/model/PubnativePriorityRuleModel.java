package net.pubnative.mediation.config.model;

import java.util.List;
import java.util.Map;
/* loaded from: classes5.dex */
public class PubnativePriorityRuleModel implements Cloneable {
    public float expected_price;
    public int id;
    public boolean is_active = true;
    public String network_code;
    public Map<String, Object> params;
    public int priority;
    public List<Integer> segment_ids;
    public String type;

    public PubnativePriorityRuleModel clone() {
        try {
            return (PubnativePriorityRuleModel) super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new AssertionError();
        }
    }
}
