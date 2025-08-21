package o;

import android.net.Uri;
import android.text.TextUtils;
import com.snaptube.extractor.pluginlib.common.ExtractException;
import com.snaptube.extractor.pluginlib.youtube.VideoDecipherInfo;
import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class e79 implements fe1 {
    @Override // o.fe1
    public ge1 a(String str, List list) {
        ge1 ge1Var = new ge1();
        ge1Var.a = new LinkedList();
        Uri build = Uri.parse("https://api.thejeu.com/v1/video/bsd2").buildUpon().appendQueryParameter("jsUrl", str).appendQueryParameter("source", "android").appendQueryParameter("v", String.valueOf(ax5.b())).build();
        try {
            String jSONArray = new JSONArray((Collection) list).toString();
            HashMap hashMap = new HashMap();
            hashMap.put("User-Agent", "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/127.0.0.0 Safari/537.36");
            hashMap.put("Content-Type", "application/json");
            String j = p73.f(build.toString(), hashMap, jSONArray, null).j();
            if (!TextUtils.isEmpty(j)) {
                JSONArray jSONArray2 = new JSONArray(j);
                for (int i = 0; i < jSONArray2.length(); i++) {
                    JSONObject jSONObject = jSONArray2.getJSONObject(i);
                    VideoDecipherInfo videoDecipherInfo = new VideoDecipherInfo();
                    videoDecipherInfo.setSignDecrypted(jSONObject.getString("signDecrypted"));
                    videoDecipherInfo.setSignEncrypted(jSONObject.getString("signEncrypted"));
                    ge1Var.a.add(videoDecipherInfo);
                }
            }
            if (ge1Var.a.isEmpty()) {
                j68.a(build.toString(), "YoutubeSignatureDecipher.decode()", null, j);
            }
            return ge1Var;
        } catch (IOException | JSONException e) {
            throw new ExtractException(7, e);
        }
    }

    @Override // o.fe1
    public boolean enable() {
        return gm3.d().g().f(ax5.a());
    }
}
