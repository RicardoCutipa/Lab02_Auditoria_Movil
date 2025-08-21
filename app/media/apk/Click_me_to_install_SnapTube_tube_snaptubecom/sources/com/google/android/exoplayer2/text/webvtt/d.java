package com.google.android.exoplayer2.text.webvtt;

import android.text.SpannableStringBuilder;
import com.google.android.exoplayer2.text.webvtt.WebvttCue;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import o.es7;
import o.ju;
import o.ni8;
/* loaded from: classes2.dex */
public final class d implements es7 {
    public final List a;
    public final int b;
    public final long[] c;
    public final long[] d;

    public d(List list) {
        this.a = list;
        int size = list.size();
        this.b = size;
        this.c = new long[size * 2];
        for (int i = 0; i < this.b; i++) {
            WebvttCue webvttCue = (WebvttCue) list.get(i);
            int i2 = i * 2;
            long[] jArr = this.c;
            jArr[i2] = webvttCue.p;
            jArr[i2 + 1] = webvttCue.q;
        }
        long[] jArr2 = this.c;
        long[] copyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.d = copyOf;
        Arrays.sort(copyOf);
    }

    @Override // o.es7
    public List getCues(long j) {
        ArrayList arrayList = new ArrayList();
        SpannableStringBuilder spannableStringBuilder = null;
        WebvttCue webvttCue = null;
        for (int i = 0; i < this.b; i++) {
            long[] jArr = this.c;
            int i2 = i * 2;
            if (jArr[i2] <= j && j < jArr[i2 + 1]) {
                WebvttCue webvttCue2 = (WebvttCue) this.a.get(i);
                if (webvttCue2.a()) {
                    if (webvttCue == null) {
                        webvttCue = webvttCue2;
                    } else if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) ju.e(webvttCue.a)).append((CharSequence) "\n").append((CharSequence) ju.e(webvttCue2.a));
                    } else {
                        spannableStringBuilder.append((CharSequence) "\n").append((CharSequence) ju.e(webvttCue2.a));
                    }
                } else {
                    arrayList.add(webvttCue2);
                }
            }
        }
        if (spannableStringBuilder != null) {
            arrayList.add(new WebvttCue.Builder().o(spannableStringBuilder).a());
        } else if (webvttCue != null) {
            arrayList.add(webvttCue);
        }
        return arrayList;
    }

    @Override // o.es7
    public long getEventTime(int i) {
        boolean z;
        boolean z2 = false;
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        ju.a(z);
        if (i < this.d.length) {
            z2 = true;
        }
        ju.a(z2);
        return this.d[i];
    }

    @Override // o.es7
    public int getEventTimeCount() {
        return this.d.length;
    }

    @Override // o.es7
    public int getNextEventTimeIndex(long j) {
        int g = ni8.g(this.d, j, false, false);
        if (g >= this.d.length) {
            return -1;
        }
        return g;
    }
}
