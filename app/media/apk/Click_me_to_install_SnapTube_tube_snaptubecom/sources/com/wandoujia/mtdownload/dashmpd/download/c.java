package com.wandoujia.mtdownload.dashmpd.download;

import android.util.LruCache;
import androidx.fragment.app.FragmentTransaction;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.snaptube.util.ProductionEnv;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import o.cr3;
import o.nf1;
/* loaded from: classes4.dex */
public final class c {
    public static final a a = new a(null);
    public static final LruCache b = new LruCache(4);

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final void a(Closeable closeable) {
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (IOException e) {
                    ProductionEnv.errorLog("DashMpdUtil", e);
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v13 */
        /* JADX WARN: Type inference failed for: r1v14 */
        /* JADX WARN: Type inference failed for: r1v4, types: [java.io.File] */
        /* JADX WARN: Type inference failed for: r1v6 */
        /* JADX WARN: Type inference failed for: r7v0, types: [com.wandoujia.mtdownload.dashmpd.download.c$a] */
        public final void b(String str, String str2) {
            FileOutputStream fileOutputStream;
            cr3.f(str2, "savePath");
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
                        URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection());
                        cr3.d(uRLConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                        HttpURLConnection httpURLConnection2 = (HttpURLConnection) uRLConnection;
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
                                                throw new IOException("get error, status code " + responseCode);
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
                                            if (parentFile != null && !parentFile.exists()) {
                                                parentFile.mkdirs();
                                            }
                                            InputStream inputStream2 = httpURLConnection2.getInputStream();
                                            try {
                                                fileOutputStream = new FileOutputStream(file);
                                                try {
                                                    byte[] c = c();
                                                    while (true) {
                                                        int read = inputStream2.read(c);
                                                        if (read != -1) {
                                                            fileOutputStream.write(c, 0, read);
                                                        } else {
                                                            d(c);
                                                            if (DashMpdDownloadHelper.c.j(file.getAbsolutePath(), str2)) {
                                                                a(inputStream2);
                                                                a(fileOutputStream);
                                                                httpURLConnection2.disconnect();
                                                                return;
                                                            }
                                                            throw new IOException("rename fail, src:" + file.getAbsolutePath() + " dst:" + str2);
                                                        }
                                                    }
                                                } catch (Throwable th) {
                                                    th = th;
                                                    inputStream = inputStream2;
                                                    a(inputStream);
                                                    a(fileOutputStream);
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
                                    } catch (IOException e) {
                                        e = e;
                                        r1 = url;
                                        if (r1 != 0) {
                                            r1.delete();
                                        }
                                        throw e;
                                    }
                                }
                            } catch (IOException e2) {
                                e = e2;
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
                    } catch (Throwable th5) {
                        th = th5;
                    }
                } else {
                    throw new IOException("Too many redirects");
                }
            }
        }

        public final synchronized byte[] c() {
            byte[] bArr;
            bArr = (byte[]) c.b.remove(Integer.valueOf((int) FragmentTransaction.TRANSIT_EXIT_MASK));
            if (bArr == null) {
                bArr = new byte[FragmentTransaction.TRANSIT_EXIT_MASK];
            }
            return bArr;
        }

        public final synchronized void d(byte[] bArr) {
            if (bArr != null) {
                if (bArr.length == 8192) {
                    c.b.put(Integer.valueOf(bArr.length), bArr);
                }
            }
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }
}
