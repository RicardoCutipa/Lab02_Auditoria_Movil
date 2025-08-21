package com.snaptube.premium.activity;

import android.animation.ValueAnimator;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.snaptube.base.BaseActivity;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.GPInstallTipActivity;
import com.snaptube.premium.app.PhoenixApplication;
import kotlin.Metadata;
import o.cp;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 42\u00020\u00012\u00020\u0002:\u00015B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000e\u0010\rJ\r\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\u0004J\r\u0010\u0010\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0012\u0010\u0004J\u0019\u0010\u0015\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0004R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010$\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010!R\u0016\u0010'\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010/\u001a\u00020,8\u0002X\u0082D¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102¨\u00066"}, d2 = {"Lcom/snaptube/premium/activity/GPInstallTipActivity;", "Lcom/snaptube/base/BaseActivity;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lo/dd8;", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "A0", "C0", "B0", "onResume", "onPause", "Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", "E0", "H0", "", "b", "Ljava/lang/String;", "mDescription", com.snaptube.player_guide.c.a, "mCtaTxt", "Landroid/widget/TextView;", "d", "Landroid/widget/TextView;", "mTipTextView", "e", "mInstallTextView", com.snaptube.player_guide.f.c, "Landroid/view/View;", "mHandImageView", "Landroid/animation/ValueAnimator;", "g", "Landroid/animation/ValueAnimator;", "mHandAnimator", "", com.mbridge.msdk.c.h.a, "J", "CHECK_BACKGROUND_DELAY", "Ljava/lang/Runnable;", "i", "Ljava/lang/Runnable;", "mCheckBackgroundRunnable", "j", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class GPInstallTipActivity extends BaseActivity implements View.OnClickListener {
    public static final a j = new a(null);
    public String b;
    public String c;
    public TextView d;
    public TextView e;
    public View f;
    public ValueAnimator g;
    public final long h = 200;
    public final Runnable i = new Runnable() { // from class: o.dw2
        @Override // java.lang.Runnable
        public final void run() {
            GPInstallTipActivity.D0(GPInstallTipActivity.this);
        }
    };

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static final void D0(GPInstallTipActivity gPInstallTipActivity) {
        cr3.f(gPInstallTipActivity, "this$0");
        if (cp.a.b() > 1) {
            gPInstallTipActivity.finish();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void G0(float r3, float r4, float r5, com.snaptube.premium.activity.GPInstallTipActivity r6, android.animation.ValueAnimator r7) {
        /*
            java.lang.String r0 = "this$0"
            o.cr3.f(r6, r0)
            java.lang.String r0 = "it"
            o.cr3.f(r7, r0)
            float r7 = r7.getAnimatedFraction()
            int r0 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r0 > 0) goto L19
            float r5 = r4 - r5
        L14:
            float r5 = r5 * r7
            float r5 = r5 / r3
            float r4 = r4 - r5
            goto L3f
        L19:
            r0 = 2
            float r0 = (float) r0
            float r0 = r0 * r3
            int r1 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r1 > 0) goto L28
            float r4 = r4 - r5
            float r7 = r7 - r3
        L23:
            float r4 = r4 * r7
            float r4 = r4 / r3
            float r4 = r4 + r5
            goto L3f
        L28:
            r1 = 3
            float r1 = (float) r1
            float r1 = r1 * r3
            int r2 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r2 > 0) goto L34
            float r5 = r4 - r5
            float r7 = r7 - r0
            goto L14
        L34:
            r0 = 4
            float r0 = (float) r0
            float r0 = r0 * r3
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r0 > 0) goto L3f
            float r4 = r4 - r5
            float r7 = r7 - r1
            goto L23
        L3f:
            android.view.View r3 = r6.f
            r5 = 0
            java.lang.String r7 = "mHandImageView"
            if (r3 != 0) goto L4a
            o.cr3.w(r7)
            r3 = r5
        L4a:
            r3.setScaleX(r4)
            android.view.View r3 = r6.f
            if (r3 != 0) goto L55
            o.cr3.w(r7)
            goto L56
        L55:
            r5 = r3
        L56:
            r5.setScaleY(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.activity.GPInstallTipActivity.G0(float, float, float, com.snaptube.premium.activity.GPInstallTipActivity, android.animation.ValueAnimator):void");
    }

    public final void A0(Intent intent) {
        String str;
        String str2;
        TextView textView = null;
        if (intent != null) {
            str = intent.getStringExtra("extra_guide_tip_description");
        } else {
            str = null;
        }
        this.b = str;
        if (intent != null) {
            str2 = intent.getStringExtra("extra_guide_tip_cta");
        } else {
            str2 = null;
        }
        this.c = str2;
        if (TextUtils.isEmpty(this.b) || TextUtils.isEmpty(this.c)) {
            finish();
        }
        TextView textView2 = this.d;
        if (textView2 == null) {
            cr3.w("mTipTextView");
            textView2 = null;
        }
        textView2.setText(this.b);
        TextView textView3 = this.e;
        if (textView3 == null) {
            cr3.w("mInstallTextView");
        } else {
            textView = textView3;
        }
        textView.setText(this.c);
    }

    public final void B0() {
        findViewById(R.id.background_container).setOnClickListener(this);
    }

    public final void C0() {
        setContentView(R.layout.activity_gp_install_tip);
        View findViewById = findViewById(R.id.install_tip);
        cr3.e(findViewById, "findViewById(R.id.install_tip)");
        this.d = (TextView) findViewById;
        View findViewById2 = findViewById(R.id.btn_install);
        cr3.e(findViewById2, "findViewById(R.id.btn_install)");
        this.e = (TextView) findViewById2;
        View findViewById3 = findViewById(R.id.ic_hand);
        cr3.e(findViewById3, "findViewById(R.id.ic_hand)");
        this.f = findViewById3;
    }

    public final void E0() {
        if (this.g == null) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.setRepeatMode(1);
            ofFloat.setRepeatCount(-1);
            ofFloat.setDuration(1400L);
            final float f = (((float) 600) / ((float) 1400)) / 4.0f;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o.cw2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    GPInstallTipActivity.G0(f, r2, r3, this, valueAnimator);
                }
            });
            this.g = ofFloat;
        }
        ValueAnimator valueAnimator = this.g;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }

    public final void H0() {
        ValueAnimator valueAnimator = this.g;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator2 = this.g;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.g = null;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
        Integer num;
        if (view != null) {
            num = Integer.valueOf(view.getId());
        } else {
            num = null;
        }
        if (num != null && num.intValue() == R.id.background_container) {
            finish();
            overridePendingTransition(0, 0);
        }
    }

    @Override // com.snaptube.base.BaseActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        overridePendingTransition(R.anim.anim_fade_in_200, R.anim.anim_fade_out_200);
        super.onCreate(bundle);
        getWindow().setFlags(1024, 1024);
        C0();
        B0();
        A0(getIntent());
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        A0(intent);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        H0();
        PhoenixApplication.L().removeCallbacks(this.i);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        E0();
        PhoenixApplication.L().postDelayed(this.i, this.h);
    }
}
