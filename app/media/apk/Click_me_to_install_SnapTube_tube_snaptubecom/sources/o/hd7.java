package o;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.snaptube.extractor.pluginlib.PluginProvider;
import com.snaptube.extractor.pluginlib.models.ExtractResult;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.PageContext;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.premium.extractor.ExtractorException;
import com.snaptube.premium.extractor.TraceContext;
import com.snaptube.util.ProductionEnv;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class hd7 implements oa3, kh3 {
    public static final String g = PluginProvider.class.getName();
    public volatile oa3[] d = {null, null};
    public volatile kh3[] e = {null, null};
    public final boolean f = false;

    public hd7(Context context) {
        g(context);
    }

    public static String b(int i) {
        if (i == 0) {
            return "plugin";
        }
        if (i == 1) {
            return "native";
        }
        return "unknow";
    }

    public static boolean e(PageContext pageContext, ExtractResult extractResult) {
        VideoInfo videoInfo;
        if (TextUtils.isEmpty(pageContext.j())) {
            return false;
        }
        if (extractResult != null) {
            videoInfo = extractResult.j();
        } else {
            videoInfo = null;
        }
        if (videoInfo == null) {
            return false;
        }
        if (TextUtils.isEmpty(videoInfo.getSource())) {
            videoInfo.setSource(pageContext.j());
        }
        if (!VideoInfo.isVideoInfoValid(videoInfo)) {
            return false;
        }
        return true;
    }

    public static /* synthetic */ void f(pd3 pd3Var, ExtractResult extractResult) {
        if (extractResult != null && TextUtils.equals("url_redirect_success", extractResult.f())) {
            PageContext g2 = extractResult.g();
            if (g2 != null) {
                String i = g2.i("redirected_url");
                if (!TextUtils.isEmpty(i)) {
                    ig8.a.b(g2.j(), i);
                    return;
                }
                return;
            }
            return;
        }
        pd3Var.a(extractResult);
    }

    public String c() {
        boolean z;
        StringBuilder sb = new StringBuilder();
        sb.append("PluginExtractor: ");
        boolean z2 = false;
        if (this.d[0] == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(" NativeExtractor: ");
        if (this.d[1] == null) {
            z2 = true;
        }
        sb.append(z2);
        return sb.toString();
    }

    public final WebResourceResponse d(oa3 oa3Var, WebResourceRequest webResourceRequest) {
        try {
            WebResourceResponse shouldInterceptRequest = oa3Var.shouldInterceptRequest(webResourceRequest);
            if (shouldInterceptRequest != null) {
                return shouldInterceptRequest;
            }
            return null;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    @Override // o.oa3
    public ExtractResult extract(PageContext pageContext, final pd3 pd3Var) throws Exception {
        int i;
        ExtractResult extract;
        za2 za2Var = new za2();
        if (this.d[0] == null) {
            i = 2;
        } else {
            i = 1;
        }
        ExtractorException extractorException = null;
        for (int i2 = 0; i2 < i; i2++) {
            for (int i3 = 0; i3 < this.d.length; i3++) {
                oa3 oa3Var = this.d[i3];
                String b = b(i3);
                if (oa3Var != null) {
                    try {
                        TraceContext.log("start extract form", b);
                        if (pd3Var == null) {
                            extract = oa3Var.extract(pageContext, null);
                        } else {
                            extract = oa3Var.extract(pageContext, new pd3() { // from class: o.gd7
                                @Override // o.pd3
                                public final void a(ExtractResult extractResult) {
                                    hd7.f(pd3.this, extractResult);
                                }
                            });
                        }
                        za2Var.x(extract);
                        if (extract != null && extract.j() != null && !TextUtils.isEmpty(extract.j().getExtractorType())) {
                            b = b + ";" + za2Var.j().getExtractorType();
                        }
                        za2Var.y(b);
                        if (e(pageContext, za2Var)) {
                            return za2Var;
                        }
                    } catch (Throwable th) {
                        if (extractorException == null) {
                            if (th instanceof InvocationTargetException) {
                                extractorException = new ExtractorException(th.getTargetException(), b);
                            } else {
                                extractorException = new ExtractorException(th, b);
                            }
                            TraceContext.save();
                        } else {
                            TraceContext.restore();
                        }
                        th.printStackTrace();
                    }
                }
            }
        }
        if (extractorException == null) {
            return za2Var;
        }
        throw extractorException;
    }

    public final void g(Context context) {
        jy5 k = jy5.k(context.getClassLoader(), g);
        if (k == null) {
            return;
        }
        try {
            vb2 h = k.h();
            dm8 j = k.j();
            if (h != null && j != null) {
                this.d[1] = h;
                this.e[1] = j;
            }
        } catch (Throwable th) {
            ProductionEnv.throwExceptForDebugging("UnExpectedException", th);
        }
    }

    @Override // o.ku3
    public JSONObject getInjectionCode(String str) throws Exception {
        oa3[] oa3VarArr;
        for (oa3 oa3Var : this.d) {
            if (oa3Var != null) {
                try {
                    JSONObject injectionCode = oa3Var.getInjectionCode(str);
                    if (injectionCode != null) {
                        return injectionCode;
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
        return null;
    }

    @Override // o.kh3
    public Format getMuxAudioFormat(Format format, List<Format> list) {
        kh3[] kh3VarArr;
        for (kh3 kh3Var : this.e) {
            if (kh3Var != null) {
                try {
                    return kh3Var.getMuxAudioFormat(format, list);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
        return null;
    }

    public boolean h(ClassLoader classLoader) {
        vb2 h;
        dm8 j;
        jy5 k = jy5.k(classLoader, g);
        if (k == null || (h = k.h()) == null || (j = k.j()) == null) {
            return false;
        }
        this.d[0] = h;
        this.e[0] = j;
        return true;
    }

    @Override // o.oa3
    public boolean hostMatches(String str) {
        oa3[] oa3VarArr;
        for (oa3 oa3Var : this.d) {
            if (oa3Var != null) {
                try {
                    return oa3Var.hostMatches(str);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
        return false;
    }

    @Override // o.kh3
    public boolean isFormatNeedMux(Format format) {
        kh3[] kh3VarArr;
        for (kh3 kh3Var : this.e) {
            if (kh3Var != null) {
                try {
                    return kh3Var.isFormatNeedMux(format);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
        return false;
    }

    @Override // o.ku3
    public boolean isJavaScriptControlled(String str) {
        oa3[] oa3VarArr;
        for (oa3 oa3Var : this.d) {
            if (oa3Var != null) {
                try {
                    return oa3Var.isJavaScriptControlled(str);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
        return false;
    }

    @Override // o.oa3
    public boolean isUrlSupported(String str) {
        oa3[] oa3VarArr;
        for (oa3 oa3Var : this.d) {
            if (oa3Var != null) {
                try {
                    return oa3Var.isUrlSupported(str);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
        return false;
    }

    @Override // o.oa3
    public WebResourceResponse shouldInterceptRequest(WebResourceRequest webResourceRequest) {
        oa3 oa3Var = this.d[0];
        oa3 oa3Var2 = this.d[1];
        if (oa3Var != null) {
            return d(oa3Var, webResourceRequest);
        }
        if (oa3Var2 != null) {
            return d(oa3Var2, webResourceRequest);
        }
        return null;
    }

    @Override // o.oa3
    public boolean test(String str) {
        oa3[] oa3VarArr;
        for (oa3 oa3Var : this.d) {
            if (oa3Var != null) {
                try {
                    if (oa3Var.test(str)) {
                        return true;
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
        return false;
    }
}
