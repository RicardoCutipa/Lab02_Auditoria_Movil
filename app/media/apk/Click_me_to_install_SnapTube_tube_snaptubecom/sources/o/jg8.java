package o;

import android.text.TextUtils;
import com.google.firebase.perf.FirebasePerformance;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.mbridge.msdk.foundation.download.Command;
import com.mobiuspace.youtube.ump.proto.MediaHeader;
import com.snaptube.video.videoextractor.net.HttpHeader;
import com.wandoujia.mtdownload.impl.StopRequestException;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import o.qc8;
/* loaded from: classes4.dex */
public class jg8 {
    public static final Pattern c = Pattern.compile("bytes 1-\\d+/(\\d+)");
    public final String a;
    public final List b;

    /* loaded from: classes4.dex */
    public static class b implements e {
        public b() {
        }

        @Override // o.jg8.e
        public long a(String str) {
            String i = og8.i(str, "clen");
            if (!TextUtils.isEmpty(i)) {
                return lc5.e(i);
            }
            return 0L;
        }
    }

    /* loaded from: classes4.dex */
    public static class c implements e {
        public final Map a;
        public final String b;
        public final String c;
        public final boolean d;

        public c(Map map, String str, String str2, boolean z) {
            this.a = map;
            this.b = str;
            this.c = str2;
            this.d = z;
        }

        @Override // o.jg8.e
        public long a(String str) {
            try {
                URL url = new URL(str);
                int i = 0;
                while (true) {
                    int i2 = i + 1;
                    if (i < 5) {
                        HttpURLConnection httpURLConnection = null;
                        try {
                            try {
                                httpURLConnection = c(url);
                                int responseCode = httpURLConnection.getResponseCode();
                                if (responseCode == 200) {
                                    long c = jg8.c(httpURLConnection);
                                    if (c > 0) {
                                        httpURLConnection.disconnect();
                                        return c;
                                    }
                                    long d = d(new BufferedInputStream(httpURLConnection.getInputStream()));
                                    httpURLConnection.disconnect();
                                    return d;
                                } else if (responseCode == 206) {
                                    long e = jg8.e(httpURLConnection);
                                    httpURLConnection.disconnect();
                                    return e;
                                } else {
                                    if (responseCode != 307) {
                                        switch (responseCode) {
                                            case MRAID_ERROR_VALUE:
                                            case INVALID_IFA_STATUS_VALUE:
                                            case 303:
                                                break;
                                            default:
                                                try {
                                                    StopRequestException.throwUnhandledHttpError(responseCode, httpURLConnection.getResponseMessage());
                                                    httpURLConnection.disconnect();
                                                    i = i2;
                                                    continue;
                                                } catch (IOException e2) {
                                                    if ((e2 instanceof ProtocolException) && e2.getMessage().startsWith("Unexpected status line")) {
                                                        throw new StopRequestException(494, e2);
                                                    }
                                                    throw new StopRequestException(495, e2);
                                                }
                                                break;
                                        }
                                    }
                                    URL url2 = new URL(url, httpURLConnection.getHeaderField("Location"));
                                    httpURLConnection.disconnect();
                                    i = i2;
                                    url = url2;
                                }
                            } catch (IOException unused) {
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                                throw new StopRequestException(498, "Failed to establish connection");
                            }
                        } catch (Throwable th) {
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            throw th;
                        }
                    } else {
                        throw new StopRequestException(497, "Too many redirects");
                    }
                }
            } catch (MalformedURLException e3) {
                throw new StopRequestException(400, e3);
            }
        }

        public final void b(HttpURLConnection httpURLConnection, boolean z) {
            httpURLConnection.setRequestProperty("User-Agent", "Mozilla/5.0 (Linux; Android 4.2.1; en-us; Nexus 5 Build/JOP40D) AppleWebKit/535.19 (KHTML, like Gecko) Chrome/18.0.1025.166 Mobile Safari/535.19");
            Map map = this.a;
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    for (String str : (List) entry.getValue()) {
                        if (TextUtils.equals("User-Agent", (CharSequence) entry.getKey())) {
                            httpURLConnection.setRequestProperty("User-Agent", str);
                        } else {
                            httpURLConnection.addRequestProperty((String) entry.getKey(), str);
                        }
                    }
                }
            }
            httpURLConnection.setRequestProperty(HttpHeader.KEY_ACCEPT_ENCODING, "identity");
            if (!TextUtils.isEmpty(this.b)) {
                httpURLConnection.addRequestProperty("If-Match", this.b);
            }
            if (z) {
                httpURLConnection.setRequestProperty(Command.HTTP_HEADER_RANGE, "bytes=1-1");
            }
        }

        public HttpURLConnection c(URL url) {
            HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection()));
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setReadTimeout(20000);
            httpURLConnection.setRequestMethod(this.c);
            b(httpURLConnection, this.d);
            return httpURLConnection;
        }

        public long d(InputStream inputStream) {
            return 0L;
        }
    }

    /* loaded from: classes4.dex */
    public static class d extends c {

        /* loaded from: classes4.dex */
        public class a implements qc8.a {
            public final /* synthetic */ q43 a;

            public a(q43 q43Var) {
                this.a = q43Var;
            }

            @Override // o.qc8.a
            public void a(String str) {
                try {
                    this.a.b(Long.valueOf(d.this.a(str)));
                } catch (StopRequestException unused) {
                }
            }

            @Override // o.qc8.a
            public void b(MediaHeader mediaHeader) {
                if (mediaHeader != null) {
                    this.a.b(mediaHeader.content_length);
                }
            }
        }

        public d(Map map, String str) {
            super(map, str, FirebasePerformance.HttpMethod.POST, false);
        }

        @Override // o.jg8.c, o.jg8.e
        public long a(String str) {
            return super.a(og8.p(str, "range", "0-"));
        }

        @Override // o.jg8.c
        public HttpURLConnection c(URL url) {
            HttpURLConnection c = super.c(url);
            c.setDoOutput(true);
            OutputStream outputStream = c.getOutputStream();
            outputStream.write(tc8.c());
            outputStream.flush();
            outputStream.close();
            return c;
        }

        @Override // o.jg8.c
        public long d(InputStream inputStream) {
            qc8 qc8Var = new qc8(new rp7(inputStream));
            q43 q43Var = new q43(0L);
            qc8Var.l(new a(q43Var));
            qc8Var.e(new byte[0], 0, 0);
            return ((Long) q43Var.a()).longValue();
        }
    }

    /* loaded from: classes4.dex */
    public interface e {
        long a(String str);
    }

    public jg8(String str, Map map, String str2) {
        ArrayList arrayList = new ArrayList(3);
        this.b = arrayList;
        this.a = str;
        arrayList.add(new c(map, str2, FirebasePerformance.HttpMethod.HEAD, true));
        arrayList.add(new b());
        if (tc8.g(str)) {
            arrayList.add(new d(map, str2));
        }
        arrayList.add(new c(map, str2, FirebasePerformance.HttpMethod.GET, false));
    }

    public static long c(HttpURLConnection httpURLConnection) {
        String headerField = httpURLConnection.getHeaderField("Content-Length");
        if (TextUtils.isEmpty(headerField)) {
            return 0L;
        }
        return d(headerField);
    }

    public static long d(String str) {
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            throw new StopRequestException(491, "invalid content-length: " + str);
        }
    }

    public static long e(HttpURLConnection httpURLConnection) {
        String headerField = httpURLConnection.getHeaderField("Content-Range");
        if (!TextUtils.isEmpty(headerField)) {
            Matcher matcher = c.matcher(headerField);
            if (matcher.find()) {
                return d(matcher.group(1));
            }
        }
        return 0L;
    }

    public long f() {
        long a2;
        for (int i = 0; i < this.b.size(); i++) {
            try {
                a2 = ((e) this.b.get(i)).a(this.a);
            } catch (Exception e2) {
                if (i == this.b.size() - 1) {
                    throw e2;
                }
            }
            if (a2 > 0) {
                return a2;
            }
        }
        return 0L;
    }
}
