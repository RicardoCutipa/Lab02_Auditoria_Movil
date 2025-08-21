package o;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
/* loaded from: classes3.dex */
public final class xp3 implements dc6 {
    public final String a;
    public final Object b;

    public xp3(String str, Object obj) {
        cr3.f(str, "key");
        this.a = str;
        this.b = obj;
    }

    @Override // o.dc6
    public Object a(Object obj, rx3 rx3Var) {
        Bundle extras;
        Object obj2;
        Object obj3;
        Object obj4;
        cr3.f(rx3Var, "property");
        if (obj instanceof Fragment) {
            Bundle arguments = ((Fragment) obj).getArguments();
            if (arguments == null || (obj4 = arguments.get(this.a)) == null) {
                return this.b;
            }
            return obj4;
        } else if (obj instanceof android.app.Fragment) {
            Bundle arguments2 = ((android.app.Fragment) obj).getArguments();
            if (arguments2 == null || (obj3 = arguments2.get(this.a)) == null) {
                return this.b;
            }
            return obj3;
        } else {
            cr3.d(obj, "null cannot be cast to non-null type android.app.Activity");
            Intent intent = ((Activity) obj).getIntent();
            if (intent == null || (extras = intent.getExtras()) == null || (obj2 = extras.get(this.a)) == null) {
                return this.b;
            }
            return obj2;
        }
    }
}
