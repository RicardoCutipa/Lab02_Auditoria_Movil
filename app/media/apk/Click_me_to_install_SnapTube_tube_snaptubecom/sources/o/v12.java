package o;

import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
/* loaded from: classes.dex */
public final class v12 {
    public final b a;
    public int b = Integer.MAX_VALUE;
    public int c = 0;

    /* loaded from: classes.dex */
    public static class a extends b {
        public final EditText a;
        public final c22 b;

        public a(EditText editText, boolean z) {
            this.a = editText;
            c22 c22Var = new c22(editText, z);
            this.b = c22Var;
            editText.addTextChangedListener(c22Var);
            editText.setEditableFactory(w12.getInstance());
        }

        @Override // o.v12.b
        public KeyListener a(KeyListener keyListener) {
            if (keyListener instanceof z12) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            if (keyListener instanceof NumberKeyListener) {
                return keyListener;
            }
            return new z12(keyListener);
        }

        @Override // o.v12.b
        public InputConnection b(InputConnection inputConnection, EditorInfo editorInfo) {
            if (inputConnection instanceof x12) {
                return inputConnection;
            }
            return new x12(this.a, inputConnection, editorInfo);
        }

        @Override // o.v12.b
        public void c(boolean z) {
            this.b.c(z);
        }
    }

    public v12(EditText editText, boolean z) {
        e26.h(editText, "editText cannot be null");
        this.a = new a(editText, z);
    }

    public KeyListener a(KeyListener keyListener) {
        return this.a.a(keyListener);
    }

    public InputConnection b(InputConnection inputConnection, EditorInfo editorInfo) {
        if (inputConnection == null) {
            return null;
        }
        return this.a.b(inputConnection, editorInfo);
    }

    public void c(boolean z) {
        this.a.c(z);
    }

    /* loaded from: classes.dex */
    public static class b {
        public KeyListener a(KeyListener keyListener) {
            return keyListener;
        }

        public void c(boolean z) {
        }

        public InputConnection b(InputConnection inputConnection, EditorInfo editorInfo) {
            return inputConnection;
        }
    }
}
