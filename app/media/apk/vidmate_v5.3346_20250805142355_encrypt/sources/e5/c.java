package e5;

import x4.p;
/* compiled from: Strings.kt */
/* loaded from: classes.dex */
public final class c implements d5.a<b5.c> {

    /* renamed from: a  reason: collision with root package name */
    public final CharSequence f1234a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1235b;

    /* renamed from: c  reason: collision with root package name */
    public final int f1236c;

    /* renamed from: d  reason: collision with root package name */
    public final p<CharSequence, Integer, q4.d<Integer, Integer>> f1237d;

    public c(String str, int i6, int i7, h hVar) {
        this.f1234a = str;
        this.f1235b = i6;
        this.f1236c = i7;
        this.f1237d = hVar;
    }

    @Override // d5.a
    public final b iterator() {
        return new b(this);
    }
}
