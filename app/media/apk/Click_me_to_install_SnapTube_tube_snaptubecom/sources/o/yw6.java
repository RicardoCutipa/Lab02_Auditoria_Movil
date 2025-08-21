package o;

import android.text.TextUtils;
import com.snaptube.premium.search.plugin.log.SearchError;
import com.snaptube.premium.search.plugin.log.SearchException;
import java.io.IOException;
import java.io.InterruptedIOException;
import org.json.JSONException;
/* loaded from: classes4.dex */
public class yw6 {
    public static final String[] a = {"SearchException", "EOFException", "ConnectException", "SocketException", "SSLException", "SSLProtocolException", "CertificateException", "CertPathValidatorException", "HttpRetryException", "NoRouteToHostException", "SearchIgnoreException"};

    public static String a(String str) {
        String[] strArr;
        for (String str2 : a) {
            if (str.contains(str2)) {
                return str2;
            }
        }
        return "OtherException";
    }

    public static SearchError b(Throwable th) {
        if (th instanceof SearchException) {
            return ((SearchException) th).getError();
        }
        if (th == null) {
            return SearchError.UNKNOWN_ERROR;
        }
        try {
            throw th;
        } catch (InterruptedIOException unused) {
            return SearchError.INTERRUPTED_ERROR;
        } catch (IOException unused2) {
            return SearchError.NETWORK_ERROR;
        } catch (JSONException unused3) {
            return SearchError.PARSE_ERROR;
        } catch (Throwable unused4) {
            return SearchError.UNKNOWN_ERROR;
        }
    }

    public static String c(String str) {
        if (TextUtils.isEmpty(str)) {
            return "UnknownHostException";
        }
        if (str.contains("SocketTimeoutException")) {
            return "SocketTimeoutException";
        }
        if (str.contains("No address")) {
            return "DnsException";
        }
        if (str.contains("NullPointerException")) {
            return "NullPointerException";
        }
        if (str.contains("SSLHandshakeException")) {
            return "SSLHandshakeException";
        }
        if (str.contains("ErrnoException")) {
            return "ErrnoException";
        }
        if (str.contains("InterruptedIOException")) {
            return "InterruptedIOException";
        }
        return a(str);
    }
}
