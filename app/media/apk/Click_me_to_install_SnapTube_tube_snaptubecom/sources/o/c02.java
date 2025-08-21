package o;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.bykv.vk.openvk.EW.EW.NP.NP.seu;
import com.bytedance.sdk.component.dZO.bTk;
import com.bytedance.sdk.component.dZO.dZO;
import com.snaptube.extractor.pluginlib.models.Format;
import java.io.Closeable;
import java.io.RandomAccessFile;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;
/* loaded from: classes.dex */
public abstract class c02 {
    public static final Handler a = new Handler(Looper.getMainLooper());
    public static final Charset b = Charset.forName("UTF-8");

    public static int a() {
        return Math.max(Runtime.getRuntime().availableProcessors(), 1);
    }

    public static int b(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return i;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    public static int c(a02 a02Var) {
        int lastIndexOf;
        if (a02Var == null) {
            return -1;
        }
        if (a02Var.a() == 200) {
            return b(a02Var.d("Content-Length", null), -1);
        }
        if (a02Var.a() == 206) {
            String d = a02Var.d("Content-Range", null);
            if (!TextUtils.isEmpty(d) && (lastIndexOf = d.lastIndexOf("/")) >= 0 && lastIndexOf < d.length() - 1) {
                return b(d.substring(lastIndexOf + 1), -1);
            }
        }
        return -1;
    }

    public static String d(int i, int i2) {
        String t = t(i, i2);
        if (t == null) {
            return null;
        }
        return "bytes=".concat(t);
    }

    public static String e(yz1 yz1Var, int i) {
        StringBuilder sb = new StringBuilder();
        if (i <= 0) {
            sb.append("HTTP/1.1 200 OK\r\n");
        } else {
            sb.append("HTTP/1.1 206 Partial Content\r\n");
        }
        sb.append("Accept-Ranges: bytes\r\n");
        sb.append("Content-Type: ");
        sb.append(yz1Var.b);
        sb.append("\r\n");
        if (i <= 0) {
            sb.append("Content-Length: ");
            sb.append(yz1Var.c);
            sb.append("\r\n");
        } else {
            sb.append("Content-Range: bytes ");
            sb.append(i);
            sb.append("-");
            sb.append(yz1Var.c - 1);
            sb.append("/");
            sb.append(yz1Var.c);
            sb.append("\r\n");
            sb.append("Content-Length: ");
            sb.append(yz1Var.c - i);
            sb.append("\r\n");
        }
        sb.append("Connection: close\r\n");
        sb.append("\r\n");
        String sb2 = sb.toString();
        if (tj9.c) {
            Log.i("TAG_PROXY_WRITE_TO_MP", sb2);
        }
        return sb2;
    }

    public static String f(a02 a02Var, int i) {
        int c;
        if (a02Var != null && a02Var.e()) {
            StringBuilder sb = new StringBuilder();
            sb.append(a02Var.i().toUpperCase());
            sb.append(' ');
            sb.append(a02Var.a());
            sb.append(' ');
            sb.append(a02Var.g());
            sb.append("\r\n");
            if (tj9.c) {
                Log.i("TAG_PROXY_headers", a02Var.i().toUpperCase() + " " + a02Var.a() + " " + a02Var.g());
            }
            List h = h(a02Var.h());
            boolean z = true;
            if (h != null) {
                int size = h.size();
                for (int i2 = 0; i2 < size; i2++) {
                    seu.b bVar = (seu.b) h.get(i2);
                    if (bVar != null) {
                        String str = bVar.a;
                        String str2 = bVar.b;
                        sb.append(str);
                        sb.append(": ");
                        sb.append(str2);
                        sb.append("\r\n");
                        if ("Content-Range".equalsIgnoreCase(str) || ("Accept-Ranges".equalsIgnoreCase(str) && "bytes".equalsIgnoreCase(str2))) {
                            z = false;
                        }
                    }
                }
            }
            if (z && (c = c(a02Var)) > 0) {
                sb.append("Content-Range: bytes ");
                sb.append(Math.max(i, 0));
                sb.append("-");
                sb.append(c - 1);
                sb.append("/");
                sb.append(c);
                sb.append("\r\n");
            }
            sb.append("Connection: close\r\n");
            sb.append("\r\n");
            String sb2 = sb.toString();
            if (tj9.c) {
                Log.i("TAG_PROXY_WRITE_TO_MP", sb2);
            }
            return sb2;
        }
        return null;
    }

    public static String g(a02 a02Var, boolean z, boolean z2) {
        String d;
        if (a02Var == null) {
            if (tj9.c) {
                Log.e("TAG_PROXY_Response", "response null");
            }
            return "response null";
        } else if (!a02Var.e()) {
            if (tj9.c) {
                Log.e("TAG_PROXY_Response", "response code: " + a02Var.a());
            }
            return "response code: " + a02Var.a();
        } else {
            String d2 = a02Var.d("Content-Type", null);
            if (!x(d2)) {
                if (tj9.c) {
                    Log.e("TAG_PROXY_Response", "Content-Type: ".concat(String.valueOf(d2)));
                }
                return "Content-Type: ".concat(String.valueOf(d2));
            }
            int c = c(a02Var);
            if (c <= 0) {
                if (tj9.c) {
                    Log.e("TAG_PROXY_Response", "Content-Length: ".concat(String.valueOf(c)));
                }
                return "Content-Length: ".concat(String.valueOf(c));
            } else if (z && ((d = a02Var.d("Accept-Ranges", null)) == null || !d.contains("bytes"))) {
                if (tj9.c) {
                    Log.e("TAG_PROXY_Response", "Accept-Ranges: ".concat(String.valueOf(d)));
                }
                return "Accept-Ranges: ".concat(String.valueOf(d));
            } else if (!z2 || a02Var.f() != null) {
                return null;
            } else {
                if (tj9.c) {
                    Log.e("TAG_PROXY_Response", "response body null");
                }
                return "response body null";
            }
        }
    }

    public static List h(List list) {
        if (list != null && list.size() != 0) {
            if (tj9.c) {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    seu.b bVar = (seu.b) list.get(i);
                    if (bVar != null) {
                        Log.i("TAG_PROXY_PRE_FILTER", bVar.a + ": " + bVar.a);
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                seu.b bVar2 = (seu.b) it2.next();
                if ("Host".equals(bVar2.a) || "Keep-Alive".equals(bVar2.a) || "Connection".equals(bVar2.a) || "Proxy-Connection".equals(bVar2.a)) {
                    arrayList.add(bVar2);
                }
            }
            list.removeAll(arrayList);
            if (tj9.c) {
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    seu.b bVar3 = (seu.b) list.get(i2);
                    if (bVar3 != null) {
                        Log.i("TAG_PROXY_POST_FILTER", bVar3.a + ": " + bVar3.b);
                    }
                }
            }
            return list;
        }
        return null;
    }

    public static List i(Map map) {
        if (map != null && !map.isEmpty()) {
            try {
                Set<Map.Entry> entrySet = map.entrySet();
                ArrayList arrayList = new ArrayList();
                for (Map.Entry entry : entrySet) {
                    arrayList.add(new seu.b((String) entry.getKey(), (String) entry.getValue()));
                }
                return arrayList;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public static List j(String... strArr) {
        if (strArr == null || strArr.length == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            if (r(str)) {
                arrayList.add(str);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    public static yz1 k(a02 a02Var, si9 si9Var, String str, int i) {
        String str2;
        String str3;
        String str4;
        yz1 c = si9Var.c(str, i);
        if (c == null) {
            int c2 = c(a02Var);
            String d = a02Var.d("Content-Type", null);
            if (c2 > 0 && !TextUtils.isEmpty(d)) {
                uj9 j = a02Var.j();
                if (j == null) {
                    str2 = "";
                    str3 = str2;
                } else {
                    str3 = j.b;
                    str2 = v(j.e);
                }
                String u = u(a02Var.h());
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("requestUrl", str3);
                    jSONObject.put("requestHeaders", str2);
                    jSONObject.put("responseHeaders", u);
                    str4 = jSONObject.toString();
                } catch (Throwable unused) {
                    str4 = "";
                }
                yz1 yz1Var = new yz1(str, d, c2, i, str4);
                si9Var.g(yz1Var);
                return yz1Var;
            }
            return c;
        }
        return c;
    }

    public static void l(dZO dzo) {
        if (dzo != null) {
            if (w()) {
                bTk.NP(dzo);
                if (tj9.c) {
                    Log.e("TAG_PROXY_UTIL", "invoke in pool thread");
                    return;
                }
                return;
            }
            dzo.run();
            if (tj9.c) {
                Log.e("TAG_PROXY_UTIL", "invoke calling thread");
            }
        }
    }

    public static void m(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static void n(RandomAccessFile randomAccessFile) {
        if (randomAccessFile != null) {
            try {
                randomAccessFile.getFD().sync();
                randomAccessFile.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static void o(Runnable runnable) {
        if (runnable != null) {
            if (w()) {
                runnable.run();
            } else {
                a.post(runnable);
            }
        }
    }

    public static void p(ServerSocket serverSocket) {
        if (serverSocket != null) {
            try {
                serverSocket.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static void q(Socket socket) {
        if (socket != null) {
            try {
                socket.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static boolean r(String str) {
        if (str != null) {
            if (str.startsWith(Format.DOWNLOAD_HTTP) || str.startsWith(Format.DOWNLOAD_HTTPS)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static int s(String str) {
        return b(str, 0);
    }

    public static String t(int i, int i2) {
        if (i >= 0 && i2 > 0) {
            return i + "-" + i2;
        } else if (i > 0) {
            return i + "-";
        } else if (i < 0 && i2 > 0) {
            return "-".concat(String.valueOf(i2));
        } else {
            return null;
        }
    }

    public static String u(List list) {
        if (list != null && list.size() != 0) {
            StringBuilder sb = new StringBuilder();
            int size = list.size();
            for (int i = 0; i < size; i++) {
                seu.b bVar = (seu.b) list.get(0);
                if (bVar != null) {
                    sb.append(bVar.a);
                    sb.append(": ");
                    sb.append(bVar.b);
                    sb.append("\r\n");
                }
            }
            return sb.toString();
        }
        return "";
    }

    public static String v(Map map) {
        if (map != null && map.size() != 0) {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry entry : map.entrySet()) {
                sb.append(entry.getKey());
                sb.append(": ");
                sb.append(entry.getValue());
                sb.append("\r\n");
            }
            return sb.toString();
        }
        return "";
    }

    public static boolean w() {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            return true;
        }
        return false;
    }

    public static boolean x(String str) {
        if (str != null) {
            if (str.startsWith("video/") || "application/octet-stream".equals(str) || "binary/octet-stream".equals(str)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
