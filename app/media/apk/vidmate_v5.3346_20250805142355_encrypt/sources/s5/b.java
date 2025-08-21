package s5;

import java.io.Serializable;
import java.io.Writer;
/* compiled from: StringBuilderWriter.java */
/* loaded from: classes.dex */
public final class b extends Writer implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    public final StringBuilder f4421a = new StringBuilder(4);

    @Override // java.io.Writer, java.lang.Appendable
    public final Writer append(char c6) {
        this.f4421a.append(c6);
        return this;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() {
    }

    public final String toString() {
        return this.f4421a.toString();
    }

    @Override // java.io.Writer
    public final void write(String str) {
        if (str != null) {
            this.f4421a.append(str);
        }
    }

    @Override // java.io.Writer, java.lang.Appendable
    public final Appendable append(char c6) {
        this.f4421a.append(c6);
        return this;
    }

    @Override // java.io.Writer
    public final void write(char[] cArr, int i6, int i7) {
        if (cArr != null) {
            this.f4421a.append(cArr, i6, i7);
        }
    }

    @Override // java.io.Writer, java.lang.Appendable
    public final Writer append(CharSequence charSequence) {
        this.f4421a.append(charSequence);
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        this.f4421a.append(charSequence);
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public final Writer append(CharSequence charSequence, int i6, int i7) {
        this.f4421a.append(charSequence, i6, i7);
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i6, int i7) {
        this.f4421a.append(charSequence, i6, i7);
        return this;
    }
}
