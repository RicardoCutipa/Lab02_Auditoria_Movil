package com.snaptube.mixed_list.dagger;

import android.os.Bundle;
import com.snaptube.base.BaseActivity;
import o.fb1;
/* loaded from: classes3.dex */
public abstract class BaseDaggerActivity extends BaseActivity {
    public Object b;

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (fb1.a.equals(str)) {
            Object obj = this.b;
            if (obj != null) {
                return obj;
            }
            return getApplicationContext().getSystemService(str);
        }
        return super.getSystemService(str);
    }

    @Override // com.snaptube.base.BaseActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.b = y0();
    }

    public abstract Object y0();
}
