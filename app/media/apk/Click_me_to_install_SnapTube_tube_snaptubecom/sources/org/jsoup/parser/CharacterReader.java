package org.jsoup.parser;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Locale;
import org.jsoup.UncheckedIOException;
import org.jsoup.helper.Validate;
/* loaded from: classes5.dex */
public final class CharacterReader {
    public char[] a;
    public Reader b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public String[] h;
    public ArrayList i;
    public int j;
    public boolean k;
    public String l;
    public int m;

    public CharacterReader(Reader reader, int i) {
        this.g = -1;
        this.h = new String[512];
        this.i = null;
        this.j = 1;
        Validate.notNull(reader);
        Validate.isTrue(reader.markSupported());
        this.b = reader;
        this.a = new char[Math.min(i, 32768)];
        a();
    }

    public static boolean G(char[] cArr, int i, int i2, String str) {
        if (i2 != str.length()) {
            return false;
        }
        int i3 = 0;
        while (true) {
            int i4 = i2 - 1;
            if (i2 != 0) {
                int i5 = i + 1;
                int i6 = i3 + 1;
                if (cArr[i] != str.charAt(i3)) {
                    return false;
                }
                i = i5;
                i2 = i4;
                i3 = i6;
            } else {
                return true;
            }
        }
    }

    public static String b(char[] cArr, String[] strArr, int i, int i2) {
        if (i2 > 12) {
            return new String(cArr, i, i2);
        }
        if (i2 < 1) {
            return "";
        }
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            i3 = (i3 * 31) + cArr[i + i4];
        }
        int i5 = i3 & 511;
        String str = strArr[i5];
        if (str != null && G(cArr, i, i2, str)) {
            return str;
        }
        String str2 = new String(cArr, i, i2);
        strArr[i5] = str2;
        return str2;
    }

    public boolean A() {
        if (isEmpty()) {
            return false;
        }
        char c = this.a[this.e];
        if ((c < 'A' || c > 'Z') && (c < 'a' || c > 'z')) {
            return false;
        }
        return true;
    }

    public boolean B() {
        char c;
        if (isEmpty() || (c = this.a[this.e]) < '0' || c > '9') {
            return false;
        }
        return true;
    }

    public boolean C(String str) {
        a();
        int length = str.length();
        if (length > this.c - this.e) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            if (Character.toUpperCase(str.charAt(i)) != Character.toUpperCase(this.a[this.e + i])) {
                return false;
            }
        }
        return true;
    }

    public boolean D() {
        if (isEmpty()) {
            return false;
        }
        char c = this.a[this.e];
        if ((c < 'A' || c > 'Z') && ((c < 'a' || c > 'z') && !Character.isLetter(c))) {
            return false;
        }
        return true;
    }

    public int E(char c) {
        a();
        for (int i = this.e; i < this.c; i++) {
            if (c == this.a[i]) {
                return i - this.e;
            }
        }
        return -1;
    }

    public int F(CharSequence charSequence) {
        a();
        char charAt = charSequence.charAt(0);
        int i = this.e;
        while (i < this.c) {
            if (charAt != this.a[i]) {
                do {
                    i++;
                    if (i >= this.c) {
                        break;
                    }
                } while (charAt != this.a[i]);
            }
            int i2 = i + 1;
            int length = (charSequence.length() + i2) - 1;
            int i3 = this.c;
            if (i < i3 && length <= i3) {
                int i4 = i2;
                for (int i5 = 1; i4 < length && charSequence.charAt(i5) == this.a[i4]; i5++) {
                    i4++;
                }
                if (i4 == length) {
                    return i - this.e;
                }
            }
            i = i2;
        }
        return -1;
    }

    public void H() {
        int i = this.g;
        if (i != -1) {
            this.e = i;
            K();
            return;
        }
        throw new UncheckedIOException(new IOException("Mark invalid"));
    }

    public final void I() {
        int i;
        ArrayList arrayList;
        if (!isTrackNewlines()) {
            return;
        }
        this.j += this.i.size();
        if (this.i.size() > 0) {
            i = ((Integer) this.i.get(arrayList.size() - 1)).intValue();
        } else {
            i = -1;
        }
        this.i.clear();
        if (i != -1) {
            this.i.add(Integer.valueOf(i));
            this.j--;
        }
        for (int i2 = this.e; i2 < this.c; i2++) {
            if (this.a[i2] == '\n') {
                this.i.add(Integer.valueOf(this.f + 1 + i2));
            }
        }
    }

    public void J() {
        int i = this.e;
        if (i >= 1) {
            this.e = i - 1;
            return;
        }
        throw new UncheckedIOException(new IOException("WTF: No buffer left to unconsume."));
    }

    public void K() {
        this.g = -1;
    }

    public final void a() {
        int i;
        int i2;
        boolean z;
        if (!this.k && (i = this.e) >= this.d) {
            int i3 = this.g;
            if (i3 != -1) {
                i2 = i - i3;
                i = i3;
            } else {
                i2 = 0;
            }
            try {
                long j = i;
                long skip = this.b.skip(j);
                this.b.mark(32768);
                int i4 = 0;
                while (true) {
                    z = true;
                    if (i4 > 1024) {
                        break;
                    }
                    Reader reader = this.b;
                    char[] cArr = this.a;
                    int read = reader.read(cArr, i4, cArr.length - i4);
                    if (read == -1) {
                        this.k = true;
                    }
                    if (read <= 0) {
                        break;
                    }
                    i4 += read;
                }
                this.b.reset();
                if (i4 > 0) {
                    if (skip != j) {
                        z = false;
                    }
                    Validate.isTrue(z);
                    this.c = i4;
                    this.f += i;
                    this.e = i2;
                    if (this.g != -1) {
                        this.g = 0;
                    }
                    this.d = Math.min(i4, 24576);
                }
                I();
                this.l = null;
            } catch (IOException e) {
                throw new UncheckedIOException(e);
            }
        }
    }

    public void advance() {
        this.e++;
    }

    public int c() {
        int pos;
        if (!isTrackNewlines()) {
            pos = pos();
        } else {
            int s = s();
            if (s == -1) {
                pos = pos();
            } else {
                if (s < 0) {
                    s = Math.abs(s) - 2;
                }
                return (pos() - ((Integer) this.i.get(s)).intValue()) + 1;
            }
        }
        return pos + 1;
    }

    public void close() {
        Reader reader = this.b;
        if (reader == null) {
            return;
        }
        try {
            reader.close();
        } catch (IOException unused) {
        } catch (Throwable th) {
            this.b = null;
            this.a = null;
            this.h = null;
            throw th;
        }
        this.b = null;
        this.a = null;
        this.h = null;
    }

    public String consumeTo(char c) {
        int E = E(c);
        if (E != -1) {
            String b = b(this.a, this.h, this.e, E);
            this.e += E;
            return b;
        }
        return o();
    }

    public String consumeToAny(char... cArr) {
        a();
        int i = this.e;
        int i2 = this.c;
        char[] cArr2 = this.a;
        int i3 = i;
        loop0: while (i3 < i2) {
            for (char c : cArr) {
                if (cArr2[i3] == c) {
                    break loop0;
                }
            }
            i3++;
        }
        this.e = i3;
        if (i3 > i) {
            return b(this.a, this.h, i, i3 - i);
        }
        return "";
    }

    public char current() {
        a();
        if (r()) {
            return (char) 65535;
        }
        return this.a[this.e];
    }

    public char d() {
        char c;
        a();
        if (r()) {
            c = 65535;
        } else {
            c = this.a[this.e];
        }
        this.e++;
        return c;
    }

    public String e(boolean z) {
        int i = this.e;
        int i2 = this.c;
        char[] cArr = this.a;
        int i3 = i;
        while (i3 < i2) {
            char c = cArr[i3];
            if (c == 0) {
                break;
            }
            if (c != '\"') {
                if (c == '&') {
                    break;
                } else if (c == '\'') {
                    if (z) {
                        break;
                    }
                } else {
                    continue;
                    i3++;
                }
            }
            if (!z) {
                break;
            }
            i3++;
        }
        this.e = i3;
        if (i3 > i) {
            return b(this.a, this.h, i, i3 - i);
        }
        return "";
    }

    public String f() {
        int i = this.e;
        int i2 = this.c;
        char[] cArr = this.a;
        int i3 = i;
        while (i3 < i2) {
            char c = cArr[i3];
            if (c == 0 || c == '&' || c == '<') {
                break;
            }
            i3++;
        }
        this.e = i3;
        if (i3 > i) {
            return b(this.a, this.h, i, i3 - i);
        }
        return "";
    }

    public String g() {
        int i;
        char c;
        a();
        int i2 = this.e;
        while (true) {
            i = this.e;
            if (i >= this.c || (c = this.a[i]) < '0' || c > '9') {
                break;
            }
            this.e = i + 1;
        }
        return b(this.a, this.h, i2, i - i2);
    }

    public String h() {
        int i;
        char c;
        a();
        int i2 = this.e;
        while (true) {
            i = this.e;
            if (i >= this.c || (((c = this.a[i]) < '0' || c > '9') && ((c < 'A' || c > 'F') && (c < 'a' || c > 'f')))) {
                break;
            }
            this.e = i + 1;
        }
        return b(this.a, this.h, i2, i - i2);
    }

    public String i() {
        char c;
        a();
        int i = this.e;
        while (true) {
            int i2 = this.e;
            if (i2 >= this.c || (((c = this.a[i2]) < 'A' || c > 'Z') && ((c < 'a' || c > 'z') && !Character.isLetter(c)))) {
                break;
            }
            this.e++;
        }
        return b(this.a, this.h, i, this.e - i);
    }

    public boolean isEmpty() {
        a();
        if (this.e >= this.c) {
            return true;
        }
        return false;
    }

    public boolean isTrackNewlines() {
        if (this.i != null) {
            return true;
        }
        return false;
    }

    public String j() {
        char c;
        a();
        int i = this.e;
        while (true) {
            int i2 = this.e;
            if (i2 >= this.c || (((c = this.a[i2]) < 'A' || c > 'Z') && ((c < 'a' || c > 'z') && !Character.isLetter(c)))) {
                break;
            }
            this.e++;
        }
        while (!r()) {
            char[] cArr = this.a;
            int i3 = this.e;
            char c2 = cArr[i3];
            if (c2 < '0' || c2 > '9') {
                break;
            }
            this.e = i3 + 1;
        }
        return b(this.a, this.h, i, this.e - i);
    }

    public String k() {
        int i = this.e;
        int i2 = this.c;
        char[] cArr = this.a;
        int i3 = i;
        while (i3 < i2) {
            char c = cArr[i3];
            if (c == 0 || c == '<') {
                break;
            }
            i3++;
        }
        this.e = i3;
        if (i3 > i) {
            return b(this.a, this.h, i, i3 - i);
        }
        return "";
    }

    public String l() {
        a();
        int i = this.e;
        int i2 = this.c;
        char[] cArr = this.a;
        int i3 = i;
        while (i3 < i2) {
            char c = cArr[i3];
            if (c == '\t' || c == '\n' || c == '\f' || c == '\r' || c == ' ' || c == '/' || c == '<' || c == '>') {
                break;
            }
            i3++;
        }
        this.e = i3;
        if (i3 > i) {
            return b(this.a, this.h, i, i3 - i);
        }
        return "";
    }

    public int lineNumber() {
        if (!isTrackNewlines()) {
            return 1;
        }
        int s = s();
        if (s == -1) {
            return this.j;
        }
        if (s < 0) {
            return (Math.abs(s) + this.j) - 1;
        }
        return s + this.j + 1;
    }

    public String m(String str) {
        int F = F(str);
        if (F != -1) {
            String b = b(this.a, this.h, this.e, F);
            this.e += F;
            return b;
        } else if (this.c - this.e < str.length()) {
            return o();
        } else {
            int length = (this.c - str.length()) + 1;
            char[] cArr = this.a;
            String[] strArr = this.h;
            int i = this.e;
            String b2 = b(cArr, strArr, i, length - i);
            this.e = length;
            return b2;
        }
    }

    public String n(char... cArr) {
        a();
        int i = this.e;
        int i2 = this.c;
        char[] cArr2 = this.a;
        int i3 = i;
        while (i3 < i2 && Arrays.binarySearch(cArr, cArr2[i3]) < 0) {
            i3++;
        }
        this.e = i3;
        if (i3 > i) {
            return b(this.a, this.h, i, i3 - i);
        }
        return "";
    }

    public String o() {
        a();
        char[] cArr = this.a;
        String[] strArr = this.h;
        int i = this.e;
        String b = b(cArr, strArr, i, this.c - i);
        this.e = this.c;
        return b;
    }

    public boolean p(String str) {
        boolean z = false;
        int i = -1;
        if (str.equals(this.l)) {
            int i2 = this.m;
            if (i2 == -1) {
                return false;
            }
            if (i2 >= this.e) {
                return true;
            }
        }
        this.l = str;
        Locale locale = Locale.ENGLISH;
        int F = F(str.toLowerCase(locale));
        if (F > -1) {
            this.m = this.e + F;
            return true;
        }
        int F2 = F(str.toUpperCase(locale));
        if (F2 > -1) {
            z = true;
        }
        if (z) {
            i = this.e + F2;
        }
        this.m = i;
        return z;
    }

    public int pos() {
        return this.f + this.e;
    }

    public String q() {
        return lineNumber() + ":" + c();
    }

    public final boolean r() {
        if (this.e >= this.c) {
            return true;
        }
        return false;
    }

    public final int s() {
        if (!isTrackNewlines()) {
            return 0;
        }
        return Collections.binarySearch(this.i, Integer.valueOf(pos()));
    }

    public void t() {
        if (this.c - this.e < 1024) {
            this.d = 0;
        }
        a();
        this.g = this.e;
    }

    public String toString() {
        int i = this.c;
        int i2 = this.e;
        if (i - i2 < 0) {
            return "";
        }
        return new String(this.a, i2, i - i2);
    }

    public void trackNewlines(boolean z) {
        if (z && this.i == null) {
            this.i = new ArrayList((int) TTAdConstant.IMAGE_LIST_CODE);
            I();
        } else if (!z) {
            this.i = null;
        }
    }

    public boolean u(String str) {
        a();
        if (x(str)) {
            this.e += str.length();
            return true;
        }
        return false;
    }

    public boolean v(String str) {
        if (C(str)) {
            this.e += str.length();
            return true;
        }
        return false;
    }

    public boolean w(char c) {
        if (!isEmpty() && this.a[this.e] == c) {
            return true;
        }
        return false;
    }

    public boolean x(String str) {
        a();
        int length = str.length();
        if (length > this.c - this.e) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            if (str.charAt(i) != this.a[this.e + i]) {
                return false;
            }
        }
        return true;
    }

    public boolean y(char... cArr) {
        if (isEmpty()) {
            return false;
        }
        a();
        char c = this.a[this.e];
        for (char c2 : cArr) {
            if (c2 == c) {
                return true;
            }
        }
        return false;
    }

    public boolean z(char[] cArr) {
        a();
        if (!isEmpty() && Arrays.binarySearch(cArr, this.a[this.e]) >= 0) {
            return true;
        }
        return false;
    }

    public CharacterReader(Reader reader) {
        this(reader, 32768);
    }

    public CharacterReader(String str) {
        this(new StringReader(str), str.length());
    }
}
