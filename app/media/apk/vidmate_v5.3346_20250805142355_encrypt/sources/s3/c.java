package s3;

import java.util.regex.Pattern;
/* compiled from: UnableHandleError.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public Pattern f4412a;

    /* renamed from: b  reason: collision with root package name */
    public Pattern f4413b;

    /* renamed from: c  reason: collision with root package name */
    public Pattern f4414c;

    public c() {
    }

    public c(String str, String str2, String str3) {
        this.f4412a = Pattern.compile(str);
        this.f4413b = Pattern.compile(str2);
        if (str3 != null) {
            this.f4414c = Pattern.compile(str3);
        }
    }
}
