package com.snaptube.premium.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.snaptube.ads.base.AdsPos;
import com.snaptube.base.BaseCleanActivity;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.activity.CleanSplashAdActivity;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003R\u0016\u0010\u000f\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0016\u0010\u0011\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u000e¨\u0006\u0013"}, d2 = {"Lcom/snaptube/premium/activity/CleanAdRedirectActivity;", "Lcom/snaptube/base/BaseCleanActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lo/dd8;", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onPause", "o0", "", "a", "Z", "isShowAd", "b", "isOnPausedCalled", com.snaptube.player_guide.c.a, "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class CleanAdRedirectActivity extends BaseCleanActivity {
    public static final a c = new a(null);
    public boolean a;
    public boolean b;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public final boolean a(Context context, AdsPos adsPos, String str, String str2, String str3, String str4) {
            String str5;
            cr3.f(context, "context");
            cr3.f(str2, "activityClassName");
            cr3.f(str4, "cleanFragmentName");
            Intent intent = new Intent(context, CleanAdRedirectActivity.class);
            intent.putExtra("activity_class_name", str2);
            if (str3 == null) {
                str3 = "";
            }
            intent.putExtra("clean_from", str3);
            intent.putExtra("fragment_name", str4);
            intent.putExtra("entrance", str);
            if (adsPos != null) {
                str5 = adsPos.pos();
            } else {
                str5 = null;
            }
            intent.putExtra(IntentUtil.POS, str5);
            return NavigationManager.q1(context, intent);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public final void o0() {
        String stringExtra = getIntent().getStringExtra("activity_class_name");
        if (stringExtra == null) {
            stringExtra = "";
        }
        String stringExtra2 = getIntent().getStringExtra("clean_from");
        String stringExtra3 = getIntent().getStringExtra("fragment_name");
        Intent className = new Intent().setClassName(this, stringExtra);
        className.putExtra("clean_from", stringExtra2);
        className.putExtra("fragment_name", stringExtra3);
        cr3.e(className, "Intent().setClassName(th… cleanFragmentName)\n    }");
        NavigationManager.q1(this, className);
    }

    @Override // com.snaptube.base.BaseCleanActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String str;
        String str2;
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra(IntentUtil.POS);
        String stringExtra2 = getIntent().getStringExtra("entrance");
        CleanSplashAdActivity.a aVar = CleanSplashAdActivity.r;
        if (stringExtra2 == null) {
            str = "";
        } else {
            str = stringExtra2;
        }
        if (stringExtra == null) {
            str2 = "";
        } else {
            str2 = stringExtra;
        }
        boolean q1 = NavigationManager.q1(this, aVar.a(this, true, str, str2, false));
        this.a = q1;
        if (!q1) {
            finish();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.b = true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.b && this.a) {
            o0();
            finish();
            this.a = false;
            this.b = false;
        }
    }
}
