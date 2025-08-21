package o;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.widget.Button;
import com.snaptube.premium.R;
import com.snaptube.premium.selfupgrade.incremental_upgrade.UpgradeConfig;
/* loaded from: classes4.dex */
public class ke8 {
    public static /* synthetic */ void b(rw0 rw0Var, DialogInterface dialogInterface, int i) {
        if (i != -2) {
            if (i == -1) {
                c(rw0Var);
                com.snaptube.premium.selfupgrade.incremental_upgrade.b.w(true);
                return;
            }
            return;
        }
        dialogInterface.dismiss();
        com.snaptube.premium.selfupgrade.incremental_upgrade.b.w(false);
    }

    public static void c(rw0 rw0Var) {
        if (rw0Var != null) {
            rw0Var.n(null);
        }
    }

    public static void d(Activity activity, UpgradeConfig upgradeConfig, String str, final rw0 rw0Var) {
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setTitle("");
        builder.setMessage(activity.getResources().getString(R.string.dialog_msg));
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: o.je8
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ke8.b(rw0.this, dialogInterface, i);
            }
        };
        AlertDialog create = builder.create();
        create.setButton(-2, activity.getResources().getString(R.string.no), onClickListener);
        create.setButton(-1, activity.getResources().getString(R.string.yes), onClickListener);
        create.setCancelable(false);
        create.show();
        Button button = create.getButton(-2);
        Button button2 = create.getButton(-1);
        if (button != null) {
            button.setTextColor(activity.getResources().getColor(R.color.colorMainBlue));
        }
        if (button2 != null) {
            button2.setTextColor(activity.getResources().getColor(R.color.colorMainBlue));
        }
        com.snaptube.premium.selfupgrade.incremental_upgrade.b.v();
    }
}
