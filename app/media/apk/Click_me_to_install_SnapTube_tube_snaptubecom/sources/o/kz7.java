package o;

import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieDrawable;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class kz7 {
    public final Map a = new HashMap();
    public boolean d = true;
    public final LottieAnimationView b = null;
    public final LottieDrawable c = null;

    public String b(String str, String str2) {
        return a(str2);
    }

    public final String c(String str, String str2) {
        if (this.d && this.a.containsKey(str2)) {
            return (String) this.a.get(str2);
        }
        String b = b(str, str2);
        if (this.d) {
            this.a.put(str2, b);
        }
        return b;
    }

    public String a(String str) {
        return str;
    }
}
