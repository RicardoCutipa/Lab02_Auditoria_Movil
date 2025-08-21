package o;

import android.view.View;
import com.wandoujia.base.view.CommonErrorView;
/* loaded from: classes4.dex */
public final class a55 implements es8 {
    public final CommonErrorView a;

    public a55(CommonErrorView commonErrorView) {
        this.a = commonErrorView;
    }

    public static a55 a(View view) {
        if (view != null) {
            return new a55((CommonErrorView) view);
        }
        throw new NullPointerException("rootView");
    }

    public CommonErrorView b() {
        return this.a;
    }
}
