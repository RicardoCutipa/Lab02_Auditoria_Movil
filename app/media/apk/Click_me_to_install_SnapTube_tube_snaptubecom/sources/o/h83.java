package o;

import com.snaptube.ads_log_v2.AdForm;
import com.snaptube.ads_log_v2.AdRequestType;
import com.snaptube.ads_log_v2.ResourcesType;
import java.util.List;
import java.util.Map;
/* loaded from: classes3.dex */
public interface h83 {
    String getAdBannerUrl();

    String getAdCTA();

    AdForm getAdForm();

    String getAdIconUrl();

    String getAdPlacementId();

    String getAdPos();

    String getAdPosParent();

    String getAdProvider();

    String getAdSubtitle();

    String getAdTitle();

    List getClickCallbacks();

    Map getExtras();

    Integer getFilledOrder();

    String getGlobalId();

    String getGroupId();

    String getGuideType();

    List getImpressionCallbacks();

    Integer getLayerIndex();

    String getPackageName();

    Float getPrice();

    String getRealAdPos();

    String getReportAdPosName();

    AdRequestType getRequestType();

    String getResourcesSubtype();

    ResourcesType getResourcesType();

    String getUrlType();

    String getVideoDesc();

    String getVideoTitle();

    String getWaterfallConfig();

    Boolean isVirtualRequest();
}
