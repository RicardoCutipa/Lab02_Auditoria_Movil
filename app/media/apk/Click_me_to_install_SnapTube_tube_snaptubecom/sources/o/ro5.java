package o;

import android.content.Context;
import android.content.SharedPreferences;
import com.snaptube.ads.selfbuild.cookie.SerializableHttpCookie;
import com.snaptube.util.ProductionEnv;
import java.net.CookieStore;
import java.net.HttpCookie;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* loaded from: classes3.dex */
public class ro5 implements CookieStore {
    public static final String c = "ro5";
    public SharedPreferences a;
    public Map b;

    public ro5(Context context) {
        this.a = context.getSharedPreferences("cookieStore", 0);
        e();
    }

    public static URI c(URI uri, HttpCookie httpCookie) {
        String scheme;
        String path;
        if (httpCookie.getDomain() != null) {
            String domain = httpCookie.getDomain();
            if (domain.charAt(0) == '.') {
                domain = domain.substring(1);
            }
            try {
                if (uri.getScheme() == null) {
                    scheme = "http";
                } else {
                    scheme = uri.getScheme();
                }
                if (httpCookie.getPath() == null) {
                    path = "/";
                } else {
                    path = httpCookie.getPath();
                }
                return new URI(scheme, domain, path, null);
            } catch (URISyntaxException e) {
                ProductionEnv.w(c, e);
                return uri;
            }
        }
        return uri;
    }

    public final boolean a(String str, String str2) {
        if (!str2.equals(str)) {
            if (!str2.endsWith("." + str)) {
                return false;
            }
        }
        return true;
    }

    @Override // java.net.CookieStore
    public synchronized void add(URI uri, HttpCookie httpCookie) {
        try {
            URI c2 = c(uri, httpCookie);
            Set set = (Set) this.b.get(c2);
            if (set == null) {
                set = new HashSet();
                this.b.put(c2, set);
            }
            set.remove(httpCookie);
            set.add(httpCookie);
            i(c2, httpCookie);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final boolean b(String str, String str2) {
        if (str2.equals(str)) {
            return true;
        }
        if (str2.startsWith(str) && str.charAt(str.length() - 1) == '/') {
            return true;
        }
        if (str2.startsWith(str) && str2.substring(str.length()).charAt(0) == '/') {
            return true;
        }
        return false;
    }

    public final List d(URI uri) {
        ArrayList arrayList = new ArrayList();
        for (URI uri2 : this.b.keySet()) {
            if (a(uri2.getHost(), uri.getHost()) && b(uri2.getPath(), uri.getPath())) {
                arrayList.addAll((Collection) this.b.get(uri2));
            }
        }
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                HttpCookie httpCookie = (HttpCookie) it2.next();
                if (httpCookie.hasExpired()) {
                    arrayList2.add(httpCookie);
                    it2.remove();
                }
            }
            if (!arrayList2.isEmpty()) {
                h(uri, arrayList2);
            }
        }
        return arrayList;
    }

    public final void e() {
        this.b = new HashMap();
        for (Map.Entry<String, ?> entry : this.a.getAll().entrySet()) {
            try {
                URI uri = new URI(entry.getKey().split("\\|", 2)[0]);
                HttpCookie decode = new SerializableHttpCookie().decode((String) entry.getValue());
                Set set = (Set) this.b.get(uri);
                if (set == null) {
                    set = new HashSet();
                    this.b.put(uri, set);
                }
                set.add(decode);
            } catch (URISyntaxException e) {
                ProductionEnv.w(c, e);
            }
        }
    }

    public final void f() {
        this.a.edit().clear().apply();
    }

    public final void g(URI uri, HttpCookie httpCookie) {
        SharedPreferences.Editor edit = this.a.edit();
        edit.remove(uri.toString() + "|" + httpCookie.getName());
        edit.apply();
    }

    @Override // java.net.CookieStore
    public synchronized List get(URI uri) {
        return d(uri);
    }

    @Override // java.net.CookieStore
    public synchronized List getCookies() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (URI uri : this.b.keySet()) {
            arrayList.addAll(d(uri));
        }
        return arrayList;
    }

    @Override // java.net.CookieStore
    public synchronized List getURIs() {
        return new ArrayList(this.b.keySet());
    }

    public final void h(URI uri, List list) {
        SharedPreferences.Editor edit = this.a.edit();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            edit.remove(uri.toString() + "|" + ((HttpCookie) it2.next()).getName());
        }
        edit.apply();
    }

    public final void i(URI uri, HttpCookie httpCookie) {
        SharedPreferences.Editor edit = this.a.edit();
        edit.putString(uri.toString() + "|" + httpCookie.getName(), new SerializableHttpCookie().encode(httpCookie));
        edit.apply();
    }

    @Override // java.net.CookieStore
    public synchronized boolean remove(URI uri, HttpCookie httpCookie) {
        boolean z;
        try {
            Set set = (Set) this.b.get(uri);
            if (set != null && set.remove(httpCookie)) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                g(uri, httpCookie);
            }
        } finally {
        }
        return z;
    }

    @Override // java.net.CookieStore
    public synchronized boolean removeAll() {
        this.b.clear();
        f();
        return true;
    }
}
