package o;

import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
/* loaded from: classes.dex */
public abstract class nl5 {
    private static final ThreadLocal<ql5> a = new ThreadLocal<>();

    @RequiresApi(23)
    /* loaded from: classes.dex */
    public static class a {
        @DoNotInline
        public static boolean a(Paint paint, String str) {
            return paint.hasGlyph(str);
        }
    }

    public static boolean a(@NonNull Paint paint, @NonNull String str) {
        if (Build.VERSION.SDK_INT >= 23) {
            return a.a(paint, str);
        }
        int length = str.length();
        if (length == 1 && Character.isWhitespace(str.charAt(0))) {
            return true;
        }
        float measureText = paint.measureText("\udfffd");
        float measureText2 = paint.measureText("m");
        float measureText3 = paint.measureText(str);
        float f = 0.0f;
        if (measureText3 == 0.0f) {
            return false;
        }
        if (str.codePointCount(0, str.length()) > 1) {
            if (measureText3 > measureText2 * 2.0f) {
                return false;
            }
            int i = 0;
            while (i < length) {
                int charCount = Character.charCount(str.codePointAt(i)) + i;
                f += paint.measureText(str, i, charCount);
                i = charCount;
            }
            if (measureText3 >= f) {
                return false;
            }
        }
        if (measureText3 != measureText) {
            return true;
        }
        ql5 b = b();
        paint.getTextBounds("\udfffd", 0, 2, (Rect) b.a);
        paint.getTextBounds(str, 0, length, (Rect) b.b);
        return !((Rect) b.a).equals(b.b);
    }

    private static ql5 b() {
        ThreadLocal<ql5> threadLocal = a;
        ql5 ql5Var = threadLocal.get();
        if (ql5Var == null) {
            ql5 ql5Var2 = new ql5(new Rect(), new Rect());
            threadLocal.set(ql5Var2);
            return ql5Var2;
        }
        ((Rect) ql5Var.a).setEmpty();
        ((Rect) ql5Var.b).setEmpty();
        return ql5Var;
    }
}
