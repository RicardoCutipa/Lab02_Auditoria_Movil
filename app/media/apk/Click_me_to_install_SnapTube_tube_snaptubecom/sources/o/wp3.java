package o;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
/* loaded from: classes2.dex */
public class wp3 {
    public static String a(Bundle bundle, boolean z) {
        char c;
        if (bundle == null) {
            return null;
        }
        StringBuilder sb = null;
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            if (obj instanceof String) {
                c = 'S';
            } else if (obj instanceof Boolean) {
                c = 'B';
            } else if (obj instanceof Byte) {
                c = 'b';
            } else if (obj instanceof Character) {
                c = 'c';
            } else if (obj instanceof Double) {
                c = 'd';
            } else if (obj instanceof Float) {
                c = 'f';
            } else if (obj instanceof Integer) {
                c = 'i';
            } else if (obj instanceof Long) {
                c = 'l';
            } else if (obj instanceof Short) {
                c = 's';
            } else if (obj instanceof Bundle) {
                c = 'D';
            } else {
                c = 0;
            }
            if (c != 0 && (!z || c == 'D')) {
                if (sb == null) {
                    sb = new StringBuilder();
                }
                sb.append(c);
                sb.append('.');
                sb.append(Uri.encode(str));
                sb.append('=');
                if (c == 'D') {
                    sb.append(Uri.encode(a((Bundle) obj, false)));
                } else {
                    sb.append(Uri.encode(obj.toString()));
                }
                sb.append(';');
            }
        }
        if (sb == null) {
            return null;
        }
        return sb.toString();
    }

    public static String b(Intent intent) {
        if (intent == null) {
            return null;
        }
        Bundle extras = intent.getExtras();
        String uri = intent.toUri(0);
        String a = a(extras, true);
        if (a != null) {
            return uri + ";b_start;" + a + "b_end";
        }
        return uri;
    }

    public static Intent c(String str) {
        Bundle d;
        Intent parseUri = Intent.parseUri(str, 0);
        int indexOf = str.indexOf(";b_start");
        int indexOf2 = str.indexOf(";b_end");
        if (indexOf > 0 && indexOf2 > 0 && indexOf + 8 < indexOf2 && (d = d(str.substring(indexOf + 9, indexOf2 + 1))) != null) {
            parseUri.putExtras(d);
        }
        return parseUri;
    }

    public static Bundle d(String str) {
        if (str == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        int i = 0;
        while (i >= 0 && i < str.length()) {
            int indexOf = str.indexOf(61, i);
            int indexOf2 = str.indexOf(59, i);
            if (indexOf < 0 || indexOf2 < 0) {
                return null;
            }
            if (indexOf <= indexOf2 && indexOf >= i + 1) {
                String decode = Uri.decode(str.substring(indexOf + 1, indexOf2));
                String decode2 = Uri.decode(str.substring(i + 2, indexOf));
                if (str.startsWith("S.", i)) {
                    bundle.putString(decode2, decode);
                } else if (str.startsWith("B.", i)) {
                    bundle.putBoolean(decode2, Boolean.parseBoolean(decode));
                } else if (str.startsWith("b.", i)) {
                    bundle.putByte(decode2, Byte.parseByte(decode));
                } else if (str.startsWith("c.", i)) {
                    bundle.putChar(decode2, decode.charAt(0));
                } else if (str.startsWith("d.", i)) {
                    bundle.putDouble(decode2, Double.parseDouble(decode));
                } else if (str.startsWith("f.", i)) {
                    bundle.putFloat(decode2, Float.parseFloat(decode));
                } else if (str.startsWith("i.", i)) {
                    bundle.putInt(decode2, Integer.parseInt(decode));
                } else if (str.startsWith("l.", i)) {
                    bundle.putLong(decode2, Long.parseLong(decode));
                } else if (str.startsWith("s.", i)) {
                    bundle.putShort(decode2, Short.parseShort(decode));
                } else if (str.startsWith("D.", i)) {
                    bundle.putBundle(decode2, d(decode));
                }
            }
            i = indexOf2 + 1;
        }
        return bundle;
    }
}
