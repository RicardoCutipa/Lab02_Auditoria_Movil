package com.wandoujia.em.common.proto.bookmark;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.protostuff.UninitializedMessageException;
import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import o.dr4;
import o.nz2;
import o.pm3;
import o.vu6;
import o.xj5;
/* loaded from: classes4.dex */
public final class Site implements Externalizable, dr4, vu6 {
    static final Site DEFAULT_INSTANCE = new Site();
    private static final HashMap<String, Integer> __fieldMap;
    private String backgroundColor;
    private String foregoundColor;
    private Boolean hot;
    private List<SiteIcon> icons;
    private Long timestamp;
    private String title;
    private String url;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("title", 1);
        hashMap.put("url", 2);
        hashMap.put("icons", 3);
        hashMap.put(TtmlNode.ATTR_TTS_BACKGROUND_COLOR, 4);
        hashMap.put("foregoundColor", 5);
        hashMap.put(CampaignEx.JSON_KEY_TIMESTAMP, 6);
        hashMap.put("hot", 7);
    }

    public Site() {
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static Site getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static vu6 getSchema() {
        return DEFAULT_INSTANCE;
    }

    @Override // o.dr4
    public vu6 cachedSchema() {
        return DEFAULT_INSTANCE;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Site.class != obj.getClass()) {
            return false;
        }
        Site site = (Site) obj;
        if (a(this.title, site.title) && a(this.url, site.url) && a(this.icons, site.icons) && a(this.backgroundColor, site.backgroundColor) && a(this.foregoundColor, site.foregoundColor) && a(this.timestamp, site.timestamp) && a(this.hot, site.hot)) {
            return true;
        }
        return false;
    }

    public String getBackgroundColor() {
        return this.backgroundColor;
    }

    public String getFieldName(int i) {
        switch (i) {
            case 1:
                return "title";
            case 2:
                return "url";
            case 3:
                return "icons";
            case 4:
                return TtmlNode.ATTR_TTS_BACKGROUND_COLOR;
            case 5:
                return "foregoundColor";
            case 6:
                return CampaignEx.JSON_KEY_TIMESTAMP;
            case 7:
                return "hot";
            default:
                return null;
        }
    }

    public int getFieldNumber(String str) {
        Integer num = __fieldMap.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public String getForegoundColor() {
        return this.foregoundColor;
    }

    public Boolean getHot() {
        return this.hot;
    }

    public List<SiteIcon> getIconsList() {
        return this.icons;
    }

    public Long getTimestamp() {
        return this.timestamp;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.title, this.url, this.icons, this.backgroundColor, this.foregoundColor, this.timestamp, this.hot});
    }

    public String messageFullName() {
        return Site.class.getName();
    }

    public String messageName() {
        return Site.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setBackgroundColor(String str) {
        this.backgroundColor = str;
    }

    public void setForegoundColor(String str) {
        this.foregoundColor = str;
    }

    public void setHot(Boolean bool) {
        this.hot = bool;
    }

    public void setIconsList(List<SiteIcon> list) {
        this.icons = list;
    }

    public void setTimestamp(Long l) {
        this.timestamp = l;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public String toString() {
        return "Site{title=" + this.title + ", url=" + this.url + ", icons=" + this.icons + ", backgroundColor=" + this.backgroundColor + ", foregoundColor=" + this.foregoundColor + ", timestamp=" + this.timestamp + ", hot=" + this.hot + '}';
    }

    public Class<Site> typeClass() {
        return Site.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    public Site(String str, String str2, String str3, String str4) {
        this.title = str;
        this.url = str2;
        this.backgroundColor = str3;
        this.foregoundColor = str4;
    }

    @Override // o.vu6
    public boolean isInitialized(Site site) {
        return (site.title == null || site.url == null || site.backgroundColor == null || site.foregoundColor == null) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, Site site) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            switch (b) {
                case 0:
                    return;
                case 1:
                    site.title = pm3Var.readString();
                    break;
                case 2:
                    site.url = pm3Var.readString();
                    break;
                case 3:
                    if (site.icons == null) {
                        site.icons = new ArrayList();
                    }
                    site.icons.add(pm3Var.c(null, SiteIcon.getSchema()));
                    break;
                case 4:
                    site.backgroundColor = pm3Var.readString();
                    break;
                case 5:
                    site.foregoundColor = pm3Var.readString();
                    break;
                case 6:
                    site.timestamp = Long.valueOf(pm3Var.readInt64());
                    break;
                case 7:
                    site.hot = Boolean.valueOf(pm3Var.readBool());
                    break;
                default:
                    pm3Var.a(b, this);
                    break;
            }
        }
    }

    @Override // o.vu6
    public Site newMessage() {
        return new Site();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, Site site) throws IOException {
        String str = site.title;
        if (str != null) {
            xj5Var.h(1, str, false);
            String str2 = site.url;
            if (str2 != null) {
                xj5Var.h(2, str2, false);
                List<SiteIcon> list = site.icons;
                if (list != null) {
                    for (SiteIcon siteIcon : list) {
                        if (siteIcon != null) {
                            xj5Var.d(3, siteIcon, SiteIcon.getSchema(), true);
                        }
                    }
                }
                String str3 = site.backgroundColor;
                if (str3 != null) {
                    xj5Var.h(4, str3, false);
                    String str4 = site.foregoundColor;
                    if (str4 != null) {
                        xj5Var.h(5, str4, false);
                        Long l = site.timestamp;
                        if (l != null) {
                            xj5Var.b(6, l.longValue(), false);
                        }
                        Boolean bool = site.hot;
                        if (bool != null) {
                            xj5Var.e(7, bool.booleanValue(), false);
                            return;
                        }
                        return;
                    }
                    throw new UninitializedMessageException(site);
                }
                throw new UninitializedMessageException(site);
            }
            throw new UninitializedMessageException(site);
        }
        throw new UninitializedMessageException(site);
    }
}
