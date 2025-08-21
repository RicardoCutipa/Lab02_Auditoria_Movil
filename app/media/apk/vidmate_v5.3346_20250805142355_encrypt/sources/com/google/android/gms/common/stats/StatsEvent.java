package com.google.android.gms.common.stats;

import android.text.TextUtils;
import b1.a;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.List;
import k3.e;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
/* loaded from: classes.dex */
public abstract class StatsEvent extends a implements ReflectedParcelable {
    public final String toString() {
        String join;
        WakeLockEvent wakeLockEvent = (WakeLockEvent) this;
        long j6 = wakeLockEvent.f416b;
        int i6 = wakeLockEvent.f417c;
        long j7 = wakeLockEvent.f429p;
        String str = wakeLockEvent.f418d;
        int i7 = wakeLockEvent.f420g;
        List<String> list = wakeLockEvent.f421h;
        String str2 = "";
        if (list == null) {
            join = "";
        } else {
            join = TextUtils.join(",", list);
        }
        int i8 = wakeLockEvent.f424k;
        String str3 = wakeLockEvent.e;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = wakeLockEvent.f425l;
        if (str4 == null) {
            str4 = "";
        }
        float f6 = wakeLockEvent.f426m;
        String str5 = wakeLockEvent.f419f;
        if (str5 != null) {
            str2 = str5;
        }
        boolean z5 = wakeLockEvent.f428o;
        StringBuilder sb = new StringBuilder(str2.length() + str4.length() + str3.length() + e.c(join, e.c(str, 51)));
        sb.append("\t");
        sb.append(str);
        sb.append("\t");
        sb.append(i7);
        sb.append("\t");
        sb.append(join);
        sb.append("\t");
        sb.append(i8);
        sb.append("\t");
        sb.append(str3);
        sb.append("\t");
        sb.append(str4);
        sb.append("\t");
        sb.append(f6);
        sb.append("\t");
        sb.append(str2);
        sb.append("\t");
        sb.append(z5);
        String sb2 = sb.toString();
        StringBuilder sb3 = new StringBuilder(e.c(sb2, 53));
        sb3.append(j6);
        sb3.append("\t");
        sb3.append(i6);
        sb3.append("\t");
        sb3.append(j7);
        sb3.append(sb2);
        return sb3.toString();
    }
}
