package com.google.firebase.crashlytics.internal.stacktrace;
/* loaded from: classes.dex */
public class RemoveRepeatsStrategy implements StackTraceTrimmingStrategy {

    /* renamed from: a  reason: collision with root package name */
    public final int f978a;

    public RemoveRepeatsStrategy() {
        this(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0045  */
    @Override // com.google.firebase.crashlytics.internal.stacktrace.StackTraceTrimmingStrategy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.StackTraceElement[] getTrimmedStackTrace(java.lang.StackTraceElement[] r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            int r2 = r0.f978a
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            int r4 = r1.length
            java.lang.StackTraceElement[] r4 = new java.lang.StackTraceElement[r4]
            r6 = 1
            r7 = 0
            r8 = 0
            r9 = 1
        L12:
            int r10 = r1.length
            if (r7 >= r10) goto L69
            r10 = r1[r7]
            java.lang.Object r11 = r3.get(r10)
            java.lang.Integer r11 = (java.lang.Integer) r11
            if (r11 == 0) goto L57
            int r12 = r11.intValue()
            int r13 = r7 - r12
            int r14 = r7 + r13
            int r15 = r1.length
            if (r14 <= r15) goto L2b
            goto L3c
        L2b:
            r14 = 0
        L2c:
            if (r14 >= r13) goto L41
            int r15 = r12 + r14
            r15 = r1[r15]
            int r16 = r7 + r14
            r5 = r1[r16]
            boolean r5 = r15.equals(r5)
            if (r5 != 0) goto L3e
        L3c:
            r5 = 0
            goto L42
        L3e:
            int r14 = r14 + 1
            goto L2c
        L41:
            r5 = 1
        L42:
            if (r5 != 0) goto L45
            goto L57
        L45:
            int r5 = r11.intValue()
            int r5 = r7 - r5
            if (r9 >= r2) goto L53
            java.lang.System.arraycopy(r1, r7, r4, r8, r5)
            int r8 = r8 + r5
            int r9 = r9 + 1
        L53:
            int r5 = r5 + (-1)
            int r5 = r5 + r7
            goto L5f
        L57:
            r5 = r1[r7]
            r4[r8] = r5
            int r8 = r8 + 1
            r5 = r7
            r9 = 1
        L5f:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r3.put(r10, r7)
            int r7 = r5 + 1
            goto L12
        L69:
            java.lang.StackTraceElement[] r2 = new java.lang.StackTraceElement[r8]
            r3 = 0
            java.lang.System.arraycopy(r4, r3, r2, r3, r8)
            int r3 = r1.length
            if (r8 >= r3) goto L73
            return r2
        L73:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.crashlytics.internal.stacktrace.RemoveRepeatsStrategy.getTrimmedStackTrace(java.lang.StackTraceElement[]):java.lang.StackTraceElement[]");
    }

    public RemoveRepeatsStrategy(int i6) {
        this.f978a = i6;
    }
}
