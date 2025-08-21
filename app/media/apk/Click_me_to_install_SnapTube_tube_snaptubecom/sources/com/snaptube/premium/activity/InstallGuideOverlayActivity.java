package com.snaptube.premium.activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.snaptube.base.BaseActivity;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.util.ProductionEnv;
import o.oh5;
/* loaded from: classes3.dex */
public class InstallGuideOverlayActivity extends BaseActivity {
    public String b;
    public String c;

    /* loaded from: classes3.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            InstallGuideOverlayActivity.this.finish();
        }
    }

    /* loaded from: classes3.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            InstallGuideOverlayActivity.this.finish();
            NavigationManager.v0(view.getContext());
        }
    }

    private void y0(Intent intent) {
        if (intent != null && intent.getExtras() != null) {
            this.b = intent.getStringExtra("extra_app_name");
            String stringExtra = intent.getStringExtra("extra_media_name");
            this.c = stringExtra;
            if (TextUtils.isEmpty(stringExtra)) {
                this.c = "medias";
                return;
            }
            return;
        }
        ProductionEnv.throwExceptForDebugging(new Throwable("invalid intent"));
        finish();
    }

    @Override // com.snaptube.base.BaseActivity
    public boolean enableTransparentStatusBar() {
        return false;
    }

    @Override // com.snaptube.base.BaseActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_install_guide_overlay);
        oh5.a.b((ImageView) findViewById(R.id.imageGpOverlay), oh5.e);
        setFinishOnTouchOutside(false);
        y0(getIntent());
        ((TextView) findViewById(R.id.gp_overlay_install_tips)).setText(getString(R.string.gp_overlay_install_tips, this.b, this.c));
        ((Button) findViewById(R.id.ok_btn)).setOnClickListener(new a());
        findViewById(R.id.cancel_btn).setOnClickListener(new b());
    }
}
