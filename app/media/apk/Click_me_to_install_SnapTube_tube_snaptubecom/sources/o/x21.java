package o;

import android.text.TextUtils;
/* loaded from: classes3.dex */
public class x21 {
    public static final fp4 a = fp4.h("application/json; charset=utf-8");
    public static String b;

    /* loaded from: classes3.dex */
    public static class a {
        public static String a(String str) {
            if (!TextUtils.isEmpty(str)) {
                return str.replace("#", "");
            }
            return str;
        }

        public static String b() {
            return "appli####cation/vnd####.and##roid.pac#kage-ar#ch#ive#".replace("#", "");
        }
    }
}
