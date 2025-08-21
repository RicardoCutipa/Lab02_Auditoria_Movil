package o;

import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import com.snaptube.premium.R;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.wandoujia.base.view.EventSimpleMaterialDesignDialog;
/* loaded from: classes3.dex */
public class y97 implements u3 {
    public final Context a;
    public final String b;

    /* loaded from: classes3.dex */
    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            y97.this.b();
        }
    }

    public y97(Context context, String str) {
        this.a = context;
        this.b = str;
    }

    public final void b() {
        if (TextUtils.isEmpty(this.b)) {
            return;
        }
        tt0.a(this.b);
        q48.l(this.a, R.string.copy_suc);
    }

    @Override // o.u3
    public void execute() {
        new EventSimpleMaterialDesignDialog.a(this.a).q(Config.Y3(this.a)).m(R.string.location).g(this.b).k(R.string.ok, null).h(R.string.copy, new a()).p();
        new ReportPropertyBuilder().setEventName("Click").setAction("click_file_location").reportEvent();
    }
}
