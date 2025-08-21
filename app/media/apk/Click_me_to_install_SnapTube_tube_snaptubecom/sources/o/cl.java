package o;

import android.content.Context;
import android.text.TextUtils;
import com.snaptube.dataadapter.youtube.Constants;
import com.vungle.ads.internal.signals.SignalManager;
import com.youtube.netwrok.HttpException;
import com.youtube.proto.BrowseResponse;
import com.youtube.proto.BrowseResponseV2;
import com.youtube.proto.Info;
import com.youtube.proto.PlayerResponse;
import com.youtube.proto.SearchResponse;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import o.q01;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class cl {
    public static final String h;
    public static final String i;
    public static final byte[] j;
    public static final cl k;
    public volatile String a;
    public volatile String b;
    public volatile String c;
    public volatile boolean d = false;
    public AtomicInteger e = new AtomicInteger(0);
    public volatile long f = 0;
    public Context g;

    static {
        q01.a aVar = q01.c;
        h = aVar.b;
        i = aVar.a;
        j = aVar.c;
        k = new cl();
    }

    public static cl h() {
        return k;
    }

    public BrowseResponse a(String str, String str2) {
        return b(str, null, str2);
    }

    public BrowseResponse b(String str, String str2, String str3) {
        if (o()) {
            InputStream inputStream = null;
            try {
                try {
                    inputStream = p(Constants.PATH_V1_BROWSE, bj6.b(this.g, str, str2, str3));
                    return BrowseResponse.ADAPTER.decode(inputStream);
                } catch (Exception e) {
                    ab4.c("ApiService", e, "browse failed! browseId = %s, pageId = %s", str, str3);
                    throw e;
                }
            } finally {
                kd3.a(inputStream);
            }
        }
        throw new IllegalStateException("browse: prepare failed" + g());
    }

    public BrowseResponseV2 c(String str) {
        return d(str, null, null);
    }

    public BrowseResponseV2 d(String str, String str2, String str3) {
        if (o()) {
            InputStream inputStream = null;
            try {
                try {
                    inputStream = p(Constants.PATH_V1_BROWSE, bj6.b(this.g, str, str2, str3));
                    return BrowseResponseV2.ADAPTER.decode(inputStream);
                } catch (Exception e) {
                    ab4.c("ApiService", e, "browse failed! browseId = %s, pageId = %s", str, str3);
                    throw e;
                }
            } finally {
                kd3.a(inputStream);
            }
        }
        throw new IllegalStateException("browse: prepare failed" + g());
    }

    public final Map e(String str, byte[] bArr) {
        HashMap hashMap = new HashMap();
        hashMap.clear();
        hashMap.put("Content-Type", "application/x-protobuf");
        if (!TextUtils.isEmpty(this.c)) {
            hashMap.put("X-Goog-Visitor-Id", this.c);
        }
        hashMap.put("User-Agent", xv7.g(this.g));
        try {
            new kl1(this.a, new yj9(j).a(this.b)).a(hashMap, str, bArr);
            return hashMap;
        } catch (JSONException e) {
            ab4.c("ApiService", e, "create DeviceAuthHelper failed, deviceId = %s, encryptKey = %s", this.a, this.b);
            throw e;
        }
    }

    public final boolean f() {
        String format = String.format("%s%s?key=%s&rawDeviceId=%s", i, "/deviceregistration/v1/devices", h, pb6.a(16));
        String d = s73.d(format, null, null);
        if (d != null) {
            try {
                JSONObject jSONObject = new JSONObject(d);
                String optString = jSONObject.optString("id");
                String optString2 = jSONObject.optString("key");
                if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2)) {
                    this.a = optString;
                    this.b = optString2;
                    ck.g(this.g, this.a);
                    ck.h(this.g, this.b);
                    return true;
                }
                throw new IllegalStateException("deviceRegistration failed: " + d);
            } catch (Exception e) {
                ab4.c("ApiService", e, "browse failed! data = %s", d);
                throw e;
            }
        }
        throw new IllegalStateException("deviceRegistration failed: null response, " + format + g());
    }

    public final String g() {
        return String.format(", api = %s, app = %s, visitor create time: %s, ", "1.2", q01.b(this.g), Long.valueOf(ck.e(this.g)));
    }

    public final void i() {
        Info info;
        InputStream inputStream = null;
        try {
            inputStream = p("/youtubei/v1/visitor_id", bj6.d(this.g));
            BrowseResponse decode = BrowseResponse.ADAPTER.decode(inputStream);
            if (decode != null && (info = decode.info) != null && !TextUtils.isEmpty(info.visitorId)) {
                this.c = decode.info.visitorId;
                if (!TextUtils.isEmpty(this.c)) {
                    ck.i(this.g, this.c);
                }
            }
        } finally {
            kd3.a(inputStream);
        }
    }

    public final void j(HttpException httpException) {
        String message = httpException.getMessage();
        if (!TextUtils.isEmpty(message) && message.contains("FAILED_PRECONDITION")) {
            synchronized (this) {
                ck.a(this.g);
                q01.a();
                this.a = null;
                this.c = null;
                this.b = null;
            }
        }
    }

    public void k(Context context) {
        if (!this.d) {
            synchronized (this) {
                try {
                    if (!this.d) {
                        this.g = context;
                        this.a = ck.c(context);
                        this.b = ck.d(context);
                        this.c = ck.f(context);
                        this.d = true;
                    }
                } finally {
                }
            }
        }
    }

    public final boolean l() {
        if (!TextUtils.isEmpty(this.a) && !TextUtils.isEmpty(this.b)) {
            return true;
        }
        return false;
    }

    public BrowseResponseV2 m(String str, String str2) {
        if (o()) {
            InputStream inputStream = null;
            try {
                try {
                    inputStream = p(Constants.PATH_V1_NEXT, bj6.e(this.g, str, str2));
                    return BrowseResponseV2.ADAPTER.decode(inputStream);
                } catch (Exception e) {
                    ab4.c("ApiService", e, "next failed! videoId = %s, next = %s", str, str2);
                    throw e;
                }
            } finally {
                kd3.a(inputStream);
            }
        }
        throw new IllegalStateException("next: prepare failed" + g());
    }

    public PlayerResponse n(String str) {
        if (o()) {
            InputStream inputStream = null;
            try {
                try {
                    inputStream = q(String.format("%s%s?key=%s&t=%s", i, "/youtubei/v1/player", h, pb6.b(9)), bj6.f(this.g, str));
                    return PlayerResponse.ADAPTER.decode(inputStream);
                } catch (Exception e) {
                    ab4.c("ApiService", e, "player %s failed!", str);
                    throw e;
                }
            } finally {
                kd3.a(inputStream);
            }
        }
        throw new IllegalStateException("search: prepare failed" + g());
    }

    public final boolean o() {
        if (l() && !TextUtils.isEmpty(this.c)) {
            return true;
        }
        synchronized (this) {
            try {
                if (!l()) {
                    f();
                }
                if (l()) {
                    i();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (l()) {
            if (!TextUtils.isEmpty(this.c)) {
                return true;
            }
            throw new IllegalStateException("youtube api prepare failed: invalid visitorId, visitorId = " + this.c + g());
        }
        throw new IllegalStateException("youtube api prepare failed: invalid id & key, id = " + this.a + ", key = " + this.b + g());
    }

    public final InputStream p(String str, byte[] bArr) {
        return q(String.format("%s%s?key=%s", i, str, h), bArr);
    }

    public final InputStream q(String str, byte[] bArr) {
        if (this.e.get() >= 3) {
            if (System.currentTimeMillis() - this.f > SignalManager.TWENTY_FOUR_HOURS_MILLIS) {
                this.e.set(0);
            } else {
                throw new IllegalStateException("youtube api prepare failed: no need to retry" + g());
            }
        }
        try {
            return s73.a(str, e(str, bArr), bArr);
        } catch (HttpException e) {
            int httpCode = e.getHttpCode();
            if (httpCode >= 400 && httpCode < 500) {
                this.f = System.currentTimeMillis();
                this.e.getAndIncrement();
                j(e);
            }
            throw e;
        }
    }

    public SearchResponse r(String str, String str2, int i2, int i3, int i4) {
        if (o()) {
            byte[] g = bj6.g(this.g, str, str2, i2, i3, i4);
            InputStream inputStream = null;
            try {
                try {
                    inputStream = p("/youtubei/v1/search", g);
                    return SearchResponse.ADAPTER.decode(inputStream);
                } catch (Exception e) {
                    ab4.c("ApiService", e, "search %s failed!", str);
                    throw e;
                }
            } finally {
                kd3.a(inputStream);
            }
        }
        throw new IllegalStateException("search: prepare failed" + g());
    }

    public SearchResponse s(String str, String str2, String str3) {
        if (o()) {
            byte[] h2 = bj6.h(this.g, str, str2, str3);
            InputStream inputStream = null;
            try {
                try {
                    inputStream = p("/youtubei/v1/search", h2);
                    return SearchResponse.ADAPTER.decode(inputStream);
                } catch (Exception e) {
                    ab4.c("ApiService", e, "search %s failed!", str);
                    throw e;
                }
            } finally {
                kd3.a(inputStream);
            }
        }
        throw new IllegalStateException("search: prepare failed");
    }
}
