package o;

import android.util.Pair;
import java.util.Stack;
/* loaded from: classes3.dex */
public class cw3 {
    public static Pair a(String str, int i) {
        if (str != null && i < str.length()) {
            Stack stack = new Stack();
            int length = str.length();
            int i2 = -1;
            while (true) {
                if (i < length) {
                    char charAt = str.charAt(i);
                    if (charAt == '{') {
                        if (i2 == -1) {
                            i2 = i;
                        }
                        stack.push(Character.valueOf(charAt));
                    } else if (charAt == '}' && i2 != -1) {
                        stack.pop();
                        if (stack.empty()) {
                            break;
                        }
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i2 != -1 && i != -1 && i > i2) {
                return new Pair(Integer.valueOf(i2), Integer.valueOf(i));
            }
        }
        return null;
    }
}
