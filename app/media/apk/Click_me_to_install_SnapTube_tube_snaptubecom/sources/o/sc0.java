package o;

import com.mbridge.msdk.foundation.download.Command;
import com.snaptube.video.videoextractor.net.HttpHeader;
import java.util.List;
import o.di6;
import o.gk6;
import o.iq3;
import org.jsoup.helper.HttpConnection;
/* loaded from: classes5.dex */
public final class sc0 implements iq3 {
    public final q51 a;

    public sc0(q51 q51Var) {
        cr3.f(q51Var, "cookieJar");
        this.a = q51Var;
    }

    public final String a(List list) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                vu0.s();
            }
            p51 p51Var = (p51) obj;
            if (i > 0) {
                sb.append("; ");
            }
            sb.append(p51Var.i());
            sb.append('=');
            sb.append(p51Var.o());
            i = i2;
        }
        String sb2 = sb.toString();
        cr3.e(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }

    @Override // o.iq3
    public gk6 intercept(iq3.a aVar) {
        hk6 a;
        cr3.f(aVar, "chain");
        di6 request = aVar.request();
        di6.a i = request.i();
        fi6 a2 = request.a();
        if (a2 != null) {
            fp4 contentType = a2.contentType();
            if (contentType != null) {
                i.h("Content-Type", contentType.toString());
            }
            long contentLength = a2.contentLength();
            if (contentLength != -1) {
                i.h("Content-Length", String.valueOf(contentLength));
                i.l("Transfer-Encoding");
            } else {
                i.h("Transfer-Encoding", "chunked");
                i.l("Content-Length");
            }
        }
        boolean z = false;
        if (request.d("Host") == null) {
            i.h("Host", si8.U(request.k(), false, 1, null));
        }
        if (request.d("Connection") == null) {
            i.h("Connection", "Keep-Alive");
        }
        if (request.d(HttpHeader.KEY_ACCEPT_ENCODING) == null && request.d(Command.HTTP_HEADER_RANGE) == null) {
            i.h(HttpHeader.KEY_ACCEPT_ENCODING, "gzip");
            z = true;
        }
        List loadForRequest = this.a.loadForRequest(request.k());
        if (!loadForRequest.isEmpty()) {
            i.h(HttpHeader.KEY_COOKIE, a(loadForRequest));
        }
        if (request.d("User-Agent") == null) {
            i.h("User-Agent", "okhttp/4.10.0");
        }
        gk6 a3 = aVar.a(i.b());
        d73.f(this.a, request.k(), a3.t());
        gk6.a t = a3.x().t(request);
        if (z && wq7.x("gzip", gk6.o(a3, HttpConnection.CONTENT_ENCODING, null, 2, null), true) && d73.b(a3) && (a = a3.a()) != null) {
            a13 a13Var = new a13(a.source());
            t.l(a3.t().d().i(HttpConnection.CONTENT_ENCODING).i("Content-Length").f());
            t.b(new tc6(gk6.o(a3, "Content-Type", null, 2, null), -1L, se5.d(a13Var)));
        }
        return t.c();
    }
}
