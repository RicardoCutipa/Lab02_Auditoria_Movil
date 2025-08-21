package q5;

import com.bytedance.boost_multidex.Constants;
import javax.annotation.Nullable;
/* compiled from: Segment.java */
/* loaded from: classes.dex */
public final class s {

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f4167a;

    /* renamed from: b  reason: collision with root package name */
    public int f4168b;

    /* renamed from: c  reason: collision with root package name */
    public int f4169c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f4170d;
    public boolean e;

    /* renamed from: f  reason: collision with root package name */
    public s f4171f;

    /* renamed from: g  reason: collision with root package name */
    public s f4172g;

    public s() {
        this.f4167a = new byte[Constants.BUFFER_SIZE];
        this.e = true;
        this.f4170d = false;
    }

    @Nullable
    public final s a() {
        s sVar;
        s sVar2 = this.f4171f;
        if (sVar2 != this) {
            sVar = sVar2;
        } else {
            sVar = null;
        }
        s sVar3 = this.f4172g;
        sVar3.f4171f = sVar2;
        this.f4171f.f4172g = sVar3;
        this.f4171f = null;
        this.f4172g = null;
        return sVar;
    }

    public final void b(s sVar) {
        sVar.f4172g = this;
        sVar.f4171f = this.f4171f;
        this.f4171f.f4172g = sVar;
        this.f4171f = sVar;
    }

    public final s c() {
        this.f4170d = true;
        return new s(this.f4167a, this.f4168b, this.f4169c);
    }

    public final void d(s sVar, int i6) {
        if (sVar.e) {
            int i7 = sVar.f4169c;
            if (i7 + i6 > 8192) {
                if (!sVar.f4170d) {
                    int i8 = sVar.f4168b;
                    if ((i7 + i6) - i8 <= 8192) {
                        byte[] bArr = sVar.f4167a;
                        System.arraycopy(bArr, i8, bArr, 0, i7 - i8);
                        sVar.f4169c -= sVar.f4168b;
                        sVar.f4168b = 0;
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    throw new IllegalArgumentException();
                }
            }
            System.arraycopy(this.f4167a, this.f4168b, sVar.f4167a, sVar.f4169c, i6);
            sVar.f4169c += i6;
            this.f4168b += i6;
            return;
        }
        throw new IllegalArgumentException();
    }

    public s(byte[] bArr, int i6, int i7) {
        this.f4167a = bArr;
        this.f4168b = i6;
        this.f4169c = i7;
        this.f4170d = true;
        this.e = false;
    }
}
