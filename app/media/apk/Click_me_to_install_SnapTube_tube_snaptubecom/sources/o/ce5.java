package o;

import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringsKt;
/* loaded from: classes5.dex */
public final class ce5 implements HostnameVerifier {
    public static final ce5 a = new ce5();

    public final List a(X509Certificate x509Certificate) {
        cr3.f(x509Certificate, "certificate");
        return CollectionsKt___CollectionsKt.r0(c(x509Certificate, 7), c(x509Certificate, 2));
    }

    public final String b(String str) {
        if (d(str)) {
            Locale locale = Locale.US;
            cr3.e(locale, "US");
            String lowerCase = str.toLowerCase(locale);
            cr3.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            return lowerCase;
        }
        return str;
    }

    public final List c(X509Certificate x509Certificate, int i) {
        Object obj;
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return vu0.j();
            }
            ArrayList arrayList = new ArrayList();
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && cr3.a(list.get(0), Integer.valueOf(i)) && (obj = list.get(1)) != null) {
                    arrayList.add((String) obj);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return vu0.j();
        }
    }

    public final boolean d(String str) {
        if (str.length() != ((int) zh8.b(str, 0, 0, 3, null))) {
            return false;
        }
        return true;
    }

    public final boolean e(String str, X509Certificate x509Certificate) {
        cr3.f(str, SiteExtractLog.INFO_HOST);
        cr3.f(x509Certificate, "certificate");
        if (si8.i(str)) {
            return h(str, x509Certificate);
        }
        return g(str, x509Certificate);
    }

    public final boolean f(String str, String str2) {
        if (str != null && str.length() != 0 && !wq7.M(str, ".", false, 2, null) && !wq7.w(str, "..", false, 2, null) && str2 != null && str2.length() != 0 && !wq7.M(str2, ".", false, 2, null) && !wq7.w(str2, "..", false, 2, null)) {
            if (!wq7.w(str, ".", false, 2, null)) {
                str = cr3.o(str, ".");
            }
            String str3 = str;
            if (!wq7.w(str2, ".", false, 2, null)) {
                str2 = cr3.o(str2, ".");
            }
            String b = b(str2);
            if (!StringsKt__StringsKt.R(b, "*", false, 2, null)) {
                return cr3.a(str3, b);
            }
            if (!wq7.M(b, "*.", false, 2, null) || StringsKt__StringsKt.b0(b, '*', 1, false, 4, null) != -1 || str3.length() < b.length() || cr3.a("*.", b)) {
                return false;
            }
            String substring = b.substring(1);
            cr3.e(substring, "this as java.lang.String).substring(startIndex)");
            if (!wq7.w(str3, substring, false, 2, null)) {
                return false;
            }
            int length = str3.length() - substring.length();
            if (length > 0 && StringsKt__StringsKt.g0(str3, '.', length - 1, false, 4, null) != -1) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final boolean g(String str, X509Certificate x509Certificate) {
        String b = b(str);
        List<String> c = c(x509Certificate, 2);
        if ((c instanceof Collection) && c.isEmpty()) {
            return false;
        }
        for (String str2 : c) {
            if (a.f(b, str2)) {
                return true;
            }
        }
        return false;
    }

    public final boolean h(String str, X509Certificate x509Certificate) {
        String e = o53.e(str);
        List<String> c = c(x509Certificate, 7);
        if ((c instanceof Collection) && c.isEmpty()) {
            return false;
        }
        for (String str2 : c) {
            if (cr3.a(e, o53.e(str2))) {
                return true;
            }
        }
        return false;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        Certificate certificate;
        cr3.f(str, SiteExtractLog.INFO_HOST);
        cr3.f(sSLSession, "session");
        if (d(str)) {
            try {
                certificate = sSLSession.getPeerCertificates()[0];
                if (certificate == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
                }
            } catch (SSLException unused) {
                return false;
            }
        }
        return e(str, (X509Certificate) certificate);
    }
}
