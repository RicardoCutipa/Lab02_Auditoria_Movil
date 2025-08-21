package com.snaptube.premium.views;

import android.content.Context;
import android.text.Editable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.TextView;
import androidx.appcompat.widget.DyAppCompatEditText;
/* loaded from: classes4.dex */
public class SpanEditText extends DyAppCompatEditText {

    /* loaded from: classes4.dex */
    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            b[] spDatas;
            if (i2 == 1 && i3 == 0) {
                for (b bVar : SpanEditText.this.getSpDatas()) {
                    if (i < bVar.e && i >= bVar.d) {
                        Editable editableText = SpanEditText.this.getEditableText();
                        editableText.removeSpan(bVar);
                        if (bVar.c != null) {
                            editableText.removeSpan(bVar.c);
                        }
                    }
                }
            }
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* loaded from: classes4.dex */
    public class b {
        public CharSequence a;
        public Object b;
        public Object c;
        public int d;
        public int e;

        public b() {
        }

        public final void j(Object obj) {
            this.b = obj;
        }

        public final void k(Object obj) {
            this.c = obj;
        }

        public final void l(int i) {
            this.e = i;
        }

        public final void m(CharSequence charSequence) {
            this.a = charSequence;
        }

        public final void n(int i) {
            this.d = i;
        }

        public String toString() {
            return "SpData{showContent='" + ((Object) this.a) + "', customData=" + this.b + ", start=" + this.d + ", end=" + this.e + '}';
        }
    }

    /* loaded from: classes4.dex */
    public class c extends InputConnectionWrapper {
        public c(InputConnection inputConnection, boolean z) {
            super(inputConnection, z);
        }

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean deleteSurroundingText(int i, int i2) {
            boolean z;
            if (i == 1 && i2 == 0) {
                z = SpanEditText.this.m();
            } else {
                z = false;
            }
            if (!z && !super.deleteSurroundingText(i, i2)) {
                return false;
            }
            return true;
        }

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean sendKeyEvent(KeyEvent keyEvent) {
            boolean z;
            if (keyEvent.getKeyCode() == 67 && keyEvent.getAction() == 0) {
                z = SpanEditText.this.m();
            } else {
                z = false;
            }
            if (keyEvent.getKeyCode() == 22 && keyEvent.getAction() == 0) {
                z = SpanEditText.this.n();
            }
            if (!z && !super.sendKeyEvent(keyEvent)) {
                return false;
            }
            return true;
        }
    }

    public SpanEditText(Context context) {
        super(context);
        j();
    }

    private void j() {
        addTextChangedListener(new a());
    }

    public final boolean g(int i, int i2, int i3, int i4, boolean z) {
        boolean z2 = false;
        if (i == i2) {
            if (i3 != -1 && i3 < i && i < i4) {
                if (z) {
                    setSelection(i4);
                    return true;
                }
                setSelection(i3);
                return true;
            }
            return false;
        }
        if (i3 != -1 && i3 < i && i < i4) {
            if (z) {
                setSelection(i4, i2);
            } else {
                setSelection(i3, i2);
            }
            z2 = true;
        }
        if (i4 != -1 && i3 < i2 && i2 < i4) {
            setSelection(i, i4);
            return true;
        }
        return z2;
    }

    public String getInputText() {
        return getText().toString();
    }

    public String getRealText() {
        return h(getText());
    }

    public b[] getSpDatas() {
        Editable text = getText();
        b[] bVarArr = (b[]) text.getSpans(0, getText().length(), b.class);
        if (bVarArr != null && bVarArr.length > 0) {
            for (b bVar : bVarArr) {
                int spanStart = text.getSpanStart(bVar);
                bVar.l(text.getSpanEnd(bVar));
                bVar.n(spanStart);
            }
            o(bVarArr, 0, bVarArr.length - 1);
            return bVarArr;
        }
        return new b[0];
    }

    public String h(Editable editable) {
        b[] spDatas;
        if (editable == null) {
            return "";
        }
        String obj = editable.toString();
        for (b bVar : getSpDatas()) {
            if (bVar != null && !TextUtils.isEmpty(bVar.a)) {
                obj = obj.replace(bVar.a, "");
            }
        }
        return obj.trim().toString();
    }

    public final int i(int i) {
        int i2 = 0;
        if (i < 0) {
            i = 0;
        }
        try {
            i2 = getText().length();
        } catch (Exception unused) {
        }
        if (i > i2) {
            return i2;
        }
        return i;
    }

    public void k(CharSequence charSequence, boolean z, Object obj, Object obj2) {
        l(charSequence, true, z, obj, obj2);
    }

    public void l(CharSequence charSequence, boolean z, boolean z2, Object obj, Object obj2) {
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        int selectionStart = getSelectionStart();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(getText());
        SpannableString spannableString = new SpannableString(charSequence);
        if (z) {
            b bVar = new b();
            bVar.m(charSequence);
            bVar.j(obj);
            spannableString.setSpan(bVar, 0, spannableString.length(), 33);
            if (obj2 != null) {
                bVar.k(obj2);
            }
        }
        if (obj2 != null) {
            spannableString.setSpan(obj2, 0, spannableString.length(), 33);
        }
        if (z2) {
            spannableStringBuilder.delete(selectionStart - 1, selectionStart);
            selectionStart--;
        }
        spannableStringBuilder.insert(selectionStart, (CharSequence) spannableString);
        spannableStringBuilder.insert(spannableStringBuilder.length(), new SpannableString(" "));
        setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        setSelection(spannableStringBuilder.length());
    }

    public final boolean m() {
        b[] spDatas;
        int selectionStart = getSelectionStart();
        if (getSelectionEnd() != selectionStart) {
            return false;
        }
        for (b bVar : getSpDatas()) {
            if (selectionStart == bVar.e) {
                getText().delete(bVar.d, bVar.e);
                return true;
            }
        }
        return false;
    }

    public final boolean n() {
        b[] spDatas;
        int selectionStart = getSelectionStart();
        if (getSelectionEnd() != selectionStart) {
            return false;
        }
        for (b bVar : getSpDatas()) {
            if (selectionStart == bVar.d) {
                setSelection(bVar.e, bVar.e);
                return true;
            }
        }
        return false;
    }

    public final void o(b[] bVarArr, int i, int i2) {
        if (i >= i2) {
            return;
        }
        b bVar = bVarArr[i];
        int i3 = bVar.d;
        int i4 = i;
        int i5 = i2;
        while (i4 < i5) {
            while (i4 < i5 && i3 <= bVarArr[i5].d) {
                i5--;
            }
            bVarArr[i4] = bVarArr[i5];
            while (i4 < i5 && i3 >= bVarArr[i4].d) {
                i4++;
            }
            bVarArr[i5] = bVarArr[i4];
        }
        bVarArr[i4] = bVar;
        o(bVarArr, i, i4 - 1);
        o(bVarArr, i4 + 1, i2);
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return new c(super.onCreateInputConnection(editorInfo), true);
    }

    @Override // android.widget.TextView
    public void onSelectionChanged(int i, int i2) {
        b[] spDatas;
        super.onSelectionChanged(i, i2);
        for (b bVar : getSpDatas()) {
            if (g(i, i2, bVar.d, bVar.e, false)) {
                return;
            }
        }
    }

    @Override // android.widget.EditText
    public void setSelection(int i) {
        super.setSelection(i(i));
    }

    @Override // android.widget.EditText
    public void setSelection(int i, int i2) {
        super.setSelection(i(i), i(i2));
    }

    public SpanEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        j();
    }

    public SpanEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        j();
    }
}
