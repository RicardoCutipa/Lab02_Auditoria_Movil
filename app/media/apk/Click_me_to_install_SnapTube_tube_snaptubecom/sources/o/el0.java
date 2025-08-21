package o;
/* loaded from: classes5.dex */
public class el0 {
    public static int a(int i) {
        if (new pp3(2, 36).i(i)) {
            return i;
        }
        throw new IllegalArgumentException("radix " + i + " was not in valid range " + new pp3(2, 36));
    }

    public static final int b(char c, int i) {
        return Character.digit((int) c, i);
    }

    public static final boolean c(char c) {
        if (!Character.isWhitespace(c) && !Character.isSpaceChar(c)) {
            return false;
        }
        return true;
    }
}
