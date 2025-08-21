package a1;

import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
/* loaded from: classes.dex */
public abstract class d implements DialogInterface.OnClickListener {
    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i6) {
        try {
            q qVar = (q) this;
            Intent intent = qVar.f75a;
            if (intent != null) {
                qVar.f76b.startActivityForResult(intent, qVar.f77c);
            }
        } catch (ActivityNotFoundException unused) {
        } finally {
            dialogInterface.dismiss();
        }
    }
}
