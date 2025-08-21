package com.dayuwuxian.clean.ui.permission;

import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import com.dayuwuxian.clean.R$layout;
import com.snaptube.base.BaseCleanActivity;
/* loaded from: classes2.dex */
public class GuidePermissionActivity extends BaseCleanActivity {
    @Override // com.snaptube.base.BaseCleanActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setGravity(8388693);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.height = -2;
        attributes.width = -1;
        window.setAttributes(attributes);
        setContentView(R$layout.activity_guide_permission);
    }
}
