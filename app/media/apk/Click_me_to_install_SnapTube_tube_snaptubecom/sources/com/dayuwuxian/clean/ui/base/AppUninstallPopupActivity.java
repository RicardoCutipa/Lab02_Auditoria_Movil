package com.dayuwuxian.clean.ui.base;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.a;
import com.dayuwuxian.clean.R$id;
import com.dayuwuxian.clean.R$layout;
import com.dayuwuxian.clean.ui.base.AppUninstallPopupActivity;
import com.dayuwuxian.clean.util.AppUtil;
import com.snaptube.base.BaseCleanActivity;
import com.snaptube.premium.activity.ScanAppJunkFinishActivity;
import com.wandoujia.base.R$string;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import o.d03;
import o.ir0;
import o.ko;
/* loaded from: classes2.dex */
public class AppUninstallPopupActivity extends BaseCleanActivity {
    public BigDecimal a;
    public ArrayList b;
    public int c;
    public String d;
    public ImageView e;
    public TextView f;
    public TextView g;
    public boolean h = true;
    public Intent i;
    public boolean j;

    private void q0() {
        final String m = AppUtil.m(this.a);
        this.e = (ImageView) findViewById(R$id.iv_icon);
        this.f = (TextView) findViewById(R$id.tv_desc);
        this.g = (TextView) findViewById(R$id.tv_action_btn);
        a.y(this).x(new ko(this.d, null)).H0(this.e);
        this.f.setText(R$string.clean_outside_dialog_uninstall_hint);
        this.g.setOnClickListener(new View.OnClickListener() { // from class: o.xr
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AppUninstallPopupActivity.this.p0(m, view);
            }
        });
    }

    @Override // com.snaptube.base.BaseCleanActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        Bundle extras;
        ArrayList arrayList;
        long longValue;
        super.onCreate(bundle);
        setContentView(R$layout.activity_app_uninstall_popup);
        Intent intent = getIntent();
        this.i = intent;
        BigDecimal bigDecimal = null;
        if (intent == null) {
            extras = null;
        } else {
            extras = intent.getExtras();
        }
        this.j = AppUtil.R();
        if (extras != null) {
            Serializable serializable = extras.getSerializable("arg.junk_size");
            if (serializable instanceof BigDecimal) {
                bigDecimal = (BigDecimal) serializable;
            }
            this.a = bigDecimal;
            this.b = extras.getStringArrayList("arg.junk_paths");
            this.d = extras.getString("arg.package_name");
            this.c = extras.getInt("arg.junk_count", 0);
        }
        BigDecimal bigDecimal2 = this.a;
        if (bigDecimal2 != null && bigDecimal2.compareTo(new BigDecimal(0)) > 0 && (arrayList = this.b) != null && !arrayList.isEmpty() && !TextUtils.isEmpty(this.d)) {
            q0();
            String str = this.d;
            int i = this.c;
            BigDecimal bigDecimal3 = this.a;
            if (bigDecimal3 == null) {
                longValue = 0;
            } else {
                longValue = bigDecimal3.divide(AppUtil.c).longValue();
            }
            ir0.z("out_uninstall_page", "show", "app_uninstall_residual_files", str, i, longValue, this.j);
            return;
        }
        this.h = false;
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        long longValue;
        super.onDestroy();
        if (this.h) {
            String str = this.d;
            int i = this.c;
            BigDecimal bigDecimal = this.a;
            if (bigDecimal == null) {
                longValue = 0;
            } else {
                longValue = bigDecimal.divide(AppUtil.c).longValue();
            }
            ir0.z("out_uninstall_page", "close", "app_uninstall_residual_files", str, i, longValue, this.j);
        }
    }

    public final /* synthetic */ void p0(String str, View view) {
        s0(str);
        this.f.post(new Runnable() { // from class: o.yr
            @Override // java.lang.Runnable
            public final void run() {
                AppUninstallPopupActivity.this.finish();
            }
        });
    }

    public final void s0(String str) {
        long longValue;
        try {
            this.h = false;
            String str2 = this.d;
            int i = this.c;
            BigDecimal bigDecimal = this.a;
            if (bigDecimal == null) {
                longValue = 0;
            } else {
                longValue = bigDecimal.divide(AppUtil.c).longValue();
            }
            ir0.z("out_uninstall_page", "click", "app_uninstall_residual_files", str2, i, longValue, this.j);
            int i2 = ScanAppJunkFinishActivity.s;
            Intent intent = new Intent(this, ScanAppJunkFinishActivity.class);
            intent.putExtras(intent);
            intent.putExtra("arg.junk_paths", d03.h(this.b));
            intent.putExtra("clean_from", "dialog");
            intent.putExtra("title", getResources().getString(R$string.clean_outside_dialog_uninstalled_tittle, str));
            startActivity(intent);
        } catch (Exception unused) {
        }
    }
}
