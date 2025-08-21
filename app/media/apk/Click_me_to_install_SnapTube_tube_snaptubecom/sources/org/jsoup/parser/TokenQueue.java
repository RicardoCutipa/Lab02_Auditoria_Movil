package org.jsoup.parser;

import org.jsoup.helper.Validate;
import org.jsoup.internal.StringUtil;
/* loaded from: classes5.dex */
public class TokenQueue {
    public String a;
    public int b = 0;

    public TokenQueue(String str) {
        Validate.notNull(str);
        this.a = str;
    }

    public static String unescape(String str) {
        StringBuilder borrowBuilder = StringUtil.borrowBuilder();
        char[] charArray = str.toCharArray();
        int length = charArray.length;
        int i = 0;
        char c = 0;
        while (i < length) {
            char c2 = charArray[i];
            if (c2 == '\\') {
                if (c == '\\') {
                    borrowBuilder.append(c2);
                }
            } else {
                borrowBuilder.append(c2);
            }
            i++;
            c = c2;
        }
        return StringUtil.releaseBuilder(borrowBuilder);
    }

    public final int a() {
        return this.a.length() - this.b;
    }

    @Deprecated
    public void addFirst(Character ch) {
        addFirst(ch.toString());
    }

    public void advance() {
        if (!isEmpty()) {
            this.b++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x007c A[LOOP:0: B:3:0x0009->B:44:0x007c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0055 A[EDGE_INSN: B:46:0x0055->B:38:0x0055 ?: BREAK  , SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String chompBalanced(char r12, char r13) {
        /*
            r11 = this;
            r0 = -1
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = -1
            r6 = -1
            r7 = 0
            r8 = 0
        L9:
            boolean r9 = r11.isEmpty()
            if (r9 == 0) goto L10
            goto L55
        L10:
            char r9 = r11.consume()
            r10 = 92
            if (r2 == r10) goto L42
            r10 = 39
            if (r9 != r10) goto L23
            if (r9 == r12) goto L23
            if (r3 != 0) goto L23
            r4 = r4 ^ 1
            goto L2d
        L23:
            r10 = 34
            if (r9 != r10) goto L2d
            if (r9 == r12) goto L2d
            if (r4 != 0) goto L2d
            r3 = r3 ^ 1
        L2d:
            if (r4 != 0) goto L53
            if (r3 != 0) goto L53
            if (r8 == 0) goto L34
            goto L53
        L34:
            if (r9 != r12) goto L3d
            int r7 = r7 + 1
            if (r5 != r0) goto L4d
            int r5 = r11.b
            goto L4d
        L3d:
            if (r9 != r13) goto L4d
            int r7 = r7 + (-1)
            goto L4d
        L42:
            r10 = 81
            if (r9 != r10) goto L48
            r8 = 1
            goto L4d
        L48:
            r10 = 69
            if (r9 != r10) goto L4d
            r8 = 0
        L4d:
            if (r7 <= 0) goto L53
            if (r2 == 0) goto L53
            int r6 = r11.b
        L53:
            if (r7 > 0) goto L7c
        L55:
            if (r6 < 0) goto L5e
            java.lang.String r12 = r11.a
            java.lang.String r12 = r12.substring(r5, r6)
            goto L60
        L5e:
            java.lang.String r12 = ""
        L60:
            if (r7 <= 0) goto L7b
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r0 = "Did not find balanced marker at '"
            r13.append(r0)
            r13.append(r12)
            java.lang.String r0 = "'"
            r13.append(r0)
            java.lang.String r13 = r13.toString()
            org.jsoup.helper.Validate.fail(r13)
        L7b:
            return r12
        L7c:
            r2 = r9
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jsoup.parser.TokenQueue.chompBalanced(char, char):java.lang.String");
    }

    public String chompTo(String str) {
        String consumeTo = consumeTo(str);
        matchChomp(str);
        return consumeTo;
    }

    public String chompToIgnoreCase(String str) {
        String consumeToIgnoreCase = consumeToIgnoreCase(str);
        matchChomp(str);
        return consumeToIgnoreCase;
    }

    public char consume() {
        String str = this.a;
        int i = this.b;
        this.b = i + 1;
        return str.charAt(i);
    }

    @Deprecated
    public String consumeAttributeKey() {
        int i = this.b;
        while (!isEmpty() && (matchesWord() || matchesAny('-', '_', ':'))) {
            this.b++;
        }
        return this.a.substring(i, this.b);
    }

    public String consumeCssIdentifier() {
        int i = this.b;
        while (!isEmpty() && (matchesWord() || matchesAny('-', '_'))) {
            this.b++;
        }
        return this.a.substring(i, this.b);
    }

    public String consumeElementSelector() {
        int i = this.b;
        while (!isEmpty() && (matchesWord() || matchesAny("*|", "|", "_", "-"))) {
            this.b++;
        }
        return this.a.substring(i, this.b);
    }

    @Deprecated
    public String consumeTagName() {
        int i = this.b;
        while (!isEmpty() && (matchesWord() || matchesAny(':', '_', '-'))) {
            this.b++;
        }
        return this.a.substring(i, this.b);
    }

    public String consumeTo(String str) {
        int indexOf = this.a.indexOf(str, this.b);
        if (indexOf != -1) {
            String substring = this.a.substring(this.b, indexOf);
            this.b += substring.length();
            return substring;
        }
        return remainder();
    }

    public String consumeToAny(String... strArr) {
        int i = this.b;
        while (!isEmpty() && !matchesAny(strArr)) {
            this.b++;
        }
        return this.a.substring(i, this.b);
    }

    public String consumeToIgnoreCase(String str) {
        int i = this.b;
        String substring = str.substring(0, 1);
        boolean equals = substring.toLowerCase().equals(substring.toUpperCase());
        while (!isEmpty() && !matches(str)) {
            if (equals) {
                int indexOf = this.a.indexOf(substring, this.b);
                int i2 = this.b;
                int i3 = indexOf - i2;
                if (i3 == 0) {
                    this.b = i2 + 1;
                } else if (i3 < 0) {
                    this.b = this.a.length();
                } else {
                    this.b = i2 + i3;
                }
            } else {
                this.b++;
            }
        }
        return this.a.substring(i, this.b);
    }

    public boolean consumeWhitespace() {
        boolean z = false;
        while (matchesWhitespace()) {
            this.b++;
            z = true;
        }
        return z;
    }

    public String consumeWord() {
        int i = this.b;
        while (matchesWord()) {
            this.b++;
        }
        return this.a.substring(i, this.b);
    }

    public boolean isEmpty() {
        if (a() == 0) {
            return true;
        }
        return false;
    }

    public boolean matchChomp(String str) {
        if (matches(str)) {
            this.b += str.length();
            return true;
        }
        return false;
    }

    public boolean matches(String str) {
        return this.a.regionMatches(true, this.b, str, 0, str.length());
    }

    public boolean matchesAny(String... strArr) {
        for (String str : strArr) {
            if (matches(str)) {
                return true;
            }
        }
        return false;
    }

    @Deprecated
    public boolean matchesCS(String str) {
        return this.a.startsWith(str, this.b);
    }

    @Deprecated
    public boolean matchesStartTag() {
        if (a() >= 2 && this.a.charAt(this.b) == '<' && Character.isLetter(this.a.charAt(this.b + 1))) {
            return true;
        }
        return false;
    }

    public boolean matchesWhitespace() {
        if (!isEmpty() && StringUtil.isWhitespace(this.a.charAt(this.b))) {
            return true;
        }
        return false;
    }

    public boolean matchesWord() {
        if (!isEmpty() && Character.isLetterOrDigit(this.a.charAt(this.b))) {
            return true;
        }
        return false;
    }

    @Deprecated
    public char peek() {
        if (isEmpty()) {
            return (char) 0;
        }
        return this.a.charAt(this.b);
    }

    public String remainder() {
        String substring = this.a.substring(this.b);
        this.b = this.a.length();
        return substring;
    }

    public String toString() {
        return this.a.substring(this.b);
    }

    public void addFirst(String str) {
        this.a = str + this.a.substring(this.b);
        this.b = 0;
    }

    public void consume(String str) {
        if (matches(str)) {
            int length = str.length();
            if (length <= a()) {
                this.b += length;
                return;
            }
            throw new IllegalStateException("Queue not long enough to consume sequence");
        }
        throw new IllegalStateException("Queue did not match expected sequence");
    }

    public boolean matchesAny(char... cArr) {
        if (isEmpty()) {
            return false;
        }
        for (char c : cArr) {
            if (this.a.charAt(this.b) == c) {
                return true;
            }
        }
        return false;
    }
}
