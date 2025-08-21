package o;

import java.io.File;
/* loaded from: classes5.dex */
public abstract class e62 {
    public static final String b(File file, File file2, String str) {
        StringBuilder sb = new StringBuilder(file.toString());
        if (file2 != null) {
            sb.append(" -> " + file2);
        }
        if (str != null) {
            sb.append(": " + str);
        }
        String sb2 = sb.toString();
        cr3.e(sb2, "toString(...)");
        return sb2;
    }
}
