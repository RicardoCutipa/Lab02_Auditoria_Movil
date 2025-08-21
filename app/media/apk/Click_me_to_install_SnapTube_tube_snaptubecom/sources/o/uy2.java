package o;

import android.content.Context;
import com.snaptube.premium.NavigationManager;
/* loaded from: classes3.dex */
public class uy2 implements u3 {
    public Context a;
    public String b;
    public String c;
    public String d;
    public String e;
    public boolean f = false;

    public uy2(Context context, String str, String str2) {
        this.a = context;
        this.b = str;
        this.d = str2;
    }

    public uy2 a(boolean z) {
        this.f = z;
        return this;
    }

    public uy2 b(String str) {
        this.c = str;
        return this;
    }

    @Override // o.u3
    public void execute() {
        NavigationManager.X0(this.a, this.d, this.b, this.f, this.c, this.e, true);
    }
}
