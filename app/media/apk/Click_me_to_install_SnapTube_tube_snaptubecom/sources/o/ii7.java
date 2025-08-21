package o;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.StyleSpan;
/* loaded from: classes3.dex */
public abstract class ii7 {
    public static final SpannableString a(SpannableString spannableString) {
        cr3.f(spannableString, "<this>");
        spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
        return spannableString;
    }

    public static final void b(SpannableStringBuilder spannableStringBuilder) {
        cr3.f(spannableStringBuilder, "<this>");
        spannableStringBuilder.setSpan(new StyleSpan(1), 0, spannableStringBuilder.length(), 33);
    }

    public static final SpannableString c(SpannableString spannableString, int i, int i2) {
        cr3.f(spannableString, "<this>");
        spannableString.setSpan(new AbsoluteSizeSpan(i), i2, spannableString.length(), 33);
        return spannableString;
    }
}
