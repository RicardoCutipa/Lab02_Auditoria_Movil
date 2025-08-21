package o;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.premium.sites.SiteInfo;
import com.snaptube.premium.sites.SpeeddialInfo;
import com.wandoujia.em.common.proto.bookmark.Site;
import com.wandoujia.em.common.proto.bookmark.SiteIcon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class m51 {
    public static String a(List list) {
        JSONArray jSONArray = new JSONArray();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            SiteInfo siteInfo = (SiteInfo) it2.next();
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("url", siteInfo.getUrl());
                jSONObject.put(CampaignEx.JSON_KEY_TIMESTAMP, siteInfo.getTimestamp());
                jSONArray.put(jSONObject);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return jSONArray.toString();
    }

    public static List b(List list, int i) {
        String str;
        String str2;
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                Site site = (Site) it2.next();
                String str3 = "";
                String str4 = str3;
                for (SiteIcon siteIcon : site.getIconsList()) {
                    if (siteIcon.getSize().equals("small")) {
                        str3 = siteIcon.getUrl();
                    } else if (siteIcon.getSize().equals("large")) {
                        str4 = siteIcon.getUrl();
                    }
                }
                String backgroundColor = site.getBackgroundColor();
                String foregoundColor = site.getForegoundColor();
                if (backgroundColor.equals("#00000000")) {
                    str = "";
                } else {
                    str = backgroundColor;
                }
                if (foregoundColor.equals("#00000000")) {
                    str2 = "";
                } else {
                    str2 = foregoundColor;
                }
                arrayList.add(new SiteInfo(site.getUrl(), site.getTitle(), str3, str4, str, str2, i, site.getTimestamp().longValue(), site.getHot().booleanValue()));
            }
        }
        return arrayList;
    }

    public static List c(List list, int i) {
        List<SiteInfo> b = b(list, i);
        ArrayList arrayList = new ArrayList();
        for (SiteInfo siteInfo : b) {
            arrayList.add(new SpeeddialInfo(siteInfo));
        }
        return arrayList;
    }
}
