package o;

import net.pubnative.mediation.exception.AdPosRequestException;
/* loaded from: classes3.dex */
public abstract class up4 {
    public static final AdPosRequestException a(String str, String str2, int i, Throwable th) {
        cr3.f(str, "placementUnit");
        cr3.f(str2, "message");
        AdPosRequestException adPosRequestException = new AdPosRequestException(str2, th, i);
        adPosRequestException.setAdPos(str);
        return adPosRequestException;
    }

    public static /* synthetic */ AdPosRequestException b(String str, String str2, int i, Throwable th, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            th = null;
        }
        return a(str, str2, i, th);
    }
}
