package com.google.firebase.crashlytics.internal.stacktrace;
/* loaded from: classes.dex */
public class MiddleOutFallbackStrategy implements StackTraceTrimmingStrategy {

    /* renamed from: a  reason: collision with root package name */
    public final int f974a;

    /* renamed from: b  reason: collision with root package name */
    public final StackTraceTrimmingStrategy[] f975b;

    /* renamed from: c  reason: collision with root package name */
    public final MiddleOutStrategy f976c;

    public MiddleOutFallbackStrategy(int i6, StackTraceTrimmingStrategy... stackTraceTrimmingStrategyArr) {
        this.f974a = i6;
        this.f975b = stackTraceTrimmingStrategyArr;
        this.f976c = new MiddleOutStrategy(i6);
    }

    @Override // com.google.firebase.crashlytics.internal.stacktrace.StackTraceTrimmingStrategy
    public StackTraceElement[] getTrimmedStackTrace(StackTraceElement[] stackTraceElementArr) {
        StackTraceTrimmingStrategy[] stackTraceTrimmingStrategyArr;
        if (stackTraceElementArr.length <= this.f974a) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
        for (StackTraceTrimmingStrategy stackTraceTrimmingStrategy : this.f975b) {
            if (stackTraceElementArr2.length <= this.f974a) {
                break;
            }
            stackTraceElementArr2 = stackTraceTrimmingStrategy.getTrimmedStackTrace(stackTraceElementArr);
        }
        if (stackTraceElementArr2.length > this.f974a) {
            return this.f976c.getTrimmedStackTrace(stackTraceElementArr2);
        }
        return stackTraceElementArr2;
    }
}
