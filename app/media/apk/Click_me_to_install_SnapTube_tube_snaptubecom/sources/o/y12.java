package o;

import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.text.Spanned;
import android.widget.TextView;
import androidx.emoji2.text.EmojiCompat;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
/* loaded from: classes.dex */
public final class y12 implements InputFilter {
    public final TextView a;
    public EmojiCompat.e b;

    /* loaded from: classes.dex */
    public static class a extends EmojiCompat.e {
        public final Reference a;
        public final Reference b;

        public a(TextView textView, y12 y12Var) {
            this.a = new WeakReference(textView);
            this.b = new WeakReference(y12Var);
        }

        @Override // androidx.emoji2.text.EmojiCompat.e
        public void b() {
            CharSequence text;
            CharSequence o2;
            super.b();
            TextView textView = (TextView) this.a.get();
            if (!c(textView, (InputFilter) this.b.get()) || !textView.isAttachedToWindow() || text == (o2 = EmojiCompat.b().o((text = textView.getText())))) {
                return;
            }
            int selectionStart = Selection.getSelectionStart(o2);
            int selectionEnd = Selection.getSelectionEnd(o2);
            textView.setText(o2);
            if (o2 instanceof Spannable) {
                y12.b((Spannable) o2, selectionStart, selectionEnd);
            }
        }

        public final boolean c(TextView textView, InputFilter inputFilter) {
            InputFilter[] filters;
            if (inputFilter == null || textView == null || (filters = textView.getFilters()) == null) {
                return false;
            }
            for (InputFilter inputFilter2 : filters) {
                if (inputFilter2 == inputFilter) {
                    return true;
                }
            }
            return false;
        }
    }

    public y12(TextView textView) {
        this.a = textView;
    }

    public static void b(Spannable spannable, int i, int i2) {
        if (i >= 0 && i2 >= 0) {
            Selection.setSelection(spannable, i, i2);
        } else if (i >= 0) {
            Selection.setSelection(spannable, i);
        } else if (i2 >= 0) {
            Selection.setSelection(spannable, i2);
        }
    }

    public final EmojiCompat.e a() {
        if (this.b == null) {
            this.b = new a(this.a, this);
        }
        return this.b;
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        if (this.a.isInEditMode()) {
            return charSequence;
        }
        int d = EmojiCompat.b().d();
        if (d != 0) {
            if (d != 1) {
                if (d != 3) {
                    return charSequence;
                }
            } else if ((i4 != 0 || i3 != 0 || spanned.length() != 0 || charSequence != this.a.getText()) && charSequence != null) {
                if (i != 0 || i2 != charSequence.length()) {
                    charSequence = charSequence.subSequence(i, i2);
                }
                return EmojiCompat.b().p(charSequence, 0, charSequence.length());
            } else {
                return charSequence;
            }
        }
        EmojiCompat.b().s(a());
        return charSequence;
    }
}
