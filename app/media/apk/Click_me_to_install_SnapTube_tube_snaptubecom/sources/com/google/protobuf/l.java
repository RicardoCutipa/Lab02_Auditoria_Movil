package com.google.protobuf;

import com.google.protobuf.GeneratedMessageLite;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes2.dex */
public class l {
    static final l EMPTY_REGISTRY_LITE = new l(true);
    static final String EXTENSION_CLASS_NAME = "com.google.protobuf.Extension";
    private static boolean doFullRuntimeInheritanceCheck = true;
    private static volatile boolean eagerlyParseMessageSets = false;
    private static volatile l emptyRegistry;
    private final Map<b, GeneratedMessageLite.g> extensionsByNumber;

    /* loaded from: classes2.dex */
    public static class a {
        static final Class<?> INSTANCE = resolveExtensionClass();

        private a() {
        }

        public static Class<?> resolveExtensionClass() {
            try {
                return Class.forName(l.EXTENSION_CLASS_NAME);
            } catch (ClassNotFoundException unused) {
                return null;
            }
        }
    }

    /* loaded from: classes2.dex */
    public static final class b {
        private final int number;
        private final Object object;

        public b(Object obj, int i) {
            this.object = obj;
            this.number = i;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (this.object != bVar.object || this.number != bVar.number) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (System.identityHashCode(this.object) * 65535) + this.number;
        }
    }

    public l() {
        this.extensionsByNumber = new HashMap();
    }

    public static l getEmptyRegistry() {
        l lVar = emptyRegistry;
        if (lVar == null) {
            synchronized (l.class) {
                try {
                    lVar = emptyRegistry;
                    if (lVar == null) {
                        if (doFullRuntimeInheritanceCheck) {
                            lVar = k.createEmpty();
                        } else {
                            lVar = EMPTY_REGISTRY_LITE;
                        }
                        emptyRegistry = lVar;
                    }
                } finally {
                }
            }
        }
        return lVar;
    }

    public static boolean isEagerlyParseMessageSets() {
        return eagerlyParseMessageSets;
    }

    public static l newInstance() {
        if (doFullRuntimeInheritanceCheck) {
            return k.create();
        }
        return new l();
    }

    public static void setEagerlyParseMessageSets(boolean z) {
        eagerlyParseMessageSets = z;
    }

    public final void add(GeneratedMessageLite.g gVar) {
        this.extensionsByNumber.put(new b(gVar.getContainingTypeDefaultInstance(), gVar.getNumber()), gVar);
    }

    public <ContainingType extends b0> GeneratedMessageLite.g findLiteExtensionByNumber(ContainingType containingtype, int i) {
        return this.extensionsByNumber.get(new b(containingtype, i));
    }

    public l getUnmodifiable() {
        return new l(this);
    }

    public l(l lVar) {
        if (lVar == EMPTY_REGISTRY_LITE) {
            this.extensionsByNumber = Collections.emptyMap();
        } else {
            this.extensionsByNumber = Collections.unmodifiableMap(lVar.extensionsByNumber);
        }
    }

    public final void add(j jVar) {
        if (GeneratedMessageLite.g.class.isAssignableFrom(jVar.getClass())) {
            add((GeneratedMessageLite.g) jVar);
        }
        if (doFullRuntimeInheritanceCheck && k.isFullRegistry(this)) {
            try {
                getClass().getMethod("add", a.INSTANCE).invoke(this, jVar);
            } catch (Exception e) {
                throw new IllegalArgumentException(String.format("Could not invoke ExtensionRegistry#add for %s", jVar), e);
            }
        }
    }

    public l(boolean z) {
        this.extensionsByNumber = Collections.emptyMap();
    }
}
