package o;

import java.io.BufferedReader;
import java.util.Iterator;
import java.util.NoSuchElementException;
/* loaded from: classes5.dex */
public final class d34 implements d37 {
    public final BufferedReader a;

    /* loaded from: classes5.dex */
    public static final class a implements Iterator, ix3 {
        public String a;
        public boolean b;

        public a() {
        }

        @Override // java.util.Iterator
        /* renamed from: a */
        public String next() {
            if (hasNext()) {
                String str = this.a;
                this.a = null;
                cr3.c(str);
                return str;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.a == null && !this.b) {
                String readLine = d34.this.a.readLine();
                this.a = readLine;
                if (readLine == null) {
                    this.b = true;
                }
            }
            if (this.a != null) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public d34(BufferedReader bufferedReader) {
        cr3.f(bufferedReader, "reader");
        this.a = bufferedReader;
    }

    @Override // o.d37
    public Iterator iterator() {
        return new a();
    }
}
