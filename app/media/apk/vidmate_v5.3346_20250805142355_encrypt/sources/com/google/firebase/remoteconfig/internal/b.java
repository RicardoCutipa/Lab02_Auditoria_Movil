package com.google.firebase.remoteconfig.internal;

import android.content.SharedPreferences;
import java.util.Date;
/* compiled from: ConfigMetadataClient.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: d  reason: collision with root package name */
    public static final Date f1025d = new Date(-1);
    public static final Date e = new Date(-1);

    /* renamed from: a  reason: collision with root package name */
    public final SharedPreferences f1026a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f1027b = new Object();

    /* renamed from: c  reason: collision with root package name */
    public final Object f1028c = new Object();

    /* compiled from: ConfigMetadataClient.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public int f1029a;

        /* renamed from: b  reason: collision with root package name */
        public Date f1030b;

        public a(int i6, Date date) {
            this.f1029a = i6;
            this.f1030b = date;
        }
    }

    public b(SharedPreferences sharedPreferences) {
        this.f1026a = sharedPreferences;
    }

    public final a a() {
        a aVar;
        synchronized (this.f1028c) {
            aVar = new a(this.f1026a.getInt("num_failed_fetches", 0), new Date(this.f1026a.getLong("backoff_end_time_in_millis", -1L)));
        }
        return aVar;
    }

    public final void b(int i6, Date date) {
        synchronized (this.f1028c) {
            this.f1026a.edit().putInt("num_failed_fetches", i6).putLong("backoff_end_time_in_millis", date.getTime()).apply();
        }
    }
}
