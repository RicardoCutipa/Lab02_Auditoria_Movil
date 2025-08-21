package o;

import android.content.Context;
import com.google.firebase.abt.FirebaseABTesting;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes2.dex */
public class s1 {
    public final Map a = new HashMap();
    public final Context b;
    public final b76 c;

    public s1(Context context, b76 b76Var) {
        this.b = context;
        this.c = b76Var;
    }

    public FirebaseABTesting a(String str) {
        return new FirebaseABTesting(this.b, this.c, str);
    }

    public synchronized FirebaseABTesting b(String str) {
        try {
            if (!this.a.containsKey(str)) {
                this.a.put(str, a(str));
            }
        } catch (Throwable th) {
            throw th;
        }
        return (FirebaseABTesting) this.a.get(str);
    }
}
