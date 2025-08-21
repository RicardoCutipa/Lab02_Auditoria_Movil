package o;

import com.snaptube.extractor.pluginlib.common.HttpException;
import com.snaptube.extractor.pluginlib.models.ExtractResult;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.PageContext;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.extractor.pluginlib.sites.Youtube;
import java.util.List;
import java.util.Map;
import javax.net.ssl.SSLException;
/* loaded from: classes3.dex */
public class ct1 {

    /* loaded from: classes3.dex */
    public static class a {
        public int a;
        public long b;
        public Throwable c;

        public boolean a() {
            if (this.a == 403) {
                return true;
            }
            return false;
        }

        public boolean b() {
            int i = this.a;
            if (i >= 200 && i < 400) {
                return true;
            }
            return false;
        }
    }

    public static a a(PageContext pageContext, ExtractResult extractResult) {
        VideoInfo j = extractResult.j();
        List<Format> formats = j.getFormats();
        Format format = formats.get(0);
        String downloadUrl = format.getDownloadUrl();
        a b = b(downloadUrl, format.getHeaders());
        String s = Youtube.s(j);
        d78.j(pageContext.j(), "youtube", downloadUrl, pageContext.h(), extractResult.j().getExtractorType(), s, b);
        if ((b.c instanceof SSLException) && downloadUrl.toLowerCase().startsWith(Format.DOWNLOAD_HTTPS)) {
            Throwable th = b.c;
            String turnHttpsToHttp = Format.turnHttpsToHttp(downloadUrl);
            b = b(turnHttpsToHttp, format.getHeaders());
            if (b.b()) {
                for (Format format2 : formats) {
                    format2.useHttpForDownload();
                }
                b.c = th;
            }
            d78.j(pageContext.j(), "youtube", turnHttpsToHttp, pageContext.h(), extractResult.j().getExtractorType(), s, b);
        }
        return b;
    }

    public static a b(String str, Map map) {
        a aVar = new a();
        try {
            j73 e = lg8.e(str, map);
            aVar.a = e.h();
            aVar.b = lg8.a(e);
        } catch (HttpException e2) {
            aVar.c = e2;
            aVar.a = e2.getStatusCode();
        } catch (Throwable th) {
            aVar.c = th;
        }
        return aVar;
    }
}
