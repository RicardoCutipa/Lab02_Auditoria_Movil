package o;

import com.google.gson.JsonSyntaxException;
import com.snaptube.premium.push.fcm.model.NotificationData;
import com.snaptube.premium.push.fcm.model.PayloadDataType;
import com.snaptube.premium.push.fcm.model.PayloadExtraDataBase;
import com.snaptube.util.ProductionEnv;
/* loaded from: classes4.dex */
public final class qn5 {
    public final boolean a;
    public final String b;
    public final PayloadDataType c;
    public final PayloadExtraDataBase d;
    public long e;
    public String f;
    public boolean g;
    public int h;

    public qn5(boolean z, String str, PayloadDataType payloadDataType, PayloadExtraDataBase payloadExtraDataBase) {
        this.a = z;
        this.b = str;
        this.c = payloadDataType;
        this.d = payloadExtraDataBase;
    }

    public static qn5 a(boolean z, String str, PayloadDataType payloadDataType, String str2) {
        PayloadExtraDataBase payloadExtraDataBase;
        try {
            payloadExtraDataBase = (PayloadExtraDataBase) d03.b(str2, payloadDataType.getClazz());
        } catch (JsonSyntaxException e) {
            ProductionEnv.throwExceptForDebugging(new RuntimeException("Parses json string failed. ExtraDataJson: " + str2, e));
            payloadExtraDataBase = null;
        }
        if (payloadExtraDataBase == null) {
            return null;
        }
        return new qn5(z, str, payloadDataType, payloadExtraDataBase);
    }

    public String b() {
        PayloadExtraDataBase payloadExtraDataBase = this.d;
        if (payloadExtraDataBase != null && (payloadExtraDataBase instanceof NotificationData)) {
            NotificationData notificationData = (NotificationData) payloadExtraDataBase;
            if (NotificationData.STYLE_MEDIUM_PICTURE.equals(notificationData.style)) {
                return "medium";
            }
            if (NotificationData.STYLE_BIG_PICTURE.equals(notificationData.style)) {
                return "big";
            }
            return "small";
        }
        return null;
    }

    public int c() {
        return this.h;
    }

    public boolean d() {
        PayloadExtraDataBase payloadExtraDataBase = this.d;
        if (payloadExtraDataBase == null) {
            return false;
        }
        return payloadExtraDataBase.isHavePicture();
    }

    public boolean e() {
        return this.g;
    }

    public void f(boolean z) {
        this.g = z;
    }

    public void g(int i) {
        this.h = i;
    }

    public String toString() {
        return "PayloadData{reportArrive=" + this.a + ", campaignId='" + this.b + "', type=" + this.c + ", extraData=" + this.d + '}';
    }
}
