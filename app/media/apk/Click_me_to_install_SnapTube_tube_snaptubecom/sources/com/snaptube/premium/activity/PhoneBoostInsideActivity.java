package com.snaptube.premium.activity;

import android.text.TextUtils;
import com.dayuwuxian.clean.ui.base.CleanBaseActivity;
import com.snaptube.ads.base.AdsPos;
import o.sp0;
/* loaded from: classes3.dex */
public class PhoneBoostInsideActivity extends PhoneBoostActivity {
    @Override // com.snaptube.premium.activity.PhoneBoostActivity, com.snaptube.premium.activity.CleanActivity, o.wp0
    public void j0(AdsPos adsPos, String str, sp0 sp0Var) {
        String stringExtra = getIntent().getStringExtra("clean_from");
        String stringExtra2 = getIntent().getStringExtra("fragment_name");
        if (TextUtils.isEmpty(stringExtra2)) {
            stringExtra2 = CleanBaseActivity.m;
        }
        boolean a = CleanAdRedirectActivity.c.a(this, adsPos, str, getClass().getName(), stringExtra, stringExtra2);
        if (sp0Var != null) {
            sp0Var.a(a);
        }
    }
}
