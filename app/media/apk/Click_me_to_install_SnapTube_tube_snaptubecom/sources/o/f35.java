package o;

import android.util.Pair;
import com.airbnb.lottie.network.FileExtension;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipInputStream;
/* loaded from: classes.dex */
public class f35 {
    public final d35 a;
    public final vd4 b;

    public f35(d35 d35Var, vd4 vd4Var) {
        this.a = d35Var;
        this.b = vd4Var;
    }

    public final pc4 a(String str, String str2) {
        Pair a;
        xd4 o2;
        if (str2 == null || (a = this.a.a(str)) == null) {
            return null;
        }
        FileExtension fileExtension = (FileExtension) a.first;
        InputStream inputStream = (InputStream) a.second;
        if (fileExtension == FileExtension.ZIP) {
            o2 = yc4.y(new ZipInputStream(inputStream), str);
        } else {
            o2 = yc4.o(inputStream, str);
        }
        if (o2.b() == null) {
            return null;
        }
        return (pc4) o2.b();
    }

    public final xd4 b(String str, String str2) {
        boolean z;
        ib4.a("Fetching " + str);
        Closeable closeable = null;
        try {
            try {
                pd4 a = this.b.a(str);
                if (a.isSuccessful()) {
                    xd4 d = d(str, a.Q(), a.contentType(), str2);
                    StringBuilder sb = new StringBuilder();
                    sb.append("Completed fetch from network. Success: ");
                    if (d.b() != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb.append(z);
                    ib4.a(sb.toString());
                    try {
                        a.close();
                    } catch (IOException e) {
                        ib4.d("LottieFetchResult close failed ", e);
                    }
                    return d;
                }
                xd4 xd4Var = new xd4((Throwable) new IllegalArgumentException(a.h0()));
                try {
                    a.close();
                } catch (IOException e2) {
                    ib4.d("LottieFetchResult close failed ", e2);
                }
                return xd4Var;
            } catch (Exception e3) {
                xd4 xd4Var2 = new xd4((Throwable) e3);
                if (0 != 0) {
                    try {
                        closeable.close();
                    } catch (IOException e4) {
                        ib4.d("LottieFetchResult close failed ", e4);
                    }
                }
                return xd4Var2;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                try {
                    closeable.close();
                } catch (IOException e5) {
                    ib4.d("LottieFetchResult close failed ", e5);
                }
            }
            throw th;
        }
    }

    public xd4 c(String str, String str2) {
        pc4 a = a(str, str2);
        if (a != null) {
            return new xd4(a);
        }
        ib4.a("Animation for " + str + " not found in cache. Fetching from network.");
        return b(str, str2);
    }

    public final xd4 d(String str, InputStream inputStream, String str2, String str3) {
        FileExtension fileExtension;
        xd4 f;
        if (str2 == null) {
            str2 = "application/json";
        }
        if (!str2.contains("application/zip") && !str2.contains("application/x-zip") && !str2.contains("application/x-zip-compressed") && !str.split("\\?")[0].endsWith(".lottie")) {
            ib4.a("Received json response.");
            fileExtension = FileExtension.JSON;
            f = e(str, inputStream, str3);
        } else {
            ib4.a("Handling zip response.");
            fileExtension = FileExtension.ZIP;
            f = f(str, inputStream, str3);
        }
        if (str3 != null && f.b() != null) {
            this.a.e(str, fileExtension);
        }
        return f;
    }

    public final xd4 e(String str, InputStream inputStream, String str2) {
        if (str2 == null) {
            return yc4.o(inputStream, null);
        }
        return yc4.o(new FileInputStream(this.a.f(str, inputStream, FileExtension.JSON).getAbsolutePath()), str);
    }

    public final xd4 f(String str, InputStream inputStream, String str2) {
        if (str2 == null) {
            return yc4.y(new ZipInputStream(inputStream), null);
        }
        return yc4.y(new ZipInputStream(new FileInputStream(this.a.f(str, inputStream, FileExtension.ZIP))), str);
    }
}
