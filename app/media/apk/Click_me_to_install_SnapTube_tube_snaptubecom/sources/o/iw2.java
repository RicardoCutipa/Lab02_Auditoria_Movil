package o;

import android.text.TextUtils;
import com.wandoujia.rpc.http.exception.HttpException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.zip.GZIPInputStream;
import org.apache.http.Header;
import org.apache.http.HttpResponse;
import org.jsoup.helper.HttpConnection;
/* loaded from: classes4.dex */
public class iw2 implements u46 {
    @Override // o.u46
    /* renamed from: a */
    public String process(HttpResponse httpResponse) {
        String str;
        String[] split;
        try {
            int statusCode = httpResponse.getStatusLine().getStatusCode();
            if (statusCode != 200) {
                try {
                    str = jd3.i(httpResponse.getEntity().getContent(), "UTF-8");
                } catch (IOException unused) {
                    str = null;
                }
                if (TextUtils.isEmpty(str)) {
                    str = httpResponse.getStatusLine().toString();
                }
                throw new HttpException(statusCode, str);
            }
            try {
                InputStream content = httpResponse.getEntity().getContent();
                Header firstHeader = httpResponse.getFirstHeader(HttpConnection.CONTENT_ENCODING);
                if (firstHeader != null && "gzip".equals(firstHeader.getValue())) {
                    content = new GZIPInputStream(content);
                }
                Header firstHeader2 = httpResponse.getFirstHeader("Content-Type");
                if (firstHeader2 != null && !TextUtils.isEmpty(firstHeader2.getValue())) {
                    String str2 = "";
                    for (String str3 : firstHeader2.getValue().toUpperCase().split(";")) {
                        if (str3.contains("CHARSET")) {
                            str2 = str3.split("=")[1];
                        }
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        try {
                            Charset.forName(str2);
                            String i = jd3.i(content, str2);
                            try {
                                httpResponse.getEntity().consumeContent();
                            } catch (IOException unused2) {
                            }
                            return i;
                        } catch (Exception unused3) {
                            String i2 = jd3.i(content, "UTF-8");
                            try {
                                httpResponse.getEntity().consumeContent();
                            } catch (IOException unused4) {
                            }
                            return i2;
                        }
                    }
                    String i3 = jd3.i(content, "UTF-8");
                    try {
                        httpResponse.getEntity().consumeContent();
                    } catch (IOException unused5) {
                    }
                    return i3;
                }
                String i4 = jd3.i(content, "UTF-8");
                try {
                    httpResponse.getEntity().consumeContent();
                } catch (IOException unused6) {
                }
                return i4;
            } catch (IOException e) {
                throw new HttpException(statusCode, e.getMessage());
            }
        } catch (Throwable th) {
            try {
                httpResponse.getEntity().consumeContent();
            } catch (IOException unused7) {
            }
            throw th;
        }
    }
}
