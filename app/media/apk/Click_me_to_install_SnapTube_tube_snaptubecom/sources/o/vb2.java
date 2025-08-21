package o;

import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.snaptube.extractor.pluginlib.interfaces.IPartialExtractResultListenerWrapper;
import com.snaptube.extractor.pluginlib.models.ExtractResult;
import com.snaptube.extractor.pluginlib.models.PageContext;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class vb2 extends xw5 implements oa3 {

    /* loaded from: classes3.dex */
    public class a implements IPartialExtractResultListenerWrapper {
        public final /* synthetic */ pd3 a;

        public a(pd3 pd3Var) {
            this.a = pd3Var;
        }

        @Override // com.snaptube.extractor.pluginlib.interfaces.IPartialExtractResultListenerWrapper
        public void onPartialExtractResultUpdated(String str) {
            try {
                this.a.a(ExtractResult.a(new JSONObject(str)));
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    public vb2(Class cls, Object obj, Map map) {
        super(cls, obj, map);
    }

    private static Map h() {
        HashMap hashMap = new HashMap();
        xw5.e(hashMap, "hostMatches#String", String.class);
        xw5.e(hashMap, "isUrlSupported#String", String.class);
        xw5.e(hashMap, "isJavaScriptControlled#String", String.class);
        xw5.e(hashMap, "getInjectionCode#String", String.class);
        xw5.e(hashMap, "extract#String", String.class, Object.class);
        xw5.e(hashMap, "test#String", String.class);
        xw5.e(hashMap, "shouldInterceptRequest#WebResourceRequest", WebResourceRequest.class);
        return hashMap;
    }

    public static vb2 i(Object obj) {
        Class<?> cls = obj.getClass();
        try {
            return new vb2(cls, obj, xw5.g(cls, h()));
        } catch (NoSuchMethodException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // o.oa3
    public ExtractResult extract(PageContext pageContext, pd3 pd3Var) throws Exception {
        a aVar;
        if (pd3Var == null) {
            aVar = null;
        } else {
            aVar = new a(pd3Var);
        }
        String str = (String) f("extract#String", String.class, null, pageContext.s().toString(), aVar);
        if (str == null) {
            return null;
        }
        return ExtractResult.a(new JSONObject(str));
    }

    @Override // o.ku3
    public JSONObject getInjectionCode(String str) throws Exception {
        String str2 = (String) f("getInjectionCode#String", String.class, null, str);
        if (str2 == null) {
            return null;
        }
        return new JSONObject(str2);
    }

    @Override // o.oa3
    public boolean hostMatches(String str) {
        try {
            return ((Boolean) f("hostMatches#String", Boolean.class, Boolean.FALSE, str)).booleanValue();
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    @Override // o.ku3
    public boolean isJavaScriptControlled(String str) {
        try {
            return ((Boolean) f("isJavaScriptControlled#String", Boolean.class, Boolean.FALSE, str)).booleanValue();
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    @Override // o.oa3
    public boolean isUrlSupported(String str) {
        try {
            return ((Boolean) f("isUrlSupported#String", Boolean.class, Boolean.FALSE, str)).booleanValue();
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    @Override // o.oa3
    public WebResourceResponse shouldInterceptRequest(WebResourceRequest webResourceRequest) {
        try {
            return (WebResourceResponse) f("shouldInterceptRequest#WebResourceRequest", WebResourceResponse.class, null, webResourceRequest);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    @Override // o.oa3
    public boolean test(String str) {
        try {
            return ((Boolean) f("test#String", Boolean.class, Boolean.FALSE, str)).booleanValue();
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }
}
