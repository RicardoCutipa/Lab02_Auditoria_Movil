package o;

import android.util.Base64;
import android.util.Log;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.util.ProductionEnv;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.wandoujia.base.utils.RxBus;
import java.nio.charset.Charset;
import retrofit2.Converter;
/* loaded from: classes3.dex */
public final class ik6 implements Converter {
    public static final String e = "ik6";
    public final ProtoAdapter a;
    public final h93 b;
    public final zf3 c;
    public String d;

    public ik6(ProtoAdapter protoAdapter, h93 h93Var, zf3 zf3Var) {
        this.a = protoAdapter;
        this.b = h93Var;
        this.c = zf3Var;
    }

    @Override // retrofit2.Converter
    /* renamed from: a */
    public Message convert(hk6 hk6Var) {
        Charset charset;
        ud0 source = hk6Var.source();
        source.request(Long.MAX_VALUE);
        qd0 clone = source.buffer().clone();
        try {
            Message message = (Message) this.a.decode(source);
            hk6Var.close();
            return message;
        } catch (Throwable th) {
            try {
                byte[] readByteArray = clone.readByteArray();
                fp4 contentType = hk6Var.contentType();
                if (contentType != null) {
                    charset = contentType.c();
                } else {
                    charset = null;
                }
                if (charset == null) {
                    charset = Charset.forName("UTF-8");
                }
                String str = new String(readByteArray, charset);
                String encodeToString = Base64.encodeToString(readByteArray, 0);
                String str2 = "Convert response body error, response string (in base64): " + encodeToString;
                if (!this.b.a() && !this.b.b(str)) {
                    this.c.g(new ReportPropertyBuilder().setEventName("NetworkBlockade").setAction("new_blockade").setProperty("base_url", this.d).setProperty("response", str).setProperty("response_base64", encodeToString).setProperty(SiteExtractLog.INFO_EXCEPTION_STACK, Log.getStackTraceString(th)));
                    String str3 = e;
                    ProductionEnv.errorLog(str3, str2, th);
                    ProductionEnv.errorLog(str3, "original response:" + str, th);
                    throw new RuntimeException(str2, th);
                }
                this.c.g(new ReportPropertyBuilder().setEventName("NetworkBlockade").setAction("blockade_detected").setProperty("base_url", this.d).setProperty("response", str).setProperty("response_base64", encodeToString).setProperty(SiteExtractLog.INFO_EXCEPTION_STACK, Log.getStackTraceString(th)));
                if (this.b.c()) {
                    RxBus.d().f(1034);
                    hk6Var.close();
                    return null;
                }
                if (this.b.a()) {
                    this.c.g(new ReportPropertyBuilder().setEventName("NetworkBlockade").setAction("bypass_fail").setProperty("base_url", this.d).setProperty("response", str).setProperty("response_base64", encodeToString).setProperty(SiteExtractLog.INFO_EXCEPTION_STACK, Log.getStackTraceString(th)));
                }
                String str32 = e;
                ProductionEnv.errorLog(str32, str2, th);
                ProductionEnv.errorLog(str32, "original response:" + str, th);
                throw new RuntimeException(str2, th);
            } catch (Throwable th2) {
                hk6Var.close();
                throw th2;
            }
        }
    }

    public void b(String str) {
        this.d = str;
    }
}
