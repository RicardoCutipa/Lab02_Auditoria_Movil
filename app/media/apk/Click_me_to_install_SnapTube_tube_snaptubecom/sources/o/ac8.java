package o;

import java.net.URL;
import java.net.URLConnection;
/* loaded from: classes2.dex */
public class ac8 {
    public final URL a;

    public ac8(URL url) {
        this.a = url;
    }

    public URLConnection a() {
        return this.a.openConnection();
    }

    public String toString() {
        return this.a.toString();
    }
}
