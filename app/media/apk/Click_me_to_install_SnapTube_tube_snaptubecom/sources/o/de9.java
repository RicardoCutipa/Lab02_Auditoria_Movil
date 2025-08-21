package o;

import android.content.Context;
import com.wandoujia.base.R$string;
import com.zhihu.matisse.internal.entity.IncapableCause;
import com.zhihu.matisse.internal.entity.Item;
import java.io.File;
/* loaded from: classes4.dex */
public final class de9 extends a27 {
    public static final a f = new a(null);
    public final Context e;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public de9(Context context) {
        super(context);
        cr3.f(context, "context");
        this.e = context;
    }

    @Override // o.a27
    public IncapableCause j(Item item) {
        String str;
        if (item != null && (str = item.h) != null) {
            File file = new File(str);
            if (file.exists() && file.length() > 20971520) {
                return new IncapableCause(this.e.getApplicationContext().getString(R$string.file_exceeds_size_limit));
            }
        }
        if (l()) {
            return new IncapableCause(this.e.getApplicationContext().getString(R$string.exceeds_limit_tip));
        }
        return null;
    }
}
