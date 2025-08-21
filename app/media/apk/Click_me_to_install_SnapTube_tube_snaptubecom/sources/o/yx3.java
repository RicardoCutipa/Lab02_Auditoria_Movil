package o;

import java.nio.charset.Charset;
import java.security.MessageDigest;
/* loaded from: classes.dex */
public interface yx3 {
    public static final Charset a = Charset.forName("UTF-8");

    boolean equals(Object obj);

    int hashCode();

    void updateDiskCacheKey(MessageDigest messageDigest);
}
