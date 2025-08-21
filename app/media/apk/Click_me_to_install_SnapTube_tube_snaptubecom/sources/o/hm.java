package o;

import android.content.Context;
import dagger.Provides;
import javax.inject.Singleton;
/* loaded from: classes3.dex */
public class hm {
    public final Context a;

    public hm(Context context) {
        this.a = context;
    }

    @Provides
    @Singleton
    public ih3 a() {
        return new wg8(this.a);
    }
}
