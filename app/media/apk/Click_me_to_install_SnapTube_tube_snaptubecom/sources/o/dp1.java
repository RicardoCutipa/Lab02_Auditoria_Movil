package o;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.snaptube.util.ProductionEnv;
import com.vungle.ads.internal.ui.AdActivity;
import com.wandoujia.base.config.DomainKey;
import com.wandoujia.base.config.GlobalConfig;
import java.io.IOException;
import java.net.ConnectException;
import java.net.InetAddress;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.net.ssl.SSLHandshakeException;
import kotlin.text.Regex;
import okhttp3.internal.connection.RealConnection;
/* loaded from: classes4.dex */
public final class dp1 {
    public static final dp1 a = new dp1();
    public static final List b = vu0.m(new Regex("^(10\\.(?:[0-9]|[1-9][0-9]|1(?:[0-9][0-9])|2(?:[0-4][0-9]|5[0-5]))\\.(?:[0-9]|[1-9][0-9]|1(?:[0-9][0-9])|2(?:[0-4][0-9]|5[0-5]))\\.(?:[0-9]|[1-9][0-9]|1(?:[0-9][0-9])|2(?:[0-4][0-9]|5[0-5])))$"), new Regex("^(172\\.(?:1[6-9]|2[0-9]|3[0-1])\\.(?:[0-9]|[1-9][0-9]|1(?:[0-9][0-9])|2(?:[0-4][0-9]|5[0-5]))\\.(?:[0-9]|[1-9][0-9]|1(?:[0-9][0-9])|2(?:[0-4][0-9]|5[0-5])))$"), new Regex("^(192\\.168\\.(?:[0-9]|[1-9][0-9]|1(?:[0-9][0-9])|2(?:[0-4][0-9]|5[0-5]))\\.(?:[0-9]|[1-9][0-9]|1(?:[0-9][0-9])|2(?:[0-4][0-9]|5[0-5])))$"), new Regex("^(127\\.(?:[0-9]|[1-9][0-9]|1(?:[0-9][0-9])|2(?:[0-4][0-9]|5[0-5]))\\.(?:[0-9]|[1-9][0-9]|1(?:[0-9][0-9])|2(?:[0-4][0-9]|5[0-5]))\\.(?:[0-9]|[1-9][0-9]|1(?:[0-9][0-9])|2(?:[0-4][0-9]|5[0-5])))$"), new Regex("^(0\\.0\\.0\\.0)$"));

    public static final di6 a(di6 di6Var, String str) {
        cr3.f(di6Var, AdActivity.REQUEST_KEY_EXTRA);
        if (str != null) {
            if (cr3.a(str, di6Var.k().i())) {
                ProductionEnv.debugLog("DomainHelper", "newDomain:" + str + " is same with request host");
                return di6Var;
            }
            di6 b2 = di6Var.i().t(di6Var.k().k().r(str).f()).b();
            if (b2 != null) {
                return b2;
            }
            return di6Var;
        }
        return di6Var;
    }

    public static final String b(ig0 ig0Var) {
        oc6 oc6Var;
        RealConnection l;
        Socket socket;
        InetAddress inetAddress;
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        if (ig0Var instanceof oc6) {
            oc6Var = (oc6) ig0Var;
        } else {
            oc6Var = null;
        }
        if (oc6Var == null || (l = oc6Var.l()) == null || (socket = l.socket()) == null || (inetAddress = socket.getInetAddress()) == null) {
            return null;
        }
        return inetAddress.getHostAddress();
    }

    public static final String c(String str) {
        Object obj;
        cr3.f(str, "currentHost");
        List c = bp1.a.c();
        int indexOf = c.indexOf(str);
        if (indexOf != -1 && indexOf < c.size() - 1) {
            return (String) c.get(indexOf + 1);
        }
        Iterator it2 = c.iterator();
        while (true) {
            if (it2.hasNext()) {
                obj = it2.next();
                if (!TextUtils.equals(str, (String) obj)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        return (String) obj;
    }

    public static final String e() {
        return bp1.a.c().toString();
    }

    public static final boolean h(String str, IOException iOException) {
        Object obj;
        boolean B = z35.B(GlobalConfig.getAppContext());
        ProductionEnv.debugLog("DomainHelper", "hostAddress:" + str + " ,networkConnected:" + B + ", error:" + iOException);
        if (!B) {
            return false;
        }
        if (str != null && !wq7.A(str)) {
            Iterator it2 = b.iterator();
            while (true) {
                if (it2.hasNext()) {
                    obj = it2.next();
                    if (((Regex) obj).containsMatchIn(str)) {
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            if (((Regex) obj) == null && !(iOException instanceof UnknownHostException) && !(iOException instanceof SocketTimeoutException) && !(iOException instanceof ConnectException) && !(iOException instanceof SocketException) && !(iOException instanceof SSLHandshakeException)) {
                return false;
            }
        }
        return true;
    }

    public final String d(String str, List list) {
        Object obj;
        cr3.f(str, "currentHost");
        cr3.f(list, "remoteBackupDomainList");
        int indexOf = list.indexOf(str);
        if (indexOf != -1 && indexOf < list.size() - 1) {
            return (String) list.get(indexOf + 1);
        }
        Iterator it2 = list.iterator();
        while (true) {
            if (it2.hasNext()) {
                obj = it2.next();
                if (!TextUtils.equals(str, (String) obj)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        return (String) obj;
    }

    public final List f(String str) {
        cr3.f(str, "defaultHost");
        Map d = bp1.a.d();
        if (d != null) {
            String g = a.g(str);
            if (d.containsKey(g)) {
                return (List) d.get(g);
            }
            return null;
        }
        return null;
    }

    public final String g(String str) {
        DomainKey[] values;
        cr3.f(str, "defaultHost");
        for (DomainKey domainKey : DomainKey.values()) {
            if (TextUtils.equals(str, domainKey.getDefaultHost())) {
                return domainKey.getRemoteKey();
            }
        }
        return null;
    }
}
