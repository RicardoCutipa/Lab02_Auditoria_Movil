package com.snaptube.premium.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.snaptube.premium.R;
import com.snaptube.util.ViewExtKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import o.cr3;
import o.nf1;
import o.r26;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0012\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/snaptube/premium/views/SettingSummaryIconPreference;", "Lcom/snaptube/premium/views/SettingCompatSvgPreference;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lo/r26;", "holder", "Lo/dd8;", "P", "(Lo/r26;)V", "", "text", RemoteConfigConstants$ResponseFieldKey.STATE, "E0", "(Ljava/lang/String;I)V", "resId", "D0", "(I)V", "N", "Ljava/lang/String;", "junkInfo", "O", "I", "highLightIcon", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class SettingSummaryIconPreference extends SettingCompatSvgPreference {
    public String N;
    public int O;
    public int P;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SettingSummaryIconPreference(@NotNull Context context) {
        this(context, null, 0, 0, 14, null);
        cr3.f(context, "context");
    }

    public final void D0(int i) {
        this.O = i;
    }

    public final void E0(String str, int i) {
        cr3.f(str, "text");
        this.N = str;
        this.P = i;
        J();
    }

    @Override // com.snaptube.premium.views.SettingCompatSvgPreference, com.snaptube.premium.views.CompatSvgPreference, androidx.preference.Preference
    public void P(r26 r26Var) {
        cr3.f(r26Var, "holder");
        super.P(r26Var);
        View O = r26Var.O(R.id.container_summary);
        View O2 = r26Var.O(R.id.right_arrow);
        View O3 = r26Var.O(R.id.tv_summary);
        View O4 = r26Var.O(R.id.iv_highlight);
        int i = this.P;
        if (i != 1 && i != 2) {
            if (i != 3) {
                if (i == 4) {
                    if ((O4 instanceof ImageView) && this.O != 0) {
                        ViewExtKt.g(O4, true);
                        ((ImageView) O4).setImageResource(this.O);
                    } else {
                        cr3.e(O4, "summaryIcon");
                        ViewExtKt.g(O4, false);
                    }
                    cr3.e(O, "summaryContainer");
                    ViewExtKt.g(O, true);
                    cr3.e(O2, "rightArrow");
                    ViewExtKt.g(O2, false);
                    cr3.e(O3, "tv");
                    ViewExtKt.g(O3, false);
                    return;
                }
                return;
            }
            cr3.e(O, "summaryContainer");
            ViewExtKt.g(O, false);
            cr3.e(O2, "rightArrow");
            ViewExtKt.g(O2, true);
            if (O3 instanceof TextView) {
                ((TextView) O3).setText(this.N);
            }
            cr3.e(O3, "tv");
            ViewExtKt.g(O3, true);
            return;
        }
        cr3.e(O, "summaryContainer");
        ViewExtKt.g(O, false);
        cr3.e(O3, "tv");
        ViewExtKt.g(O3, false);
        cr3.e(O2, "rightArrow");
        ViewExtKt.g(O2, true);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SettingSummaryIconPreference(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        cr3.f(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SettingSummaryIconPreference(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        cr3.f(context, "context");
    }

    public /* synthetic */ SettingSummaryIconPreference(Context context, AttributeSet attributeSet, int i, int i2, int i3, nf1 nf1Var) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SettingSummaryIconPreference(@NotNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        cr3.f(context, "context");
        this.N = "";
        this.P = 2;
    }
}
