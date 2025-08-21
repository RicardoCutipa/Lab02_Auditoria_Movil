package com.zhihu.matisse.internal.entity;

import android.content.Context;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import com.zhihu.matisse.internal.ui.widget.IncapableDialog;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
/* loaded from: classes5.dex */
public class IncapableCause {
    public int a = 0;
    public String b;
    public String c;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes5.dex */
    public @interface Form {
    }

    public IncapableCause(String str) {
        this.c = str;
    }

    public static void a(Context context, IncapableCause incapableCause) {
        if (incapableCause == null) {
            return;
        }
        int i = incapableCause.a;
        if (i != 1) {
            if (i != 2) {
                Toast.makeText(context, incapableCause.c, 0).show();
                return;
            }
            return;
        }
        IncapableDialog.A2(incapableCause.b, incapableCause.c).show(((FragmentActivity) context).getSupportFragmentManager(), IncapableDialog.class.getName());
    }
}
