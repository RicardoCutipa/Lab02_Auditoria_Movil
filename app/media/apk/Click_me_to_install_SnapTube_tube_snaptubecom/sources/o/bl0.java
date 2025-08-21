package o;

import java.util.NoSuchElementException;
/* loaded from: classes5.dex */
public final class bl0 extends yk0 {
    public final int a;
    public final int b;
    public boolean c;
    public int d;

    public bl0(char c, char c2, int i) {
        this.a = i;
        this.b = c2;
        boolean z = false;
        if (i <= 0 ? cr3.h(c, c2) >= 0 : cr3.h(c, c2) <= 0) {
            z = true;
        }
        this.c = z;
        this.d = z ? c : c2;
    }

    @Override // o.yk0
    public char a() {
        int i = this.d;
        if (i == this.b) {
            if (this.c) {
                this.c = false;
            } else {
                throw new NoSuchElementException();
            }
        } else {
            this.d = this.a + i;
        }
        return (char) i;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.c;
    }
}
