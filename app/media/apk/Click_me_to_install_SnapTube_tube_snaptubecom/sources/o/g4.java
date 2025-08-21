package o;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public final class g4 {
    public static final a a = new a(null);

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final void a(AppCompatActivity appCompatActivity) {
            cr3.f(appCompatActivity, "activity");
            ActionBar supportActionBar = appCompatActivity.getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.setHomeAsUpIndicator(R.drawable.ic_close_old);
            }
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }
}
