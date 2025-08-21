package v1;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
/* compiled from: AbtExperimentInfo.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: g  reason: collision with root package name */
    public static final String[] f4535g = {"experimentId", "experimentStartTime", "timeToLiveMillis", "triggerTimeoutMillis", "variantId"};

    /* renamed from: h  reason: collision with root package name */
    public static final SimpleDateFormat f4536h = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);

    /* renamed from: a  reason: collision with root package name */
    public final String f4537a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4538b;

    /* renamed from: c  reason: collision with root package name */
    public final String f4539c;

    /* renamed from: d  reason: collision with root package name */
    public final Date f4540d;
    public final long e;

    /* renamed from: f  reason: collision with root package name */
    public final long f4541f;

    public b(String str, String str2, String str3, Date date, long j6, long j7) {
        this.f4537a = str;
        this.f4538b = str2;
        this.f4539c = str3;
        this.f4540d = date;
        this.e = j6;
        this.f4541f = j7;
    }
}
