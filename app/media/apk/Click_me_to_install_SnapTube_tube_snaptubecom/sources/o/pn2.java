package o;

import android.util.TypedValue;
import com.wandoujia.base.config.GlobalConfig;
/* loaded from: classes3.dex */
public abstract class pn2 {
    public static final int a(float f) {
        return (int) TypedValue.applyDimension(1, f, GlobalConfig.getAppContext().getResources().getDisplayMetrics());
    }
}
