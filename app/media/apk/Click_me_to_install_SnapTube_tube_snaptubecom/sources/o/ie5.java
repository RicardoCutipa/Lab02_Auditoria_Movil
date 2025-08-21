package o;

import com.google.firebase.perf.FirebasePerformance;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.snaptube.video.videoextractor.net.HttpHeader;
import com.snaptube.video.videoextractor.net.HttpRequest;
import java.io.IOException;
import java.net.CookieHandler;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import o.di6;
import o.ee5;
import okhttp3.Protocol;
import okio.ByteString;
/* loaded from: classes4.dex */
public class ie5 implements y63 {
    public final ee5 a;

    /* loaded from: classes4.dex */
    public static class a {
        public final ee5 a;

        public a(ee5 ee5Var) {
            this.a = ee5Var;
        }

        public gk6 a(di6 di6Var) {
            return FirebasePerfOkHttpClient.execute(this.a.a(di6Var));
        }
    }

    public ie5() {
        ee5.a g = new ee5.a().a(new ce8()).a(new je9()).g(new ys3(lb2.a()));
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.a = g.e(10L, timeUnit).S(10L, timeUnit).m0(10L, timeUnit).c();
        CookieHandler.setDefault(lb2.a());
    }

    private byte[] e(HttpRequest httpRequest) {
        if (httpRequest.getDataEncodeType() == 2) {
            return ByteString.decodeBase64(httpRequest.getData()).toByteArray();
        }
        return httpRequest.getData().getBytes(StandardCharsets.UTF_8);
    }

    @Override // o.y63
    public j73 a(HttpRequest httpRequest) {
        return d(httpRequest);
    }

    public final j73 b(gk6 gk6Var) {
        if (gk6Var != null) {
            try {
                j73 j73Var = new j73(gk6Var.f());
                j73Var.n(gk6Var.v());
                Map f = gk6Var.t().f();
                ArrayList arrayList = new ArrayList();
                for (Map.Entry entry : f.entrySet()) {
                    if (entry.getKey() != null) {
                        for (String str : (List) entry.getValue()) {
                            arrayList.add(new HttpHeader((String) entry.getKey(), str));
                        }
                    }
                }
                j73Var.a(arrayList);
                if (gk6Var.a() != null) {
                    ByteString byteString = gk6Var.a().byteString();
                    j73Var.k(byteString.toByteArray());
                    j73Var.o(byteString.utf8());
                }
                if (gk6Var.w() != null) {
                    j73Var.m(gk6Var.w().Z().k().toString());
                }
                gk6Var.close();
                return j73Var;
            } catch (Throwable th) {
                gk6Var.close();
                throw th;
            }
        }
        throw new IOException("response is null");
    }

    public final a c(HttpRequest httpRequest) {
        ee5.a aVar;
        ee5 ee5Var = this.a;
        boolean z = true;
        if (httpRequest.getFollowRedirectBehavior() != 1) {
            ee5.a g = g();
            if (httpRequest.getFollowRedirectBehavior() != 1) {
                z = false;
            }
            aVar = g.k(z);
        } else {
            aVar = null;
        }
        if (h(httpRequest)) {
            if (aVar == null) {
                aVar = g();
            }
            aVar.Q(Collections.singletonList(Protocol.HTTP_1_1));
        }
        if (aVar != null) {
            ee5Var = aVar.c();
        }
        return new a(ee5Var);
    }

    public final j73 d(HttpRequest httpRequest) {
        String url = httpRequest.getUrl();
        if (url != null) {
            int i = 4;
            gk6 gk6Var = null;
            while (i > 0) {
                a c = c(httpRequest);
                di6.a s = new di6.a().s(url);
                if (FirebasePerformance.HttpMethod.POST.equals(httpRequest.getMethod()) && httpRequest.getData() != null) {
                    s.j(httpRequest.getMethod(), fi6.create(e(httpRequest), (fp4) null));
                } else {
                    s.j(httpRequest.getMethod(), null);
                }
                for (HttpHeader httpHeader : httpRequest.getHeaders()) {
                    s.h(httpHeader.getName(), httpHeader.getValue());
                }
                gk6Var = c.a(s.b());
                int f = gk6Var.f();
                if ((f != 301 && f != 302) || httpRequest.getFollowRedirectBehavior() != 2) {
                    break;
                }
                url = f(url, gk6Var.l("Location"));
                i--;
            }
            if (i != 0) {
                return b(gk6Var);
            }
            throw new IOException("exceed max redirection");
        }
        throw new IOException("url cannot be null");
    }

    public final String f(String str, String str2) {
        return new URL(new URL(str), zb8.c(str2)).toString();
    }

    public final ee5.a g() {
        return this.a.y();
    }

    public final boolean h(HttpRequest httpRequest) {
        if (httpRequest.getCustomParams() != null) {
            return HttpRequest.VALUE_HTTP_1_1.equals(httpRequest.getCustomParams().get(HttpRequest.KEY_HTTP_PROTOCOL));
        }
        return false;
    }
}
