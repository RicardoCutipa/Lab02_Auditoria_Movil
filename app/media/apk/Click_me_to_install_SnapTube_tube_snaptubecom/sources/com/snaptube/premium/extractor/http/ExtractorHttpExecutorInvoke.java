package com.snaptube.premium.extractor.http;

import androidx.annotation.Keep;
import com.snaptube.extractor.pluginlib.common.HostAppHttpExecutor;
import com.snaptube.util.ProductionEnv;
import com.snaptube.video.videoextractor.net.HttpRequest;
import java.io.IOException;
import java.util.Map;
import kotlin.Metadata;
import kotlin.b;
import o.cr3;
import o.d03;
import o.i14;
import o.ie5;
import o.nf1;
import o.tu2;
import org.jetbrains.annotations.NotNull;
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001b\u0010\u000e\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/snaptube/premium/extractor/http/ExtractorHttpExecutorInvoke;", "", "<init>", "()V", "", "httpRequestString", "", "requestString", "(Ljava/lang/String;)Ljava/util/Map;", "Lo/ie5;", "okHttpExecutor$delegate", "Lo/i14;", "getOkHttpExecutor", "()Lo/ie5;", "okHttpExecutor", "Companion", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class ExtractorHttpExecutorInvoke {
    @NotNull
    public static final a Companion = new a(null);
    @NotNull
    private static final String TAG = "ExtractorHttpExecutorInvoke";
    @NotNull
    private final i14 okHttpExecutor$delegate = b.b(new tu2() { // from class: com.snaptube.premium.extractor.http.ExtractorHttpExecutorInvoke$okHttpExecutor$2
        @Override // o.tu2
        @NotNull
        public final ie5 invoke() {
            return new ie5();
        }
    });

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    private final ie5 getOkHttpExecutor() {
        return (ie5) this.okHttpExecutor$delegate.getValue();
    }

    @NotNull
    public final Map<String, String> requestString(@NotNull String str) {
        cr3.f(str, "httpRequestString");
        ProductionEnv.d(TAG, "requestString >> " + str);
        HttpRequest httpRequest = (HttpRequest) d03.g().k(str, HttpRequest.class);
        if (httpRequest != null) {
            Map<String, String> e = HostAppHttpExecutor.e(d03.g(), getOkHttpExecutor().a(httpRequest));
            cr3.e(e, "responseToMap(getGson(), response)");
            return e;
        }
        throw new IOException("httpRequestString is empty");
    }
}
