package o;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatCheckedTextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatMultiAutoCompleteTextView;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
/* loaded from: classes2.dex */
public final class nz3 implements LayoutInflater.Factory2 {
    public final AppCompatDelegate a;
    public final ub3 b;

    public nz3(AppCompatDelegate appCompatDelegate, ub3 ub3Var) {
        cr3.f(appCompatDelegate, "appCompatDelegate");
        this.a = appCompatDelegate;
        this.b = ub3Var;
    }

    public final View a(TextView textView, AttributeSet attributeSet) {
        return c(textView, attributeSet);
    }

    public final View b(String str, Context context, AttributeSet attributeSet, View view) {
        switch (str.hashCode()) {
            case -1891153076:
                if (str.equals("androidx.appcompat.widget.AppCompatCheckBox")) {
                    return c(new AppCompatCheckBox(context, attributeSet), attributeSet);
                }
                return view;
            case -1825981952:
                if (str.equals("androidx.appcompat.widget.AppCompatEditText")) {
                    return c(new AppCompatEditText(context, attributeSet), attributeSet);
                }
                return view;
            case -1447360857:
                if (str.equals("com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton")) {
                    return c(new ExtendedFloatingActionButton(context, attributeSet), attributeSet);
                }
                return view;
            case -278050192:
                if (str.equals("androidx.appcompat.widget.AppCompatCheckedTextView")) {
                    return c(new AppCompatCheckedTextView(context, attributeSet), attributeSet);
                }
                return view;
            case -136626917:
                if (str.equals("androidx.appcompat.widget.AppCompatTextView")) {
                    return c(new AppCompatTextView(context, attributeSet), attributeSet);
                }
                return view;
            case 171496577:
                if (str.equals("androidx.appcompat.widget.Toolbar")) {
                    return c(new Toolbar(context, attributeSet), attributeSet);
                }
                return view;
            case 870828740:
                if (str.equals("androidx.appcompat.widget.AppCompatRadioButton")) {
                    return c(new AppCompatRadioButton(context, attributeSet), attributeSet);
                }
                return view;
            case 1047754730:
                if (str.equals("androidx.appcompat.widget.AppCompatMultiAutoCompleteTextView")) {
                    return c(new AppCompatMultiAutoCompleteTextView(context, attributeSet), attributeSet);
                }
                return view;
            case 1152820507:
                if (str.equals("androidx.appcompat.widget.AppCompatButton")) {
                    return c(new AppCompatButton(context, attributeSet), attributeSet);
                }
                return view;
            case 1206532035:
                if (str.equals("androidx.appcompat.widget.AppCompatAutoCompleteTextView")) {
                    return c(new AppCompatAutoCompleteTextView(context, attributeSet), attributeSet);
                }
                return view;
            default:
                return view;
        }
    }

    public final View c(View view, AttributeSet attributeSet) {
        hv hvVar = new hv(view, attributeSet);
        if (view instanceof TextView) {
            hvVar.a();
        } else if (view instanceof Toolbar) {
            hvVar.b();
        }
        return view;
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        cr3.f(str, "name");
        cr3.f(context, "context");
        cr3.f(attributeSet, "attrs");
        try {
            View j = this.a.j(view, str, context, attributeSet);
            return j instanceof TextView ? a((TextView) j, attributeSet) : b(str, context, attributeSet, j);
        } catch (Throwable th) {
            ub3 ub3Var = this.b;
            if (ub3Var == null) {
                return null;
            }
            ub3Var.onCreateViewError(th);
            return null;
        }
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        cr3.f(str, "name");
        cr3.f(context, "context");
        cr3.f(attributeSet, "attrs");
        return onCreateView(null, str, context, attributeSet);
    }
}
