package net.pubnative.mediation.config.model;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
/* loaded from: classes5.dex */
public class SnaptubePubnativeConfigAPIResponseModel implements Serializable {
    public String _version;
    public List<ModelItem> config;
    public Map<String, Integer> segment;

    /* loaded from: classes5.dex */
    public class ModelItem implements Serializable {
        public String name;
        public PubnativeConfigAPIResponseModel value;

        public ModelItem() {
        }
    }
}
