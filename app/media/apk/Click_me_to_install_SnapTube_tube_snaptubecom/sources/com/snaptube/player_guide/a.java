package com.snaptube.player_guide;

import android.text.TextUtils;
import com.snaptube.ads_log_v2.AdForm;
import com.snaptube.ads_log_v2.AdRequestType;
import com.snaptube.ads_log_v2.ResourcesType;
import com.snaptube.downloader.data.LanguageString;
import com.snaptube.player_guide.IPlayerGuideConfig;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import o.av3;
import o.d03;
import o.g83;
import o.h83;
import o.qv3;
/* loaded from: classes3.dex */
public class a implements h83 {
    public final IPlayerGuideConfig.a a;
    public final String b;
    public final String c;
    public final String d;
    public final Map e;

    public a(IPlayerGuideConfig.a aVar, String str, Map map) {
        this.a = aVar;
        this.e = map;
        this.d = str;
        this.b = h.g(aVar, IPlayerGuideConfig.Key.APP_NAME.getName(), "");
        this.c = aVar.a.getName();
    }

    public final String a(String str) {
        String g = h.g(this.a, str, null);
        if (TextUtils.isEmpty(g)) {
            return g;
        }
        try {
            av3 b = new qv3().b(g);
            if (b.o()) {
                return g;
            }
            return ((LanguageString) d03.d(b, LanguageString.class)).get();
        } catch (Exception e) {
            e.printStackTrace();
            return g;
        }
    }

    @Override // o.h83
    public String getAdBannerUrl() {
        return h.g(this.a, IPlayerGuideConfig.Key.IMAGE_URL.getName(), null);
    }

    @Override // o.h83
    public String getAdCTA() {
        return a(IPlayerGuideConfig.Key.CTA.getName());
    }

    @Override // o.h83
    public AdForm getAdForm() {
        if (TextUtils.isEmpty(this.d)) {
            return null;
        }
        return AdForm.getAdForm(this.d);
    }

    @Override // o.h83
    public String getAdIconUrl() {
        return h.g(this.a, IPlayerGuideConfig.Key.ICON_URL.getName(), null);
    }

    @Override // o.h83
    public String getAdPlacementId() {
        return null;
    }

    @Override // o.h83
    public String getAdPos() {
        return this.c;
    }

    @Override // o.h83
    public String getAdPosParent() {
        return this.a.a.getParentName();
    }

    @Override // o.h83
    public String getAdProvider() {
        return null;
    }

    @Override // o.h83
    public String getAdSubtitle() {
        return a(IPlayerGuideConfig.Key.SUBTITLE.getName());
    }

    @Override // o.h83
    public String getAdTitle() {
        return a(IPlayerGuideConfig.Key.TITLE.getName());
    }

    @Override // o.h83
    public /* synthetic */ List getClickCallbacks() {
        return g83.a(this);
    }

    @Override // o.h83
    public Map getExtras() {
        return this.e;
    }

    @Override // o.h83
    public Integer getFilledOrder() {
        return null;
    }

    @Override // o.h83
    public String getGlobalId() {
        return null;
    }

    @Override // o.h83
    public /* synthetic */ String getGroupId() {
        return g83.b(this);
    }

    @Override // o.h83
    public String getGuideType() {
        return h.g(this.a, IPlayerGuideConfig.Key.TYPE.getName(), null);
    }

    @Override // o.h83
    public /* synthetic */ List getImpressionCallbacks() {
        return g83.c(this);
    }

    @Override // o.h83
    public Integer getLayerIndex() {
        return null;
    }

    @Override // o.h83
    public String getPackageName() {
        return h.g(this.a, IPlayerGuideConfig.Key.PACKAGE_NAME.getName(), null);
    }

    @Override // o.h83
    public Float getPrice() {
        return Float.valueOf(-1.0f);
    }

    @Override // o.h83
    public String getRealAdPos() {
        return this.c;
    }

    @Override // o.h83
    public String getReportAdPosName() {
        if (this.b != null && !TextUtils.isEmpty(this.c) && this.c.endsWith(this.b.toLowerCase(Locale.ENGLISH))) {
            String str = this.c;
            return str.substring(0, str.lastIndexOf("_"));
        }
        return this.c;
    }

    @Override // o.h83
    public AdRequestType getRequestType() {
        return null;
    }

    @Override // o.h83
    public String getResourcesSubtype() {
        return null;
    }

    @Override // o.h83
    public ResourcesType getResourcesType() {
        return ResourcesType.GUIDE;
    }

    @Override // o.h83
    public String getUrlType() {
        return null;
    }

    @Override // o.h83
    public String getVideoDesc() {
        return null;
    }

    @Override // o.h83
    public String getVideoTitle() {
        return null;
    }

    @Override // o.h83
    public String getWaterfallConfig() {
        return null;
    }

    @Override // o.h83
    public Boolean isVirtualRequest() {
        return null;
    }
}
