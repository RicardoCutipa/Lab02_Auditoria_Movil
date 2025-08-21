package o;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.dayuwuxian.safebox.R$id;
/* loaded from: classes2.dex */
public final class ds2 implements es8 {
    public final ConstraintLayout a;
    public final TextView b;
    public final View c;
    public final TextView d;
    public final Toolbar e;
    public final TextView f;
    public final View g;
    public final TextView h;
    public final View i;
    public final TextView j;
    public final SwitchCompat k;
    public final TextView l;

    public ds2(ConstraintLayout constraintLayout, TextView textView, View view, TextView textView2, Toolbar toolbar, TextView textView3, View view2, TextView textView4, View view3, TextView textView5, SwitchCompat switchCompat, TextView textView6) {
        this.a = constraintLayout;
        this.b = textView;
        this.c = view;
        this.d = textView2;
        this.e = toolbar;
        this.f = textView3;
        this.g = view2;
        this.h = textView4;
        this.i = view3;
        this.j = textView5;
        this.k = switchCompat;
        this.l = textView6;
    }

    public static ds2 a(View view) {
        View a;
        View a2;
        View a3;
        int i = R$id.change_passed;
        TextView textView = (TextView) fs8.a(view, i);
        if (textView != null && (a = fs8.a(view, (i = R$id.change_passed_click))) != null) {
            i = R$id.change_passed_hint;
            TextView textView2 = (TextView) fs8.a(view, i);
            if (textView2 != null) {
                i = R$id.safe_box_tool_bar;
                Toolbar toolbar = (Toolbar) fs8.a(view, i);
                if (toolbar != null) {
                    i = R$id.security_email;
                    TextView textView3 = (TextView) fs8.a(view, i);
                    if (textView3 != null && (a2 = fs8.a(view, (i = R$id.security_email_click))) != null) {
                        i = R$id.security_email_hint;
                        TextView textView4 = (TextView) fs8.a(view, i);
                        if (textView4 != null && (a3 = fs8.a(view, (i = R$id.set_passed_click))) != null) {
                            i = R$id.set_passed_hint;
                            TextView textView5 = (TextView) fs8.a(view, i);
                            if (textView5 != null) {
                                i = R$id.set_passed_switch;
                                SwitchCompat switchCompat = (SwitchCompat) fs8.a(view, i);
                                if (switchCompat != null) {
                                    i = R$id.set_passed_title;
                                    TextView textView6 = (TextView) fs8.a(view, i);
                                    if (textView6 != null) {
                                        return new ds2((ConstraintLayout) view, textView, a, textView2, toolbar, textView3, a2, textView4, a3, textView5, switchCompat, textView6);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
