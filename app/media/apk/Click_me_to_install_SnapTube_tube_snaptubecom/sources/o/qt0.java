package o;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.snaptube.premium.ClipMonitor.ClipMonitorDownloadActivity;
import com.snaptube.premium.NavigationManager;
/* loaded from: classes3.dex */
public class qt0 {
    public String a;

    /* loaded from: classes3.dex */
    public static class a {
        public static final qt0 a = new qt0();
    }

    public qt0() {
    }

    public static qt0 a() {
        return a.a;
    }

    public qt0 b(String str) {
        this.a = str;
        return this;
    }

    public void c(Context context) {
        if (TextUtils.isEmpty(this.a)) {
            return;
        }
        Intent intent = new Intent(context, ClipMonitorDownloadActivity.class);
        intent.putExtra("url", this.a);
        NavigationManager.q1(context, intent);
    }
}
