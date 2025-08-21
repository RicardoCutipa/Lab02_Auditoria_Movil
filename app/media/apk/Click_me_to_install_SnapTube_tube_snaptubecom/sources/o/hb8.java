package o;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.webkit.CookieManager;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.snaptube.extractor.pluginlib.models.ExtractResult;
import com.snaptube.extractor.pluginlib.models.TrackerModel;
import com.snaptube.extractor.pluginlib.models.YouTubePlaybackModel;
import com.snaptube.extractor.pluginlib.models.YouTubePlaylist;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class hb8 extends s40 {
    public final j4 A;
    public final j4 B;
    public final j4 C;
    public final j4 D;
    public final j4 E;
    public final j4 F;
    public final j4 G;
    public final j4 H;
    public final j4 I;
    public final j4 J;
    public Map K;
    public Context d;
    public final Handler e;
    public final nb3 f;
    public Pair g;
    public String i;
    public ob3 p;
    public final j4 q;
    public final j4 r;
    public final j4 s;
    public final j4 t;
    public final j4 u;
    public final j4 v;
    public final j4 w;
    public final j4 x;
    public final j4 y;
    public final j4 z;
    public Map h = new HashMap();
    public int j = 200;
    public boolean k = false;
    public boolean l = true;
    public boolean m = false;
    public boolean n = true;

    /* renamed from: o  reason: collision with root package name */
    public boolean f572o = false;

    /* loaded from: classes4.dex */
    public class a implements j4 {
        public a() {
        }

        @Override // o.j4
        public void a(String str, JSONObject jSONObject, String str2, nb3 nb3Var) {
            Object obj = jSONObject.get("url");
            if (obj instanceof String) {
                String str3 = (String) obj;
                if (!TextUtils.isEmpty(str3)) {
                    if (hb8.this.g != null && TextUtils.equals((CharSequence) hb8.this.g.first, str3) && System.currentTimeMillis() - ((Long) hb8.this.g.second).longValue() < 10) {
                        return;
                    }
                    hb8.this.g = Pair.create(str3, Long.valueOf(System.currentTimeMillis()));
                    za4.a("UIModule", "intercept youtube: " + obj);
                    hb8.this.e.sendMessage(hb8.this.e.obtainMessage(21, obj));
                }
            }
        }
    }

    /* loaded from: classes4.dex */
    public class b implements j4 {
        public b() {
        }

        @Override // o.j4
        public void a(String str, JSONObject jSONObject, String str2, nb3 nb3Var) {
            String string = jSONObject.getString("eventName");
            u uVar = new u(str2, jSONObject.optBoolean("once", false));
            List list = (List) hb8.this.h.get(string);
            if (list == null) {
                list = new ArrayList();
                hb8.this.h.put(string, list);
            }
            list.add(uVar);
            List<String> list2 = (List) hb8.this.K.get(string);
            if (list2 != null && !list2.isEmpty()) {
                hb8.this.K.remove(string);
                for (String str3 : list2) {
                    hb8.this.t(string, str3);
                }
            }
        }
    }

    /* loaded from: classes4.dex */
    public class c implements j4 {
        public c() {
        }

        @Override // o.j4
        public void a(String str, JSONObject jSONObject, String str2, nb3 nb3Var) {
            jSONObject.put("callbackId", str2);
            hb8.this.e.sendMessage(hb8.this.e.obtainMessage(4, jSONObject));
        }
    }

    /* loaded from: classes4.dex */
    public class d implements j4 {
        public d() {
        }

        @Override // o.j4
        public void a(String str, JSONObject jSONObject, String str2, nb3 nb3Var) {
            hb8.this.e.sendMessage(hb8.this.e.obtainMessage(5, jSONObject));
        }
    }

    /* loaded from: classes4.dex */
    public class e implements j4 {
        public e() {
        }

        @Override // o.j4
        public void a(String str, JSONObject jSONObject, String str2, nb3 nb3Var) {
            hb8.this.e.sendMessage(hb8.this.e.obtainMessage(9, str2));
        }
    }

    /* loaded from: classes4.dex */
    public class f implements j4 {
        public f() {
        }

        @Override // o.j4
        public void a(String str, JSONObject jSONObject, String str2, nb3 nb3Var) {
            hb8.this.e.sendMessage(hb8.this.e.obtainMessage(16, jSONObject));
        }
    }

    /* loaded from: classes4.dex */
    public class g implements j4 {
        public g() {
        }

        @Override // o.j4
        public void a(String str, JSONObject jSONObject, String str2, nb3 nb3Var) {
            hb8.this.e.sendMessage(hb8.this.e.obtainMessage(17, str2));
        }
    }

    /* loaded from: classes4.dex */
    public class h implements j4 {
        public h() {
        }

        @Override // o.j4
        public void a(String str, JSONObject jSONObject, String str2, nb3 nb3Var) {
            hb8.this.e.sendMessage(hb8.this.e.obtainMessage(18, str2));
        }
    }

    /* loaded from: classes4.dex */
    public class i implements j4 {
        public i() {
        }

        @Override // o.j4
        public void a(String str, JSONObject jSONObject, String str2, nb3 nb3Var) {
            if (jSONObject.has("packages")) {
                JSONArray jSONArray = jSONObject.getJSONArray("packages");
                JSONArray jSONArray2 = new JSONArray();
                for (int i = 0; i < jSONArray.length(); i++) {
                    String string = jSONArray.getString(i);
                    try {
                        hb8.this.d.getPackageManager().getPackageInfo(string, 0);
                        jSONArray2.put(string);
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                }
                nb3Var.a(str2, true, jSONArray2.toString(), true);
                return;
            }
            nb3Var.a(str2, false, "Lack of param key: packageList", true);
        }
    }

    /* loaded from: classes4.dex */
    public class j implements j4 {
        public j() {
        }

        @Override // o.j4
        public void a(String str, JSONObject jSONObject, String str2, nb3 nb3Var) {
            hb8.this.e.sendMessage(hb8.this.e.obtainMessage(22, str2));
        }
    }

    /* loaded from: classes4.dex */
    public class k implements j4 {
        public k() {
        }

        @Override // o.j4
        public void a(String str, JSONObject jSONObject, String str2, nb3 nb3Var) {
            boolean z;
            boolean z2;
            if (hb8.this.p != null) {
                z = hb8.this.p.a();
                z2 = hb8.this.p.b();
            } else {
                z = false;
                z2 = false;
            }
            hb8 hb8Var = hb8.this;
            hb8Var.i = "    {\n      \"features\": [\n        {\n          \"name\": \"youtube-webview-playlist\",\n          \"enabled\": " + hb8.this.l + ",\n          \"config\": {\n            \"batch_size\": " + hb8.this.j + ",\n            \"request_list_info\": true,\n            \"auto_multi_select\": " + hb8.this.k + "\n          }\n        },\n        {\n          \"name\": \"youtube-intercept-playback\",\n          \"enabled\": " + hb8.this.m + "\n        },\n        {\n          \"name\": \"youtube-intercept-video\",\n          \"config\": {\n            \"enabled\": " + z + "\n          }\n        },\n        {\n          \"name\": \"youtube-intercept-playlist\",\n          \"config\": {\n            \"enabled\": " + z2 + "\n          }\n        },\n        {\n          \"name\": \"youtube-download-availability\",\n          \"enabled\": " + hb8.this.n + "\n        },\n        {\n          \"name\": \"facebook_video_multi_resolution\",\n          \"config\": {\n            \"enabled\": " + hb8.this.f572o + "\n          }\n        }\n      ]\n    }";
            nb3Var.a(str2, true, hb8.this.i, true);
        }
    }

    /* loaded from: classes4.dex */
    public class l implements j4 {
        public l() {
        }

        @Override // o.j4
        public void a(String str, JSONObject jSONObject, String str2, nb3 nb3Var) {
            hb8.this.e.sendMessage(hb8.this.e.obtainMessage(23, str2));
        }
    }

    /* loaded from: classes4.dex */
    public class m implements j4 {
        public m() {
        }

        @Override // o.j4
        public void a(String str, JSONObject jSONObject, String str2, nb3 nb3Var) {
            nb3Var.a(str2, true, CookieManager.getInstance().getCookie(jSONObject.getString("url")), true);
        }
    }

    /* loaded from: classes4.dex */
    public class n implements j4 {
        public n() {
        }

        @Override // o.j4
        public void a(String str, JSONObject jSONObject, String str2, nb3 nb3Var) {
            String string = jSONObject.getString(RemoteConfigConstants$ResponseFieldKey.STATE);
            string.hashCode();
            char c = 65535;
            switch (string.hashCode()) {
                case -1093137694:
                    if (string.equals("MULTI_SELECT")) {
                        c = 0;
                        break;
                    }
                    break;
                case 807292011:
                    if (string.equals("INACTIVE")) {
                        c = 1;
                        break;
                    }
                    break;
                case 1054633244:
                    if (string.equals("LOADING")) {
                        c = 2;
                        break;
                    }
                    break;
                case 1925346054:
                    if (string.equals("ACTIVE")) {
                        c = 3;
                        break;
                    }
                    break;
                case 2130809258:
                    if (string.equals("HIDDEN")) {
                        c = 4;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    hb8.this.e.sendMessage(hb8.this.e.obtainMessage(1, 4, 0));
                    return;
                case 1:
                    hb8.this.e.sendMessage(hb8.this.e.obtainMessage(1, 2, 0));
                    return;
                case 2:
                    hb8.this.e.sendMessage(hb8.this.e.obtainMessage(1, 5, 0));
                    return;
                case 3:
                    hb8.this.e.sendMessage(hb8.this.e.obtainMessage(1, 1, 0));
                    return;
                case 4:
                    hb8.this.e.sendMessage(hb8.this.e.obtainMessage(1, 3, 0));
                    return;
                default:
                    Log.w("UIModule", "unknown download button state: " + string);
                    return;
            }
        }
    }

    /* loaded from: classes4.dex */
    public class o implements j4 {
        public o() {
        }

        @Override // o.j4
        public void a(String str, JSONObject jSONObject, String str2, nb3 nb3Var) {
            hb8.this.e.sendMessage(hb8.this.e.obtainMessage(2, jSONObject));
        }
    }

    /* loaded from: classes4.dex */
    public class p implements j4 {
        public p() {
        }

        @Override // o.j4
        public void a(String str, JSONObject jSONObject, String str2, nb3 nb3Var) {
            ExtractResult a = ExtractResult.a(jSONObject);
            hb8.this.e.sendMessage(hb8.this.e.obtainMessage(3, a));
            d78.o(a);
        }
    }

    /* loaded from: classes4.dex */
    public class q implements j4 {
        public q() {
        }

        @Override // o.j4
        public void a(String str, JSONObject jSONObject, String str2, nb3 nb3Var) {
            hb8.this.e.sendMessage(hb8.this.e.obtainMessage(6, YouTubePlaylist.b(jSONObject)));
        }
    }

    /* loaded from: classes4.dex */
    public class r implements j4 {
        public r() {
        }

        @Override // o.j4
        public void a(String str, JSONObject jSONObject, String str2, nb3 nb3Var) {
            hb8.this.e.sendMessage(hb8.this.e.obtainMessage(7, jSONObject.getString("share_url")));
        }
    }

    /* loaded from: classes4.dex */
    public class s implements j4 {
        public s() {
        }

        @Override // o.j4
        public void a(String str, JSONObject jSONObject, String str2, nb3 nb3Var) {
            hb8.this.e.sendMessage(hb8.this.e.obtainMessage(8, TrackerModel.b(jSONObject)));
        }
    }

    /* loaded from: classes4.dex */
    public class t implements j4 {
        public t() {
        }

        @Override // o.j4
        public void a(String str, JSONObject jSONObject, String str2, nb3 nb3Var) {
            hb8.this.e.sendMessage(hb8.this.e.obtainMessage(19, YouTubePlaybackModel.b(jSONObject)));
        }
    }

    /* loaded from: classes4.dex */
    public static class u {
        public String a;
        public boolean b;

        public u(String str, boolean z) {
            this.a = str;
            this.b = z;
        }

        public boolean b() {
            return this.b;
        }
    }

    public hb8(Context context, Handler handler, nb3 nb3Var) {
        k kVar = new k();
        this.q = kVar;
        m mVar = new m();
        this.r = mVar;
        n nVar = new n();
        this.s = nVar;
        o oVar = new o();
        this.t = oVar;
        p pVar = new p();
        this.u = pVar;
        q qVar = new q();
        this.v = qVar;
        r rVar = new r();
        this.w = rVar;
        s sVar = new s();
        this.x = sVar;
        t tVar = new t();
        this.y = tVar;
        a aVar = new a();
        this.z = aVar;
        b bVar = new b();
        this.A = bVar;
        c cVar = new c();
        this.B = cVar;
        d dVar = new d();
        this.C = dVar;
        e eVar = new e();
        this.D = eVar;
        f fVar = new f();
        this.E = fVar;
        g gVar = new g();
        this.F = gVar;
        h hVar = new h();
        this.G = hVar;
        i iVar = new i();
        this.H = iVar;
        j jVar = new j();
        this.I = jVar;
        l lVar = new l();
        this.J = lVar;
        this.K = new HashMap();
        this.d = context;
        this.e = handler;
        this.f = nb3Var;
        d("setDownloadButtonState", nVar);
        d("showExtractionProgress", oVar);
        d("showExtractionResult", pVar);
        d("listen", bVar);
        d("getCookie", mVar);
        d("showShare", cVar);
        d("doShare", dVar);
        d("getFeatureList", kVar);
        d("sendYouTubePlaylist", qVar);
        d("setShareUrl", rVar);
        d("trackEvent", sVar);
        d("getUserToken", eVar);
        d("showLogin", fVar);
        d("vibrate", gVar);
        d("navigateBack", hVar);
        d("detectInstalledApps", iVar);
        d("interceptPlayback", tVar);
        d("interceptYoutube", aVar);
        d("getDownloadBtnText", jVar);
        d("showClickGrayBtnToast", lVar);
    }

    public void A(boolean z) {
        this.l = z;
    }

    @Override // o.s40
    public void c() {
        super.c();
        this.K.clear();
    }

    @Override // o.s40
    public void e() {
        this.h.clear();
        this.K.clear();
    }

    public void t(String str, String str2) {
        List list = (List) this.h.get(str);
        boolean z = false;
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                u uVar = (u) it2.next();
                this.f.a(uVar.a, true, str2, uVar.b());
                if (uVar.b()) {
                    it2.remove();
                }
                z = true;
            }
            if (list.size() == 0) {
                this.h.remove(str);
            }
        }
        if (!z) {
            List list2 = (List) this.K.get(str);
            if (list2 == null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(str2);
                this.K.put(str, arrayList);
                return;
            }
            list2.add(str2);
        }
    }

    public void u(boolean z) {
        this.k = z;
    }

    public void v(int i2) {
        this.j = i2;
    }

    public void w(boolean z) {
        this.f572o = z;
    }

    public void x(ob3 ob3Var) {
        this.p = ob3Var;
    }

    public void y(boolean z) {
        this.n = z;
    }

    public void z(boolean z) {
        this.m = z;
    }
}
