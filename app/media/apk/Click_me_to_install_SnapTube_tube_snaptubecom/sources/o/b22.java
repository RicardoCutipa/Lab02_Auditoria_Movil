package o;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;
import androidx.emoji2.text.EmojiCompat;
/* loaded from: classes.dex */
public final class b22 {
    public final b a;

    /* loaded from: classes.dex */
    public static class a extends b {
        public final TextView a;
        public final y12 b;
        public boolean c = true;

        public a(TextView textView) {
            this.a = textView;
            this.b = new y12(textView);
        }

        @Override // o.b22.b
        public InputFilter[] a(InputFilter[] inputFilterArr) {
            if (!this.c) {
                return h(inputFilterArr);
            }
            return f(inputFilterArr);
        }

        @Override // o.b22.b
        public boolean b() {
            return this.c;
        }

        @Override // o.b22.b
        public void c(boolean z) {
            if (z) {
                l();
            }
        }

        @Override // o.b22.b
        public void d(boolean z) {
            this.c = z;
            l();
            k();
        }

        @Override // o.b22.b
        public TransformationMethod e(TransformationMethod transformationMethod) {
            if (this.c) {
                return m(transformationMethod);
            }
            return j(transformationMethod);
        }

        public final InputFilter[] f(InputFilter[] inputFilterArr) {
            int length = inputFilterArr.length;
            for (InputFilter inputFilter : inputFilterArr) {
                if (inputFilter == this.b) {
                    return inputFilterArr;
                }
            }
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length + 1];
            System.arraycopy(inputFilterArr, 0, inputFilterArr2, 0, length);
            inputFilterArr2[length] = this.b;
            return inputFilterArr2;
        }

        public final SparseArray g(InputFilter[] inputFilterArr) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i = 0; i < inputFilterArr.length; i++) {
                InputFilter inputFilter = inputFilterArr[i];
                if (inputFilter instanceof y12) {
                    sparseArray.put(i, inputFilter);
                }
            }
            return sparseArray;
        }

        public final InputFilter[] h(InputFilter[] inputFilterArr) {
            SparseArray g = g(inputFilterArr);
            if (g.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - g.size()];
            int i = 0;
            for (int i2 = 0; i2 < length; i2++) {
                if (g.indexOfKey(i2) < 0) {
                    inputFilterArr2[i] = inputFilterArr[i2];
                    i++;
                }
            }
            return inputFilterArr2;
        }

        public void i(boolean z) {
            this.c = z;
        }

        public final TransformationMethod j(TransformationMethod transformationMethod) {
            if (transformationMethod instanceof d22) {
                return ((d22) transformationMethod).a();
            }
            return transformationMethod;
        }

        public final void k() {
            this.a.setFilters(a(this.a.getFilters()));
        }

        public void l() {
            this.a.setTransformationMethod(e(this.a.getTransformationMethod()));
        }

        public final TransformationMethod m(TransformationMethod transformationMethod) {
            if (transformationMethod instanceof d22) {
                return transformationMethod;
            }
            if (transformationMethod instanceof PasswordTransformationMethod) {
                return transformationMethod;
            }
            return new d22(transformationMethod);
        }
    }

    /* loaded from: classes.dex */
    public static class c extends b {
        public final a a;

        public c(TextView textView) {
            this.a = new a(textView);
        }

        @Override // o.b22.b
        public InputFilter[] a(InputFilter[] inputFilterArr) {
            if (f()) {
                return inputFilterArr;
            }
            return this.a.a(inputFilterArr);
        }

        @Override // o.b22.b
        public boolean b() {
            return this.a.b();
        }

        @Override // o.b22.b
        public void c(boolean z) {
            if (f()) {
                return;
            }
            this.a.c(z);
        }

        @Override // o.b22.b
        public void d(boolean z) {
            if (f()) {
                this.a.i(z);
            } else {
                this.a.d(z);
            }
        }

        @Override // o.b22.b
        public TransformationMethod e(TransformationMethod transformationMethod) {
            if (f()) {
                return transformationMethod;
            }
            return this.a.e(transformationMethod);
        }

        public final boolean f() {
            return !EmojiCompat.h();
        }
    }

    public b22(TextView textView, boolean z) {
        e26.h(textView, "textView cannot be null");
        if (!z) {
            this.a = new c(textView);
        } else {
            this.a = new a(textView);
        }
    }

    public InputFilter[] a(InputFilter[] inputFilterArr) {
        return this.a.a(inputFilterArr);
    }

    public boolean b() {
        return this.a.b();
    }

    public void c(boolean z) {
        this.a.c(z);
    }

    public void d(boolean z) {
        this.a.d(z);
    }

    public TransformationMethod e(TransformationMethod transformationMethod) {
        return this.a.e(transformationMethod);
    }

    /* loaded from: classes.dex */
    public static class b {
        public boolean b() {
            return false;
        }

        public InputFilter[] a(InputFilter[] inputFilterArr) {
            return inputFilterArr;
        }

        public void c(boolean z) {
        }

        public void d(boolean z) {
        }

        public TransformationMethod e(TransformationMethod transformationMethod) {
            return transformationMethod;
        }
    }
}
