package com.google.firebase.crashlytics.internal.common;
/* loaded from: classes.dex */
public class ResponseParser {
    public static final int ResponseActionDiscard = 0;
    public static final int ResponseActionRetry = 1;

    public static int parse(int i6) {
        if (i6 < 200 || i6 > 299) {
            return ((i6 < 300 || i6 > 399) && i6 >= 400 && i6 <= 499) ? 0 : 1;
        }
        return 0;
    }
}
