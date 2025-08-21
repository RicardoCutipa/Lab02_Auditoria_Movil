package com.tencent.shadow.core.runtime;

import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
/* loaded from: classes.dex */
public class ShadowDialog extends Dialog {
    public ShadowDialog(Context context) {
        super(getBaseContext(context));
    }

    public static Context getBaseContext(Context context) {
        if (context instanceof ShadowContext) {
            context = ((ShadowContext) context).getBaseContext();
            try {
                if (context.getClass().getCanonicalName().contains("androidx.appcompat.view.ContextThemeWrapper")) {
                    return ((ContextWrapper) context).getBaseContext();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return context;
    }

    public ShadowDialog(Context context, int i6) {
        super(getBaseContext(context), i6);
    }

    public ShadowDialog(Context context, boolean z5, DialogInterface.OnCancelListener onCancelListener) {
        super(getBaseContext(context), z5, onCancelListener);
    }
}
