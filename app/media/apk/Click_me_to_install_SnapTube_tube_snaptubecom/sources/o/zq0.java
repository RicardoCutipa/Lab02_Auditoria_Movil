package o;

import com.dayuwuxian.clean.notification.CleanNotification;
/* loaded from: classes2.dex */
public final class zq0 {
    public static final zq0 a = new zq0();

    public static final String a(String str, CleanNotification cleanNotification) {
        cr3.f(str, "prefix");
        cr3.f(cleanNotification, "cleanNotification");
        String lowerCase = cleanNotification.name().toLowerCase();
        cr3.e(lowerCase, "toLowerCase(...)");
        return str + lowerCase;
    }
}
