package o;

import android.app.Activity;
import dagger.Provides;
/* loaded from: classes3.dex */
public class j6 {
    public Activity a;

    public j6(Activity activity) {
        this.a = activity;
    }

    @Provides
    public ec3 a() {
        j58.a(this.a);
        return null;
    }
}
