package com.snaptube.premium.track;

import com.snaptube.premium.selfupgrade.incremental_upgrade.UpgradeConfig;
import com.snaptube.premium.track.Ticker;
import com.vungle.ads.internal.presenter.NativeAdPresenter;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import o.ai6;
import o.g73;
/* loaded from: classes4.dex */
public class DurationTracker {
    public static DurationTracker c;
    public final Map a = new ConcurrentHashMap();
    public final ai6 b = new g73();

    /* loaded from: classes4.dex */
    public enum Action {
        APPLICATION_INIT("application_init"),
        HOME_PAGE_INIT("home_page_init"),
        HOME_PAGE_DATA_LOADING("home_page_data_loading"),
        DOWNLOAD(NativeAdPresenter.DOWNLOAD),
        SEARCH("search");
        
        private final String action;

        Action(String str) {
            this.action = str;
        }

        public String getName() {
            return this.action;
        }
    }

    /* loaded from: classes4.dex */
    public enum Phase {
        PENDING(UpgradeConfig.STATUS_PENDING),
        DOWNLOADING("downloading"),
        TOTAL("total");
        
        private final String phase;

        Phase(String str) {
            this.phase = str;
        }

        public String getName() {
            return this.phase;
        }
    }

    /* loaded from: classes4.dex */
    public static class a {
        public final String a;
        public final Action b;

        public a(String str, Action action) {
            this.a = str;
            this.b = action;
        }

        public static a a(String str, Action action) {
            return new a(str, action);
        }

        public Action b() {
            return this.b;
        }

        public String c() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (aVar.b != this.b) {
                return false;
            }
            String str = this.a;
            if ((str != null || aVar.a != null) && (str == null || !str.equals(aVar.a))) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            String str = this.a;
            if (str == null) {
                return this.b.hashCode();
            }
            return str.hashCode() + this.b.hashCode();
        }
    }

    public static synchronized DurationTracker d() {
        DurationTracker durationTracker;
        synchronized (DurationTracker.class) {
            try {
                if (c == null) {
                    c = new DurationTracker();
                }
                durationTracker = c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return durationTracker;
    }

    public synchronized void a(a aVar) {
        this.a.remove(aVar);
    }

    public synchronized void b(a aVar, Map map, Phase... phaseArr) {
        Ticker ticker = (Ticker) this.a.get(aVar);
        if (ticker == null) {
            return;
        }
        boolean z = false;
        for (Phase phase : phaseArr) {
            if (phase == Phase.TOTAL) {
                z = true;
            }
            try {
                ticker.e(phase.getName());
            } catch (Ticker.TickerException unused) {
                this.a.remove(aVar);
                return;
            }
        }
        ticker.c(map);
        if (z) {
            this.a.remove(aVar);
            this.b.a(ticker);
        }
    }

    public void c(a aVar, Phase... phaseArr) {
        b(aVar, null, phaseArr);
    }

    public synchronized void e(a aVar, Map map, Phase... phaseArr) {
        try {
            Ticker ticker = (Ticker) this.a.get(aVar);
            if (ticker == null) {
                int length = phaseArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    } else if (phaseArr[i] == Phase.TOTAL) {
                        ticker = new Ticker(aVar.c(), aVar.b().getName());
                        ticker.c(map);
                        this.a.put(aVar, ticker);
                        break;
                    } else {
                        i++;
                    }
                }
            }
            if (ticker != null) {
                for (Phase phase : phaseArr) {
                    ticker.d(phase.getName());
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
