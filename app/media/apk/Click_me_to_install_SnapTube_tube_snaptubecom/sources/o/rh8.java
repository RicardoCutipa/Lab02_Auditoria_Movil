package o;

import android.content.Context;
import com.snaptube.account.UserScope;
import com.snaptube.data.remote.RemoteProtoBufDataSource;
import dagger.Provides;
/* loaded from: classes4.dex */
public class rh8 {
    public Context a;

    public rh8(Context context) {
        this.a = context;
    }

    @Provides
    @UserScope
    public dl1 a(p34 p34Var) {
        return new dl1(p34Var);
    }

    @Provides
    @UserScope
    public l66 b(k66 k66Var, tw5 tw5Var) {
        return new RemoteProtoBufDataSource(k66Var, tw5Var);
    }
}
