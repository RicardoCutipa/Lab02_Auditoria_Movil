package o;

import android.text.TextUtils;
/* loaded from: classes4.dex */
public class g08 {
    public static long a = 3600;
    public static long b = 60;
    public static long c = 1;
    public static final String d = a(10);

    public static String a(int i) {
        StringBuilder sb = new StringBuilder(i);
        for (int i2 = 0; i2 < i; i2++) {
            sb.append(" ");
        }
        return sb.toString();
    }

    public static long b(String str) {
        String[] split;
        int length;
        long parseLong;
        long parseLong2;
        long parseLong3;
        if (TextUtils.isEmpty(str) || (length = (split = str.split(":")).length) > 3 || length == 1) {
            return -1L;
        }
        for (String str2 : split) {
            if (TextUtils.isEmpty(str2)) {
                return -1L;
            }
        }
        if (length == 3) {
            try {
                parseLong = Long.parseLong(split[0]);
                parseLong2 = Long.parseLong(split[1]);
                parseLong3 = Long.parseLong(split[2]);
            } catch (NumberFormatException e) {
                e.printStackTrace();
                return -1L;
            }
        } else {
            parseLong = 0;
            parseLong2 = 0;
            parseLong3 = 0;
        }
        if (length == 2) {
            parseLong2 = Long.parseLong(split[0]);
            parseLong3 = Long.parseLong(split[1]);
        }
        return (parseLong * a) + (parseLong2 * b) + (parseLong3 * c);
    }
}
