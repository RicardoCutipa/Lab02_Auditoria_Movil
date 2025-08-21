package kotlinx.serialization.json.internal;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.KotlinNothingValueException;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.a;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
import o.cr3;
import o.dd8;
import o.jv3;
import o.m0;
import o.ru3;
import o.ue1;
/* loaded from: classes5.dex */
public final class JsonTreeReader {
    public final m0 a;
    public final boolean b;
    public int c;

    public JsonTreeReader(ru3 ru3Var, m0 m0Var) {
        cr3.f(ru3Var, PubnativeInsightCrashModel.ERROR_CONFIG);
        cr3.f(m0Var, "lexer");
        this.a = m0Var;
        this.b = ru3Var.l();
    }

    public final b e() {
        b i;
        byte E = this.a.E();
        if (E == 1) {
            return j(true);
        }
        if (E == 0) {
            return j(false);
        }
        if (E == 6) {
            int i2 = this.c + 1;
            this.c = i2;
            if (i2 == 200) {
                i = g();
            } else {
                i = i();
            }
            this.c--;
            return i;
        } else if (E == 8) {
            return f();
        } else {
            m0.y(this.a, "Cannot begin reading element, unexpected token: " + ((int) E), 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    public final b f() {
        boolean z;
        int i;
        byte m = this.a.m();
        if (this.a.E() != 4) {
            ArrayList arrayList = new ArrayList();
            while (this.a.f()) {
                arrayList.add(e());
                m = this.a.m();
                if (m != 4) {
                    m0 m0Var = this.a;
                    if (m == 9) {
                        z = true;
                    } else {
                        z = false;
                    }
                    i = m0Var.a;
                    if (!z) {
                        m0.y(m0Var, "Expected end of the array or comma", i, null, 4, null);
                        throw new KotlinNothingValueException();
                    }
                }
            }
            if (m == 8) {
                this.a.n((byte) 9);
            } else if (m == 4) {
                m0.y(this.a, "Unexpected trailing comma", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            return new a(arrayList);
        }
        m0.y(this.a, "Unexpected leading comma", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public final b g() {
        return (b) kotlin.a.b(new ue1(new JsonTreeReader$readDeepRecursive$1(this, null)), dd8.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d0  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0096 -> B:27:0x00a0). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(o.ve1 r21, kotlin.coroutines.Continuation r22) {
        /*
            Method dump skipped, instructions count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.serialization.json.internal.JsonTreeReader.h(o.ve1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final b i() {
        String q;
        byte n = this.a.n((byte) 6);
        if (this.a.E() != 4) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            while (true) {
                if (!this.a.f()) {
                    break;
                }
                if (this.b) {
                    q = this.a.s();
                } else {
                    q = this.a.q();
                }
                this.a.n((byte) 5);
                linkedHashMap.put(q, e());
                n = this.a.m();
                if (n != 4) {
                    if (n != 7) {
                        m0.y(this.a, "Expected end of the object or comma", 0, null, 6, null);
                        throw new KotlinNothingValueException();
                    }
                }
            }
            if (n == 6) {
                this.a.n((byte) 7);
            } else if (n == 4) {
                m0.y(this.a, "Unexpected trailing comma", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            return new JsonObject(linkedHashMap);
        }
        m0.y(this.a, "Unexpected leading comma", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public final c j(boolean z) {
        String s;
        if (!this.b && z) {
            s = this.a.q();
        } else {
            s = this.a.s();
        }
        if (!z && cr3.a(s, "null")) {
            return JsonNull.c;
        }
        return new jv3(s, z);
    }
}
