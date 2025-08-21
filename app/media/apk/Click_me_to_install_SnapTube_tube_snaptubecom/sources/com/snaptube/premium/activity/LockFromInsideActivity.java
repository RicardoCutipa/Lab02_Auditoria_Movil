package com.snaptube.premium.activity;

import android.text.TextUtils;
import o.k31;
/* loaded from: classes3.dex */
public class LockFromInsideActivity extends LockFromSendActivity {
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.A && TextUtils.equals(this.t, "vault") && k31.m() && !TextUtils.isEmpty(getSharedPreferences("safe_box_content_sp", 0).getString("key_is_safe_box_pw", null))) {
            s1("vault_from_temp_left");
        }
    }
}
