package com.google.android.gms.measurement.module;

import a1.n;
import android.content.Context;
import androidx.annotation.Keep;
import p1.m4;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public class Analytics {

    /* renamed from: a  reason: collision with root package name */
    public static volatile Analytics f458a;

    public Analytics(m4 m4Var) {
        n.g(m4Var);
    }

    @Keep
    public static Analytics getInstance(Context context) {
        if (f458a == null) {
            synchronized (Analytics.class) {
                if (f458a == null) {
                    f458a = new Analytics(m4.a(context, null, null));
                }
            }
        }
        return f458a;
    }
}
