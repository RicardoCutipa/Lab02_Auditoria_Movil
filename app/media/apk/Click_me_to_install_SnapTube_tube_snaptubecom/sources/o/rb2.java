package o;

import android.os.Handler;
import android.text.TextUtils;
import com.snaptube.extractor.pluginlib.models.ExtractError;
import com.snaptube.extractor.pluginlib.models.ExtractResult;
import com.snaptube.extractor.pluginlib.models.PageContext;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import java.util.concurrent.Executors;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class rb2 extends s40 {
    public final Handler d;
    public oa3 e;
    public final j4 f;
    public final j4 g;
    public final j4 h;

    /* loaded from: classes4.dex */
    public class a implements j4 {

        /* renamed from: o.rb2$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public class C0559a implements pd3 {
            public final /* synthetic */ nb3 d;
            public final /* synthetic */ String e;

            public C0559a(nb3 nb3Var, String str) {
                this.d = nb3Var;
                this.e = str;
            }

            @Override // o.pd3
            public void a(ExtractResult extractResult) {
                if (extractResult != null && extractResult.b() == ExtractError.OK) {
                    this.d.a(this.e, true, extractResult.v().toString(), false);
                }
            }
        }

        public a() {
        }

        @Override // o.j4
        public void a(String str, JSONObject jSONObject, String str2, nb3 nb3Var) {
            boolean z;
            PageContext b = PageContext.b(jSONObject);
            ExtractResult extractResult = new ExtractResult();
            if (rb2.this.e != null) {
                if (s40.c && hb9.B(b.j())) {
                    VideoInfo videoInfo = new VideoInfo();
                    videoInfo.setSource(b.j());
                    extractResult.r(b);
                    extractResult.u(videoInfo);
                    nb3Var.a(str2, true, extractResult.v().toString(), true);
                    return;
                }
                if (TextUtils.isEmpty(b.i("EXTRACT_POS"))) {
                    b.n("EXTRACT_POS", "web");
                }
                try {
                    extractResult = rb2.this.e.extract(b, new C0559a(nb3Var, str2));
                } catch (Throwable th) {
                    extractResult.q(th.getMessage());
                    extractResult.m(ExtractError.UNHANDLED_EXCEPTION);
                }
            } else {
                extractResult.m(ExtractError.NOT_SUPPORTED);
            }
            if (extractResult.b() == ExtractError.OK) {
                z = true;
            } else {
                z = false;
            }
            nb3Var.a(str2, z, extractResult.v().toString(), true);
        }
    }

    /* loaded from: classes4.dex */
    public class b implements j4 {
        public b() {
        }

        @Override // o.j4
        public void a(String str, JSONObject jSONObject, String str2, nb3 nb3Var) {
            String str3;
            String string = jSONObject.getString("url");
            boolean z = false;
            if (rb2.this.e == null) {
                nb3Var.a(str2, false, "site not supported", true);
                return;
            }
            try {
                z = rb2.this.e.test(string);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if (z) {
                str3 = "supported";
            } else {
                str3 = "url not supported";
            }
            nb3Var.a(str2, z, str3, true);
        }
    }

    /* loaded from: classes4.dex */
    public class c implements j4 {
        public c() {
        }

        @Override // o.j4
        public void a(String str, JSONObject jSONObject, String str2, nb3 nb3Var) {
            rb2.this.d.sendMessage(rb2.this.d.obtainMessage(24, jSONObject));
        }
    }

    public rb2(oa3 oa3Var, Handler handler) {
        super(Executors.newCachedThreadPool());
        a aVar = new a();
        this.f = aVar;
        b bVar = new b();
        this.g = bVar;
        c cVar = new c();
        this.h = cVar;
        this.e = oa3Var;
        this.d = handler;
        d("testUrl", bVar);
        d("extract", aVar);
        d("sendBgWebExtractResult", cVar);
    }
}
