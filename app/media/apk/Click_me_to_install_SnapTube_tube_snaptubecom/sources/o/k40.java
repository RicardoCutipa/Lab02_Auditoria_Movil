package o;

import android.view.View;
import com.wandoujia.mvc.BaseModel;
import java.util.List;
/* loaded from: classes4.dex */
public abstract class k40 implements BaseModel {
    public final String a;
    public final String b;
    public final List c;

    public k40(String str, String str2, List list) {
        this.a = str;
        this.b = str2;
        this.c = list;
    }

    public abstract List g(View view);
}
