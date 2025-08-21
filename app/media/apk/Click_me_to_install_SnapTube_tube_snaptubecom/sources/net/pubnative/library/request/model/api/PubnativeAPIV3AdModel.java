package net.pubnative.library.request.model.api;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes5.dex */
public class PubnativeAPIV3AdModel implements Serializable {
    public List<PubnativeAPIV3DataModel> assets;
    public List<PubnativeAPIV3DataModel> beacons;
    public String link;
    public List<PubnativeAPIV3DataModel> meta;

    /* loaded from: classes5.dex */
    public interface Beacon {
        public static final String CLICK = "click";
        public static final String IMPRESSION = "impression";
    }

    public PubnativeAPIV3DataModel find(String str, List<PubnativeAPIV3DataModel> list) {
        if (list != null) {
            for (PubnativeAPIV3DataModel pubnativeAPIV3DataModel : list) {
                if (str.equals(pubnativeAPIV3DataModel.type)) {
                    return pubnativeAPIV3DataModel;
                }
            }
        }
        return null;
    }

    public List<PubnativeAPIV3DataModel> findAll(String str, List<PubnativeAPIV3DataModel> list) {
        ArrayList arrayList = null;
        if (list != null) {
            for (PubnativeAPIV3DataModel pubnativeAPIV3DataModel : list) {
                if (str.equals(pubnativeAPIV3DataModel.type)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(pubnativeAPIV3DataModel);
                }
            }
        }
        return arrayList;
    }

    public PubnativeAPIV3DataModel getAsset(String str) {
        return find(str, this.assets);
    }

    public List<PubnativeAPIV3DataModel> getBeacons(String str) {
        return findAll(str, this.beacons);
    }

    public PubnativeAPIV3DataModel getMeta(String str) {
        return find(str, this.meta);
    }
}
