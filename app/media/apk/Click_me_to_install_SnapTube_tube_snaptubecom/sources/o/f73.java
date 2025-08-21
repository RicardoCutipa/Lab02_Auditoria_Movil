package o;

import com.google.firebase.perf.FirebasePerformance;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.video.videoextractor.net.HttpHeader;
import com.snaptube.video.videoextractor.net.HttpRequest;
import com.vungle.ads.internal.ui.AdActivity;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.Executors;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class f73 extends s40 {
    public kh d;
    public final j4 e;

    /* loaded from: classes4.dex */
    public class a implements j4 {
        public a() {
        }

        @Override // o.j4
        public void a(String str, JSONObject jSONObject, String str2, nb3 nb3Var) {
            HttpRequest httpRequest = new HttpRequest();
            httpRequest.setUrl(jSONObject.getString("url"));
            httpRequest.setMethod(jSONObject.optString("method", FirebasePerformance.HttpMethod.GET));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(AdActivity.REQUEST_KEY_EXTRA, jSONObject);
            String optString = jSONObject.optString("userAgent", "Mozilla/5.0 (Linux; Android 5.1; Google Nexus 5 - 5.1.0 - API 22 - 1080x1920 Build/LMY47D) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/49.0.2623.91 Mobile Safari/537.36");
            ArrayList arrayList = new ArrayList();
            arrayList.add(new HttpHeader("User-Agent", optString));
            if (jSONObject.has(Format.Fields.HEADERS)) {
                JSONArray jSONArray = jSONObject.getJSONArray(Format.Fields.HEADERS);
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                    arrayList.add(new HttpHeader(jSONObject3.getString("name"), jSONObject3.getString("value")));
                }
            }
            httpRequest.setHeaders(arrayList);
            httpRequest.setData(jSONObject.optString("body"));
            try {
                j73 a = f73.this.d.a(httpRequest);
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("statusCode", a.h());
                JSONArray jSONArray2 = new JSONArray();
                for (HttpHeader httpHeader : a.e()) {
                    JSONObject jSONObject5 = new JSONObject();
                    jSONObject5.put("name", httpHeader.getName());
                    jSONObject5.put("value", httpHeader.getValue());
                    jSONArray2.put(jSONObject5);
                }
                jSONObject4.put(Format.Fields.HEADERS, jSONArray2);
                jSONObject4.put("body", a.j());
                nb3Var.a(str2, true, jSONObject4.toString(), true);
            } catch (IOException e) {
                jSONObject2.put("error", "io exception: " + e.getMessage());
                nb3Var.a(str2, false, jSONObject2.toString(), true);
            }
        }
    }

    public f73() {
        super(Executors.newCachedThreadPool());
        this.d = new kh();
        a aVar = new a();
        this.e = aVar;
        d("execute", aVar);
    }

    @Override // o.s40
    public void c() {
        super.c();
        this.d.b();
    }
}
