package o;

import android.content.ContentValues;
import com.mbridge.msdk.foundation.entity.CampaignEx;
/* loaded from: classes3.dex */
public abstract class s9 {
    public static final ContentValues a(p9 p9Var) {
        cr3.f(p9Var, "<this>");
        ContentValues contentValues = new ContentValues();
        contentValues.put(CampaignEx.JSON_KEY_PACKAGE_NAME, p9Var.b());
        contentValues.put("activate_count", Integer.valueOf(p9Var.a()));
        return contentValues;
    }
}
