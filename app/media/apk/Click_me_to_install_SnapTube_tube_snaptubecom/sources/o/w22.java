package o;

import java.security.MessageDigest;
/* loaded from: classes.dex */
public final class w22 implements yx3 {
    public static final w22 b = new w22();

    public static w22 a() {
        return b;
    }

    public String toString() {
        return "EmptySignature";
    }

    @Override // o.yx3
    public void updateDiskCacheKey(MessageDigest messageDigest) {
    }
}
