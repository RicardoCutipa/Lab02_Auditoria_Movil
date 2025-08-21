package o;

import com.snaptube.player.speed.PlaySpeed;
/* loaded from: classes3.dex */
public final class rr5 {
    public static final rr5 a = new rr5();
    public static PlaySpeed b = PlaySpeed.NORMAL;
    public static String c = "";
    public static boolean d;
    public static boolean e;

    public final PlaySpeed a() {
        return b;
    }

    public final String b() {
        return c;
    }

    public final boolean c() {
        return e;
    }

    public final boolean d() {
        return d;
    }

    public final void e() {
        b = PlaySpeed.NORMAL;
        c = "";
        d = false;
        e = false;
    }

    public final void f(boolean z) {
        d = z;
    }

    public final void g(PlaySpeed playSpeed) {
        cr3.f(playSpeed, "<set-?>");
        b = playSpeed;
    }

    public final void h(String str) {
        cr3.f(str, "<set-?>");
        c = str;
    }

    public final void i(boolean z) {
        e = z;
    }
}
