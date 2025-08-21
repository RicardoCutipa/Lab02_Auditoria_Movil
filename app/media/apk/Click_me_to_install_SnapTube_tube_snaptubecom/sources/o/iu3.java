package o;

import android.text.TextUtils;
import com.snaptube.extractor.pluginlib.sites.resources.SiteInjectCode;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class iu3 implements ku3 {
    public final SiteInjectCode d;

    public iu3(SiteInjectCode siteInjectCode) {
        this.d = siteInjectCode;
    }

    public final JSONObject a(SiteInjectCode siteInjectCode) {
        String code;
        JSONObject jSONObject = new JSONObject();
        try {
            if (gm3.d().f().i()) {
                code = SiteInjectCode.COMMON_LEGACY.getCode();
            } else {
                code = SiteInjectCode.COMMON.getCode();
            }
            jSONObject.put("source", String.format("%s!(function(app){%s})(common)", code, siteInjectCode.getCode()));
            jSONObject.put("file", String.format("sites/%s.js", siteInjectCode.getName()));
            jSONObject.put("name", siteInjectCode.getName());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    @Override // o.ku3
    public JSONObject getInjectionCode(String str) {
        SiteInjectCode siteInjectCode = this.d;
        if (siteInjectCode != null && !TextUtils.isEmpty(siteInjectCode.getCode())) {
            return a(this.d);
        }
        return null;
    }

    @Override // o.ku3
    public boolean isJavaScriptControlled(String str) {
        try {
            if (getInjectionCode(str) == null) {
                return false;
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
