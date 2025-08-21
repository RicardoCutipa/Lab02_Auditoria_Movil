package com.snaptube.premium.activity;

import com.dayuwuxian.clean.ui.base.CleanBaseActivity;
import com.snaptube.ads.base.AdsPos;
import com.snaptube.premium.activity.CleanAdRedirectActivity;
import kotlin.Metadata;
import o.cr3;
import o.sp0;
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/snaptube/premium/activity/OuterScanActivity;", "Lcom/snaptube/premium/activity/BaseScanActivity;", "<init>", "()V", "Lcom/snaptube/ads/base/AdsPos;", "adsPos", "", "entrance", "Lo/sp0;", "callback", "Lo/dd8;", "j0", "(Lcom/snaptube/ads/base/AdsPos;Ljava/lang/String;Lo/sp0;)V", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class OuterScanActivity extends BaseScanActivity {
    @Override // com.snaptube.premium.activity.CleanActivity, o.wp0
    public void j0(AdsPos adsPos, String str, sp0 sp0Var) {
        CleanAdRedirectActivity.a aVar = CleanAdRedirectActivity.c;
        String name = OuterScanActivity.class.getName();
        cr3.e(name, "this.javaClass.name");
        String stringExtra = getIntent().getStringExtra("clean_from");
        if (stringExtra == null) {
            stringExtra = "shortcut_entrance";
        }
        String str2 = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("fragment_name");
        if (stringExtra2 == null) {
            stringExtra2 = CleanBaseActivity.d;
        }
        String str3 = stringExtra2;
        cr3.e(str3, "intent.getStringExtra(Cl…nBaseActivity.TARGET_SCAN");
        boolean a = aVar.a(this, adsPos, str, name, str2, str3);
        if (sp0Var != null) {
            sp0Var.a(a);
        }
    }
}
