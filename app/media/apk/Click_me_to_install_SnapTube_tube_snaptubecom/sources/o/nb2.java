package o;

import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.snaptube.extractor.pluginlib.models.ExtractResult;
import com.snaptube.extractor.pluginlib.models.PageContext;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import java.util.ArrayList;
import java.util.List;
import o.ma2;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class nb2 implements oa3 {
    public final oa3 d;
    public final List e;

    public nb2(oa3 oa3Var, List list) {
        this.d = oa3Var;
        list = list == null ? new ArrayList() : list;
        list.add(new a(oa3Var));
        this.e = list;
    }

    public ExtractResult a(PageContext pageContext, boolean z, pd3 pd3Var) {
        xa2 d = xa2.d().f(pageContext).g(pd3Var).e(z).d();
        return new qc6(0, this.e, d).a(d);
    }

    public void b(String str) {
        ib2.b.f(str);
    }

    @Override // o.oa3
    public ExtractResult extract(PageContext pageContext, pd3 pd3Var) throws Exception {
        return a(pageContext, false, pd3Var);
    }

    @Override // o.ku3
    public JSONObject getInjectionCode(String str) throws Exception {
        return this.d.getInjectionCode(str);
    }

    @Override // o.oa3
    public boolean hostMatches(String str) {
        return this.d.hostMatches(str);
    }

    @Override // o.ku3
    public boolean isJavaScriptControlled(String str) {
        return this.d.isJavaScriptControlled(str);
    }

    @Override // o.oa3
    public boolean isUrlSupported(String str) {
        return this.d.isUrlSupported(str);
    }

    @Override // o.oa3
    public WebResourceResponse shouldInterceptRequest(WebResourceRequest webResourceRequest) {
        return this.d.shouldInterceptRequest(webResourceRequest);
    }

    @Override // o.oa3
    public boolean test(String str) {
        return this.d.test(str);
    }

    /* loaded from: classes4.dex */
    public class a implements ma2 {
        public final oa3 a;
        public boolean b = true;

        /* renamed from: o.nb2$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public class C0546a implements pd3 {
            public final /* synthetic */ pd3 d;

            public C0546a(pd3 pd3Var) {
                this.d = pd3Var;
            }

            @Override // o.pd3
            public void a(ExtractResult extractResult) {
                VideoInfo j = extractResult.j();
                if (j != null) {
                    j.setExtractFrom(VideoInfo.ExtractFrom.NETWORK);
                }
                this.d.a(extractResult);
            }
        }

        public a(oa3 oa3Var) {
            this.a = oa3Var;
            b();
        }

        @Override // o.ma2
        public ExtractResult a(ma2.a aVar) {
            xa2 request = aVar.request();
            ExtractResult extract = this.a.extract(request.a(), new C0546a(request.b()));
            VideoInfo j = extract.j();
            if (j != null) {
                j.setExtractFrom(VideoInfo.ExtractFrom.NETWORK);
            }
            return extract;
        }

        public final void b() {
        }
    }
}
