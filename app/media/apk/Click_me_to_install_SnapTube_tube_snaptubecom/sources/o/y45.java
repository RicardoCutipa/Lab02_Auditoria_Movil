package o;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.ChooseDownloadPathActivity;
import com.snaptube.premium.dialog.NoEnoughSpaceDialog;
import com.wandoujia.base.view.c;
/* loaded from: classes4.dex */
public class y45 {

    /* loaded from: classes4.dex */
    public class a implements DialogInterface.OnClickListener {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ Context b;

        public a(boolean z, Context context) {
            this.a = z;
            this.b = context;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            if (this.a) {
                NavigationManager.q1(this.b, new Intent(this.b, ChooseDownloadPathActivity.class));
            }
        }
    }

    public static void b(Context context, String str, long j) {
        int i;
        boolean s = ap7.n().s(j);
        if (context != null) {
            if (!s && (vv7.i(context) instanceof AppCompatActivity) && NoEnoughSpaceDialog.K2((AppCompatActivity) context, "from_download")) {
                return;
            }
            c.e eVar = new c.e(context);
            if (s) {
                i = R.string.no_enough_space_warning_pick_dir;
            } else {
                i = R.string.no_enough_space;
            }
            eVar.f(i).m(R.string.download_failed).k(R.string.ok, new a(s, context)).p();
        }
        a(str, j);
    }

    public static void a(String str, long j) {
    }
}
