package com.google.firebase.remoteconfig.internal;

import android.text.format.DateUtils;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigFetchThrottledException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigServerException;
import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
import com.google.firebase.remoteconfig.internal.b;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import o.b76;
import o.lg;
import o.lk2;
import o.lo3;
import o.x01;
/* loaded from: classes2.dex */
public class ConfigFetchHandler {
    public static final long j = TimeUnit.HOURS.toSeconds(12);
    public static final int[] k = {2, 4, 8, 16, 32, 64, 128, 256};
    public final lk2 a;
    public final b76 b;
    public final Executor c;
    public final Clock d;
    public final Random e;
    public final x01 f;
    public final ConfigFetchHttpClient g;
    public final b h;
    public final Map i;

    /* loaded from: classes2.dex */
    public static class FetchResponse {
        public final Date a;
        public final int b;
        public final a c;
        public final String d;

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes2.dex */
        public @interface Status {
            public static final int BACKEND_HAS_NO_UPDATES = 1;
            public static final int BACKEND_UPDATES_FETCHED = 0;
            public static final int LOCAL_STORAGE_USED = 2;
        }

        public FetchResponse(Date date, int i, a aVar, String str) {
            this.a = date;
            this.b = i;
            this.c = aVar;
            this.d = str;
        }

        public static FetchResponse a(Date date) {
            return new FetchResponse(date, 1, null, null);
        }

        public static FetchResponse b(a aVar, String str) {
            return new FetchResponse(aVar.e(), 0, aVar, str);
        }

        public static FetchResponse c(Date date) {
            return new FetchResponse(date, 2, null, null);
        }

        public a d() {
            return this.c;
        }

        public String e() {
            return this.d;
        }

        public int f() {
            return this.b;
        }
    }

    public ConfigFetchHandler(lk2 lk2Var, b76 b76Var, Executor executor, Clock clock, Random random, x01 x01Var, ConfigFetchHttpClient configFetchHttpClient, b bVar, Map map) {
        this.a = lk2Var;
        this.b = b76Var;
        this.c = executor;
        this.d = clock;
        this.e = random;
        this.f = x01Var;
        this.g = configFetchHttpClient;
        this.h = bVar;
        this.i = map;
    }

    public final boolean e(long j2, Date date) {
        Date e = this.h.e();
        if (e.equals(b.d)) {
            return false;
        }
        return date.before(new Date(e.getTime() + TimeUnit.SECONDS.toMillis(j2)));
    }

    public final FirebaseRemoteConfigServerException f(FirebaseRemoteConfigServerException firebaseRemoteConfigServerException) {
        String str;
        int httpStatusCode = firebaseRemoteConfigServerException.getHttpStatusCode();
        if (httpStatusCode != 401) {
            if (httpStatusCode != 403) {
                if (httpStatusCode != 429) {
                    if (httpStatusCode != 500) {
                        switch (httpStatusCode) {
                            case PglCryptUtils.INPUT_INVALID /* 502 */:
                            case PglCryptUtils.COMPRESS_FAILED /* 503 */:
                            case PglCryptUtils.BASE64_FAILED /* 504 */:
                                str = "The server is unavailable. Please try again later.";
                                break;
                            default:
                                str = "The server returned an unexpected error.";
                                break;
                        }
                    } else {
                        str = "There was an internal server error.";
                    }
                } else {
                    throw new FirebaseRemoteConfigClientException("The throttled response from the server was not handled correctly by the FRC SDK.");
                }
            } else {
                str = "The user is not authorized to access the project. Please make sure you are using the API key that corresponds to your Firebase project.";
            }
        } else {
            str = "The request did not have the required credentials. Please make sure your google-services.json is valid.";
        }
        int httpStatusCode2 = firebaseRemoteConfigServerException.getHttpStatusCode();
        return new FirebaseRemoteConfigServerException(httpStatusCode2, "Fetch failed: " + str, firebaseRemoteConfigServerException);
    }

    public final String g(long j2) {
        return String.format("Fetch is throttled. Please wait before calling fetch again: %s", DateUtils.formatElapsedTime(TimeUnit.MILLISECONDS.toSeconds(j2)));
    }

    public Task h() {
        return i(this.h.f());
    }

    public Task i(final long j2) {
        return this.f.e().continueWithTask(this.c, new Continuation() { // from class: o.z01
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                Task r;
                r = ConfigFetchHandler.this.r(j2, task);
                return r;
            }
        });
    }

    public final FetchResponse j(String str, String str2, Date date) {
        try {
            FetchResponse fetch = this.g.fetch(this.g.d(), str, str2, p(), this.h.d(), this.i, n(), date);
            if (fetch.e() != null) {
                this.h.i(fetch.e());
            }
            this.h.g();
            return fetch;
        } catch (FirebaseRemoteConfigServerException e) {
            b.a w = w(e.getHttpStatusCode(), date);
            if (v(w, e.getHttpStatusCode())) {
                throw new FirebaseRemoteConfigFetchThrottledException(w.a().getTime());
            }
            throw f(e);
        }
    }

    public final Task k(String str, String str2, Date date) {
        try {
            final FetchResponse j2 = j(str, str2, date);
            if (j2.f() != 0) {
                return Tasks.forResult(j2);
            }
            return this.f.k(j2.d()).onSuccessTask(this.c, new SuccessContinuation() { // from class: o.c11
                @Override // com.google.android.gms.tasks.SuccessContinuation
                public final Task then(Object obj) {
                    Task forResult;
                    com.google.firebase.remoteconfig.internal.a aVar = (com.google.firebase.remoteconfig.internal.a) obj;
                    forResult = Tasks.forResult(ConfigFetchHandler.FetchResponse.this);
                    return forResult;
                }
            });
        } catch (FirebaseRemoteConfigException e) {
            return Tasks.forException(e);
        }
    }

    /* renamed from: l */
    public final Task r(Task task, long j2) {
        Task continueWithTask;
        final Date date = new Date(this.d.currentTimeMillis());
        if (task.isSuccessful() && e(j2, date)) {
            return Tasks.forResult(FetchResponse.c(date));
        }
        Date m = m(date);
        if (m != null) {
            continueWithTask = Tasks.forException(new FirebaseRemoteConfigFetchThrottledException(g(m.getTime() - date.getTime()), m.getTime()));
        } else {
            final Task id = this.a.getId();
            final Task a = this.a.a(false);
            continueWithTask = Tasks.whenAllComplete(id, a).continueWithTask(this.c, new Continuation() { // from class: o.a11
                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task2) {
                    Task t;
                    t = ConfigFetchHandler.this.t(id, a, date, task2);
                    return t;
                }
            });
        }
        return continueWithTask.continueWithTask(this.c, new Continuation() { // from class: o.b11
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task2) {
                Task u;
                u = ConfigFetchHandler.this.u(date, task2);
                return u;
            }
        });
    }

    public final Date m(Date date) {
        Date a = this.h.a().a();
        if (date.before(a)) {
            return a;
        }
        return null;
    }

    public final Long n() {
        lg lgVar = (lg) this.b.get();
        if (lgVar == null) {
            return null;
        }
        return (Long) lgVar.d(true).get("_fot");
    }

    public final long o(int i) {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        int[] iArr = k;
        long millis = timeUnit.toMillis(iArr[Math.min(i, iArr.length) - 1]);
        return (millis / 2) + this.e.nextInt((int) millis);
    }

    public final Map p() {
        HashMap hashMap = new HashMap();
        lg lgVar = (lg) this.b.get();
        if (lgVar == null) {
            return hashMap;
        }
        for (Map.Entry entry : lgVar.d(false).entrySet()) {
            hashMap.put((String) entry.getKey(), entry.getValue().toString());
        }
        return hashMap;
    }

    public final boolean q(int i) {
        return i == 429 || i == 502 || i == 503 || i == 504;
    }

    public final /* synthetic */ Task t(Task task, Task task2, Date date, Task task3) {
        if (!task.isSuccessful()) {
            return Tasks.forException(new FirebaseRemoteConfigClientException("Firebase Installations failed to get installation ID for fetch.", task.getException()));
        }
        if (!task2.isSuccessful()) {
            return Tasks.forException(new FirebaseRemoteConfigClientException("Firebase Installations failed to get installation auth token for fetch.", task2.getException()));
        }
        return k((String) task.getResult(), ((lo3) task2.getResult()).b(), date);
    }

    public final /* synthetic */ Task u(Date date, Task task) {
        y(task, date);
        return task;
    }

    public final boolean v(b.a aVar, int i) {
        if (aVar.b() > 1 || i == 429) {
            return true;
        }
        return false;
    }

    public final b.a w(int i, Date date) {
        if (q(i)) {
            x(date);
        }
        return this.h.a();
    }

    public final void x(Date date) {
        int b = this.h.a().b() + 1;
        this.h.h(b, new Date(date.getTime() + o(b)));
    }

    public final void y(Task task, Date date) {
        if (task.isSuccessful()) {
            this.h.k(date);
            return;
        }
        Exception exception = task.getException();
        if (exception == null) {
            return;
        }
        if (exception instanceof FirebaseRemoteConfigFetchThrottledException) {
            this.h.l();
        } else {
            this.h.j();
        }
    }
}
