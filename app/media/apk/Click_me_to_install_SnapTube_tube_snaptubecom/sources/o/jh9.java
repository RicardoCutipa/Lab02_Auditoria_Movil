package o;

import android.view.View;
import com.iab.omid.library.mmadbridge.adsession.FriendlyObstructionPurpose;
/* loaded from: classes2.dex */
public class jh9 {
    public final jf9 a;
    public final String b;
    public final FriendlyObstructionPurpose c;
    public final String d;

    public jh9(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String str) {
        this.a = new jf9(view);
        this.b = view.getClass().getCanonicalName();
        this.c = friendlyObstructionPurpose;
        this.d = str;
    }

    public String a() {
        return this.d;
    }

    public FriendlyObstructionPurpose b() {
        return this.c;
    }

    public jf9 c() {
        return this.a;
    }

    public String d() {
        return this.b;
    }
}
