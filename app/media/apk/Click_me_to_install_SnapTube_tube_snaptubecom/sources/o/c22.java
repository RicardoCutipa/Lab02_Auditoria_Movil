package o;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.emoji2.text.EmojiCompat;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
/* loaded from: classes.dex */
public final class c22 implements TextWatcher {
    public final EditText a;
    public final boolean b;
    public EmojiCompat.e c;
    public int d = Integer.MAX_VALUE;
    public int e = 0;
    public boolean f = true;

    /* loaded from: classes.dex */
    public static class a extends EmojiCompat.e {
        public final Reference a;

        public a(EditText editText) {
            this.a = new WeakReference(editText);
        }

        @Override // androidx.emoji2.text.EmojiCompat.e
        public void b() {
            super.b();
            c22.b((EditText) this.a.get(), 1);
        }
    }

    public c22(EditText editText, boolean z) {
        this.a = editText;
        this.b = z;
    }

    public static void b(EditText editText, int i) {
        if (i == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            EmojiCompat.b().o(editableText);
            y12.b(editableText, selectionStart, selectionEnd);
        }
    }

    public final EmojiCompat.e a() {
        if (this.c == null) {
            this.c = new a(this.a);
        }
        return this.c;
    }

    public void c(boolean z) {
        if (this.f != z) {
            if (this.c != null) {
                EmojiCompat.b().t(this.c);
            }
            this.f = z;
            if (z) {
                b(this.a, EmojiCompat.b().d());
            }
        }
    }

    public final boolean d() {
        if (this.f && (this.b || EmojiCompat.h())) {
            return false;
        }
        return true;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (!this.a.isInEditMode() && !d() && i2 <= i3 && (charSequence instanceof Spannable)) {
            int d = EmojiCompat.b().d();
            if (d != 0) {
                if (d != 1) {
                    if (d != 3) {
                        return;
                    }
                } else {
                    EmojiCompat.b().r((Spannable) charSequence, i, i + i3, this.d, this.e);
                    return;
                }
            }
            EmojiCompat.b().s(a());
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
