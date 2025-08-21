package o;

import com.wandoujia.rpc.http.exception.HttpException;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;
import org.apache.http.Header;
import org.apache.http.HttpResponse;
import org.jsoup.helper.HttpConnection;
/* loaded from: classes4.dex */
public class kw2 implements u46 {
    @Override // o.u46
    /* renamed from: a */
    public byte[] process(HttpResponse httpResponse) {
        int i;
        try {
            int statusCode = httpResponse.getStatusLine().getStatusCode();
            if (statusCode == 200) {
                try {
                    InputStream content = httpResponse.getEntity().getContent();
                    Header firstHeader = httpResponse.getFirstHeader(HttpConnection.CONTENT_ENCODING);
                    if (firstHeader != null && "gzip".equals(firstHeader.getValue())) {
                        content = new GZIPInputStream(content);
                    }
                    byte[] h = jd3.h(content);
                    try {
                        httpResponse.getEntity().consumeContent();
                    } catch (IOException unused) {
                    }
                    return h;
                } catch (IOException e) {
                    throw new HttpException(i, e.getMessage());
                }
            }
            throw new HttpException(statusCode, httpResponse.getStatusLine().toString());
        } catch (Throwable th) {
            try {
                httpResponse.getEntity().consumeContent();
            } catch (IOException unused2) {
            }
            throw th;
        }
    }
}
