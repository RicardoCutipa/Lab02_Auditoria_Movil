package o;

import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
/* loaded from: classes4.dex */
public class v63 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r1v6 */
    public static void a(String str, String str2) {
        FileOutputStream fileOutputStream;
        URL url = new URL(str);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (i < 5) {
                HttpURLConnection httpURLConnection = null;
                InputStream inputStream = null;
                r1 = 0;
                ?? r1 = 0;
                try {
                    HttpURLConnection httpURLConnection2 = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection()));
                    try {
                        try {
                            httpURLConnection2.setInstanceFollowRedirects(false);
                            httpURLConnection2.setConnectTimeout(20000);
                            httpURLConnection2.setReadTimeout(20000);
                            int responseCode = httpURLConnection2.getResponseCode();
                            if (responseCode != 200) {
                                if (responseCode != 307) {
                                    switch (responseCode) {
                                        case MRAID_ERROR_VALUE:
                                        case INVALID_IFA_STATUS_VALUE:
                                        case 303:
                                            break;
                                        default:
                                            throw new IOException("get Playlist error, status code " + responseCode);
                                    }
                                }
                                URL url2 = new URL(url, httpURLConnection2.getHeaderField("Location"));
                                httpURLConnection2.disconnect();
                                i = i2;
                                url = url2;
                            } else {
                                try {
                                    File file = new File(str2 + ".tmp");
                                    try {
                                        File parentFile = file.getParentFile();
                                        if (!parentFile.exists()) {
                                            parentFile.mkdirs();
                                        }
                                        InputStream inputStream2 = httpURLConnection2.getInputStream();
                                        try {
                                            fileOutputStream = new FileOutputStream(file);
                                            try {
                                                byte[] e = ag4.e();
                                                while (true) {
                                                    int read = inputStream2.read(e);
                                                    if (read != -1) {
                                                        fileOutputStream.write(e, 0, read);
                                                    } else {
                                                        ag4.p(e);
                                                        if (ag4.r(file.getAbsolutePath(), str2)) {
                                                            ag4.a(inputStream2);
                                                            ag4.a(fileOutputStream);
                                                            httpURLConnection2.disconnect();
                                                            return;
                                                        }
                                                        throw new IOException("rename fail, src:" + file.getAbsolutePath() + " dst:" + str2);
                                                    }
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                inputStream = inputStream2;
                                                ag4.a(inputStream);
                                                ag4.a(fileOutputStream);
                                                throw th;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            fileOutputStream = null;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        fileOutputStream = null;
                                    }
                                } catch (IOException e2) {
                                    e = e2;
                                    r1 = url;
                                    if (r1 != 0) {
                                        r1.delete();
                                    }
                                    throw e;
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            httpURLConnection = httpURLConnection2;
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            throw th;
                        }
                    } catch (IOException e3) {
                        e = e3;
                    }
                } catch (IOException e4) {
                    e = e4;
                } catch (Throwable th5) {
                    th = th5;
                }
            } else {
                throw new IOException("Too many redirects");
            }
        }
    }
}
