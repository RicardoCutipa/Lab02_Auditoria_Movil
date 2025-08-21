package l3;

import e5.i;
import java.io.File;
import java.net.URI;
import java.net.URL;
import y4.f;
/* compiled from: utils.kt */
/* loaded from: classes.dex */
public final class d {
    public static boolean a(String str) {
        boolean z5;
        if (str != null && str.length() != 0) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (z5) {
            return true;
        }
        File file = new File(str);
        if (!file.exists()) {
            return true;
        }
        if (file.isFile()) {
            return file.delete();
        }
        File[] listFiles = file.listFiles();
        f.e(listFiles, "listFiles(...)");
        for (File file2 : listFiles) {
            if (!a(file2.getAbsolutePath())) {
                return false;
            }
        }
        return file.delete();
    }

    public static String b(String str) {
        if (str != null) {
            try {
                if (i.D(str, " ", 0, false, 6) >= 0) {
                    URL url = new URL(str);
                    URL url2 = new URI(url.getProtocol(), url.getUserInfo(), url.getHost(), url.getPort(), url.getPath(), url.getQuery(), url.getRef()).toURL();
                    f.e(url2, "toURL(...)");
                    return url2.toString();
                }
                return str;
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
        return str;
    }
}
