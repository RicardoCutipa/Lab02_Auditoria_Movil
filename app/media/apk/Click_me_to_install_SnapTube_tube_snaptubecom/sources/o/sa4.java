package o;

import android.content.Intent;
import android.os.Bundle;
/* loaded from: classes4.dex */
public class sa4 {
    public static Intent a(String str) {
        return b(str, null);
    }

    public static Intent b(String str, Bundle bundle) {
        Intent intent = new Intent("phoenix.intent.action.LOG_REPORT");
        intent.addCategory("android.intent.category.DEFAULT");
        intent.putExtra("report_from", str);
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        return intent;
    }
}
