package com.tencent.shadow.core.runtime;

import android.app.AlertDialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
/* loaded from: classes.dex */
public class ShadowAlertDialog extends AlertDialog {
    public ShadowAlertDialog(Context context) {
        super(ShadowDialog.getBaseContext(context));
    }

    public ShadowAlertDialog(ContextWrapper contextWrapper, int i6) {
        super(ShadowDialog.getBaseContext(contextWrapper), i6);
    }

    public ShadowAlertDialog(ContextWrapper contextWrapper, boolean z5, DialogInterface.OnCancelListener onCancelListener) {
        super(ShadowDialog.getBaseContext(contextWrapper), z5, onCancelListener);
    }
}
