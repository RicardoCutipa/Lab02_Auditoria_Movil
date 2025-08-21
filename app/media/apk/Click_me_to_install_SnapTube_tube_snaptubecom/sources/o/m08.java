package o;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.Patterns;
import android.view.View;
import android.widget.TextView;
import com.snaptube.ui.library.R$color;
import java.util.ArrayList;
import java.util.regex.Matcher;
/* loaded from: classes3.dex */
public abstract class m08 {

    /* loaded from: classes3.dex */
    public static final class a extends ClickableSpan {
        public final /* synthetic */ vu2 a;
        public final /* synthetic */ String b;
        public final /* synthetic */ TextView c;

        public a(vu2 vu2Var, String str, TextView textView) {
            this.a = vu2Var;
            this.b = str;
            this.c = textView;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            cr3.f(view, "widget");
            vu2 vu2Var = this.a;
            String str = this.b;
            cr3.e(str, "url");
            vu2Var.invoke(str);
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            cr3.f(textPaint, "ds");
            Context context = this.c.getContext();
            cr3.e(context, "context");
            textPaint.setColor(y41.d(context, R$color.lib_blue60));
            textPaint.setUnderlineText(true);
        }
    }

    public static final void a(TextView textView) {
        cr3.f(textView, "<this>");
        textView.setText("");
    }

    public static final void b(TextView textView, String str, vu2 vu2Var) {
        cr3.f(textView, "<this>");
        cr3.f(str, "textWithUrls");
        cr3.f(vu2Var, "clickHandler");
        SpannableString spannableString = new SpannableString(str);
        Matcher matcher = Patterns.WEB_URL.matcher(spannableString);
        while (matcher.find()) {
            int start = matcher.start();
            int end = matcher.end();
            String group = matcher.group();
            cr3.e(group, "url");
            if (wq7.M(group, "http", false, 2, null) || wq7.M(group, "https", false, 2, null)) {
                spannableString.setSpan(new a(vu2Var, group, textView), start, end, 33);
            }
        }
        textView.setText(spannableString);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public static final void c(TextView textView, int i) {
        cr3.f(textView, "<this>");
        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
        cr3.e(compoundDrawablesRelative, "compoundDrawablesRelative");
        ArrayList arrayList = new ArrayList(compoundDrawablesRelative.length);
        for (Drawable drawable : compoundDrawablesRelative) {
            arrayList.add(zw1.a(textView.getContext(), drawable, i));
        }
        textView.setCompoundDrawablesRelative((Drawable) arrayList.get(0), (Drawable) arrayList.get(1), (Drawable) arrayList.get(2), (Drawable) arrayList.get(3));
    }
}
