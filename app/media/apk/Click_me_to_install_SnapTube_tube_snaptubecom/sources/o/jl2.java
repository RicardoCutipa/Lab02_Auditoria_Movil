package o;

import com.google.firebase.perf.util.Constants$CounterNames;
import java.util.Map;
/* loaded from: classes2.dex */
public final class jl2 extends bo5 {
    public static final oh b = oh.e();
    public final com.google.firebase.perf.v1.i a;

    public jl2(com.google.firebase.perf.v1.i iVar) {
        this.a = iVar;
    }

    @Override // o.bo5
    public boolean c() {
        if (!o(this.a, 0)) {
            oh ohVar = b;
            ohVar.j("Invalid Trace:" + this.a.E());
            return false;
        } else if (j(this.a) && !h(this.a)) {
            oh ohVar2 = b;
            ohVar2.j("Invalid Counters for Trace:" + this.a.E());
            return false;
        } else {
            return true;
        }
    }

    public final boolean g(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            try {
                bo5.d((String) entry.getKey(), (String) entry.getValue());
            } catch (IllegalArgumentException e) {
                b.j(e.getLocalizedMessage());
                return false;
            }
        }
        return true;
    }

    public final boolean h(com.google.firebase.perf.v1.i iVar) {
        return i(iVar, 0);
    }

    public final boolean i(com.google.firebase.perf.v1.i iVar, int i) {
        if (iVar == null) {
            return false;
        }
        if (i > 1) {
            b.j("Exceed MAX_SUBTRACE_DEEP:1");
            return false;
        }
        for (Map.Entry entry : iVar.y().entrySet()) {
            if (!l((String) entry.getKey())) {
                oh ohVar = b;
                ohVar.j("invalid CounterId:" + ((String) entry.getKey()));
                return false;
            } else if (!m((Long) entry.getValue())) {
                oh ohVar2 = b;
                ohVar2.j("invalid CounterValue:" + entry.getValue());
                return false;
            }
        }
        for (com.google.firebase.perf.v1.i iVar2 : iVar.G()) {
            if (!i(iVar2, i + 1)) {
                return false;
            }
        }
        return true;
    }

    public final boolean j(com.google.firebase.perf.v1.i iVar) {
        if (iVar.x() > 0) {
            return true;
        }
        for (com.google.firebase.perf.v1.i iVar2 : iVar.G()) {
            if (iVar2.x() > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean k(com.google.firebase.perf.v1.i iVar) {
        return iVar.E().startsWith("_st_");
    }

    public final boolean l(String str) {
        if (str == null) {
            return false;
        }
        String trim = str.trim();
        if (trim.isEmpty()) {
            b.j("counterId is empty");
            return false;
        } else if (trim.length() > 100) {
            b.j("counterId exceeded max length 100");
            return false;
        } else {
            return true;
        }
    }

    public final boolean m(Long l) {
        if (l != null) {
            return true;
        }
        return false;
    }

    public final boolean n(com.google.firebase.perf.v1.i iVar) {
        Long l = (Long) iVar.y().get(Constants$CounterNames.FRAMES_TOTAL.toString());
        if (l != null && l.compareTo((Long) 0L) > 0) {
            return true;
        }
        return false;
    }

    public final boolean o(com.google.firebase.perf.v1.i iVar, int i) {
        if (iVar == null) {
            b.j("TraceMetric is null");
            return false;
        } else if (i > 1) {
            b.j("Exceed MAX_SUBTRACE_DEEP:1");
            return false;
        } else if (!q(iVar.E())) {
            oh ohVar = b;
            ohVar.j("invalid TraceId:" + iVar.E());
            return false;
        } else if (!p(iVar)) {
            oh ohVar2 = b;
            ohVar2.j("invalid TraceDuration:" + iVar.B());
            return false;
        } else if (!iVar.H()) {
            b.j("clientStartTimeUs is null.");
            return false;
        } else if (k(iVar) && !n(iVar)) {
            oh ohVar3 = b;
            ohVar3.j("non-positive totalFrames in screen trace " + iVar.E());
            return false;
        } else {
            for (com.google.firebase.perf.v1.i iVar2 : iVar.G()) {
                if (!o(iVar2, i + 1)) {
                    return false;
                }
            }
            if (!g(iVar.z())) {
                return false;
            }
            return true;
        }
    }

    public final boolean p(com.google.firebase.perf.v1.i iVar) {
        if (iVar != null && iVar.B() > 0) {
            return true;
        }
        return false;
    }

    public final boolean q(String str) {
        if (str == null) {
            return false;
        }
        String trim = str.trim();
        if (trim.isEmpty() || trim.length() > 100) {
            return false;
        }
        return true;
    }
}
