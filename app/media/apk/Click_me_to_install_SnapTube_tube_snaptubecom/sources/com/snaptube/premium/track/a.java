package com.snaptube.premium.track;

import android.util.Pair;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.track.DurationTracker;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import o.z35;
/* loaded from: classes4.dex */
public class a {
    public static a e;
    public final Map a = new HashMap();
    public final Map b;
    public final Map c;
    public final DurationTracker d;

    public a() {
        HashMap hashMap = new HashMap();
        this.b = hashMap;
        this.c = new HashMap();
        hashMap.put(new Pair(DurationTracker.Action.HOME_PAGE_INIT, DurationTracker.Phase.TOTAL), 1);
        this.d = DurationTracker.d();
    }

    public static synchronized a d() {
        a aVar;
        synchronized (a.class) {
            try {
                if (e == null) {
                    e = new a();
                }
                aVar = e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    public void a(DurationTracker.a aVar) {
        this.d.a(aVar);
        synchronized (this.a) {
            try {
                for (DurationTracker.Phase phase : DurationTracker.Phase.values()) {
                    this.a.remove(Pair.create(aVar, phase));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.c) {
            this.c.remove(aVar);
        }
    }

    public void b(DurationTracker.a aVar, Map map, DurationTracker.Phase... phaseArr) {
        HashSet hashSet = new HashSet();
        synchronized (this.a) {
            try {
                for (DurationTracker.Phase phase : phaseArr) {
                    Pair create = Pair.create(aVar, phase);
                    Integer num = (Integer) this.a.get(create);
                    if (num != null) {
                        int intValue = num.intValue() - 1;
                        Integer valueOf = Integer.valueOf(intValue);
                        if (intValue <= 0) {
                            this.a.remove(create);
                            hashSet.add(phase);
                        } else {
                            this.a.put(create, valueOf);
                        }
                    } else {
                        hashSet.add(phase);
                    }
                }
            } finally {
            }
        }
        if (!hashSet.contains(DurationTracker.Phase.TOTAL)) {
            if (map != null) {
                synchronized (this.c) {
                    try {
                        Map map2 = (Map) this.c.get(aVar);
                        if (map2 == null) {
                            map2 = new HashMap();
                            this.c.put(aVar, map2);
                        }
                        map2.putAll(map);
                    } finally {
                    }
                }
            }
            if (!hashSet.isEmpty()) {
                this.d.c(aVar, (DurationTracker.Phase[]) hashSet.toArray(new DurationTracker.Phase[0]));
                return;
            }
            return;
        }
        HashMap hashMap = new HashMap();
        synchronized (this.c) {
            try {
                Map map3 = (Map) this.c.remove(aVar);
                if (map3 != null) {
                    hashMap.putAll(map3);
                }
                if (map != null) {
                    hashMap.putAll(map);
                }
            } finally {
            }
        }
        if (z35.G(PhoenixApplication.y())) {
            hashMap.put("wifi", String.valueOf(1));
        } else if (z35.A(PhoenixApplication.y())) {
            hashMap.put("wifi", String.valueOf(0));
        }
        this.d.b(aVar, hashMap, (DurationTracker.Phase[]) hashSet.toArray(new DurationTracker.Phase[0]));
    }

    public void c(DurationTracker.a aVar, DurationTracker.Phase... phaseArr) {
        b(aVar, null, phaseArr);
    }

    public void e(DurationTracker.a aVar, Map map, DurationTracker.Phase... phaseArr) {
        synchronized (this.a) {
            try {
                for (DurationTracker.Phase phase : phaseArr) {
                    Pair create = Pair.create(aVar, phase);
                    Integer num = (Integer) this.b.get(create);
                    if (num != null) {
                        this.a.put(create, num);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.d.e(aVar, map, phaseArr);
    }

    public void f(DurationTracker.a aVar, DurationTracker.Phase... phaseArr) {
        e(aVar, null, phaseArr);
    }
}
