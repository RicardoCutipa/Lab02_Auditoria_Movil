package o;

import android.media.ExifInterface;
/* loaded from: classes5.dex */
public abstract class t62 {
    public static ExifInterface a(String str) {
        if (str != null) {
            return new ExifInterface(str);
        }
        throw new NullPointerException("filename should not be null");
    }
}
