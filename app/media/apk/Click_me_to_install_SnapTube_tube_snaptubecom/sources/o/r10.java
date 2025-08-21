package o;

import android.app.Activity;
import android.content.DialogInterface;
import com.snaptube.premium.batch_download.BatchVideoSelectManager;
/* loaded from: classes4.dex */
public class r10 implements e93 {
    public final BatchVideoSelectManager a;
    public final f93 b;

    /* loaded from: classes4.dex */
    public class a implements f93 {
        public final /* synthetic */ Activity a;

        public a(Activity activity) {
            this.a = activity;
        }

        @Override // o.f93
        public void a() {
            this.a.finish();
        }
    }

    /* loaded from: classes4.dex */
    public class b implements DialogInterface.OnClickListener {
        public final /* synthetic */ f93 a;

        public b(f93 f93Var) {
            this.a = f93Var;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            f93 f93Var = this.a;
            if (f93Var != null) {
                f93Var.a();
            }
        }
    }

    public r10(Activity activity, BatchVideoSelectManager batchVideoSelectManager) {
        this.a = batchVideoSelectManager;
        this.b = new a(activity);
    }

    @Override // o.e93
    public boolean a(f93 f93Var) {
        if (this.a.f0() > 0) {
            this.a.S(new b(f93Var), null);
            return true;
        }
        return false;
    }

    @Override // o.e93
    public f93 b() {
        return this.b;
    }
}
