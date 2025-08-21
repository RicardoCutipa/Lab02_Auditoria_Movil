package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.os.Build;
import com.bytedance.sdk.component.utils.ypP;
import java.lang.reflect.Field;
/* loaded from: classes.dex */
public class TTBaseActivity extends Activity {
    protected boolean oIF = false;

    public void NP(boolean z) {
        this.oIF = z;
    }

    @Override // android.app.Activity
    public void finish() {
        try {
            super.finish();
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Activity
    public void onPause() {
        if (Build.VERSION.SDK_INT >= 33) {
            try {
                super.onPause();
                return;
            } catch (IllegalArgumentException e) {
                ypP.EW("TTBaseActivity", "super.onPause(); run fail", e);
                try {
                    Field declaredField = Activity.class.getDeclaredField("mCalled");
                    declaredField.setAccessible(true);
                    declaredField.set(this, Boolean.TRUE);
                    return;
                } catch (Exception e2) {
                    ypP.EW("TTBaseActivity", "onPause() set mCalled fail", e2);
                    return;
                }
            }
        }
        super.onPause();
    }

    @Override // android.app.Activity
    public void onResume() {
        int i = Build.VERSION.SDK_INT;
        if (i <= 28 && i >= 24) {
            try {
                super.onResume();
                return;
            } catch (IllegalArgumentException e) {
                ypP.EW("TTBaseActivity", "super.onResume() run fail", e);
                try {
                    Field declaredField = Activity.class.getDeclaredField("mCalled");
                    declaredField.setAccessible(true);
                    declaredField.set(this, Boolean.TRUE);
                    return;
                } catch (Exception e2) {
                    ypP.EW("TTBaseActivity", "onResume set mCalled fail", e2);
                    return;
                }
            }
        }
        super.onResume();
    }
}
