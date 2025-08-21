package o;

import android.view.View;
import com.iab.omid.library.mmadbridge.adsession.FriendlyObstructionPurpose;
/* loaded from: classes2.dex */
public abstract class hc {
    public static hc b(jc jcVar, lc lcVar) {
        zh9.a();
        zh9.c(jcVar, "AdSessionConfiguration is null");
        zh9.c(lcVar, "AdSessionContext is null");
        return new bf9(jcVar, lcVar);
    }

    public abstract void a(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String str);

    public abstract void c();

    public abstract void d(View view);

    public abstract void e();

    public abstract void f(View view);

    public abstract void g();
}
