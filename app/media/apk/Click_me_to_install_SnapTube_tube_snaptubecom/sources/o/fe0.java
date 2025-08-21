package o;

import java.lang.reflect.InvocationTargetException;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArraySet;
/* loaded from: classes4.dex */
public class fe0 {
    public static final String DEFAULT_IDENTIFIER = "default";
    private final y08 enforcer;
    private final ThreadLocal<ConcurrentLinkedQueue<c>> eventsToDispatch;
    private final ConcurrentMap<Class<?>, Set<Class<?>>> flattenHierarchyCache;
    private final g13 handlerFinder;
    private final ConcurrentMap<Class<?>, Set<u42>> handlersByType;
    private final String identifier;
    private final ThreadLocal<Boolean> isDispatching;
    private final ConcurrentMap<Class<?>, j52> producersByType;

    /* loaded from: classes4.dex */
    public class a extends ThreadLocal {
        public a() {
        }

        @Override // java.lang.ThreadLocal
        /* renamed from: a */
        public ConcurrentLinkedQueue initialValue() {
            return new ConcurrentLinkedQueue();
        }
    }

    /* loaded from: classes4.dex */
    public class b extends ThreadLocal {
        public b() {
        }

        @Override // java.lang.ThreadLocal
        /* renamed from: a */
        public Boolean initialValue() {
            return Boolean.FALSE;
        }
    }

    /* loaded from: classes4.dex */
    public static class c {
        public final Object a;
        public final u42 b;

        public c(Object obj, u42 u42Var) {
            this.a = obj;
            this.b = u42Var;
        }
    }

    public fe0() {
        this("default");
    }

    public static void c(String str, InvocationTargetException invocationTargetException) {
        Throwable cause = invocationTargetException.getCause();
        if (cause != null) {
            throw new RuntimeException(str + ": " + cause.getMessage(), cause);
        }
        throw new RuntimeException(str + ": " + invocationTargetException.getMessage(), invocationTargetException);
    }

    public final void a(u42 u42Var, j52 j52Var) {
        Object obj;
        try {
            obj = j52Var.c();
        } catch (InvocationTargetException e) {
            c("Producer " + j52Var + " threw an exception.", e);
            obj = null;
        }
        if (obj == null) {
            return;
        }
        dispatch(obj, u42Var);
    }

    public final Set b(Class cls) {
        LinkedList linkedList = new LinkedList();
        HashSet hashSet = new HashSet();
        linkedList.add(cls);
        while (!linkedList.isEmpty()) {
            Class cls2 = (Class) linkedList.remove(0);
            hashSet.add(cls2);
            Class superclass = cls2.getSuperclass();
            if (superclass != null) {
                linkedList.add(superclass);
            }
        }
        return hashSet;
    }

    public void dispatch(Object obj, u42 u42Var) {
        try {
            u42Var.a(obj);
        } catch (InvocationTargetException e) {
            c("Could not dispatch event: " + obj.getClass() + " to handler " + u42Var, e);
        }
    }

    public void dispatchQueuedEvents() {
        if (this.isDispatching.get().booleanValue()) {
            return;
        }
        this.isDispatching.set(Boolean.TRUE);
        while (true) {
            try {
                c poll = this.eventsToDispatch.get().poll();
                if (poll == null) {
                    return;
                }
                if (poll.b.c()) {
                    dispatch(poll.a, poll.b);
                }
            } finally {
                this.isDispatching.set(Boolean.FALSE);
            }
        }
    }

    public void enqueueEvent(Object obj, u42 u42Var) {
        this.eventsToDispatch.get().offer(new c(obj, u42Var));
    }

    public Set<Class<?>> flattenHierarchy(Class<?> cls) {
        Set<Class<?>> set = this.flattenHierarchyCache.get(cls);
        if (set == null) {
            Set<Class<?>> b2 = b(cls);
            Set<Class<?>> putIfAbsent = this.flattenHierarchyCache.putIfAbsent(cls, b2);
            if (putIfAbsent != null) {
                return putIfAbsent;
            }
            return b2;
        }
        return set;
    }

    public Set<u42> getHandlersForEventType(Class<?> cls) {
        return this.handlersByType.get(cls);
    }

    public j52 getProducerForEventType(Class<?> cls) {
        return this.producersByType.get(cls);
    }

    public void post(Object obj) {
        if (obj != null) {
            this.enforcer.a(this);
            boolean z = false;
            for (Class<?> cls : flattenHierarchy(obj.getClass())) {
                Set<u42> handlersForEventType = getHandlersForEventType(cls);
                if (handlersForEventType != null && !handlersForEventType.isEmpty()) {
                    for (u42 u42Var : handlersForEventType) {
                        enqueueEvent(obj, u42Var);
                    }
                    z = true;
                }
            }
            if (!z && !(obj instanceof vd1)) {
                post(new vd1(this, obj));
            }
            dispatchQueuedEvents();
            return;
        }
        throw new NullPointerException("Event to post must not be null.");
    }

    public void register(Object obj) {
        Set<u42> putIfAbsent;
        if (obj != null) {
            this.enforcer.a(this);
            Map b2 = this.handlerFinder.b(obj);
            for (Class<?> cls : b2.keySet()) {
                j52 j52Var = (j52) b2.get(cls);
                j52 putIfAbsent2 = this.producersByType.putIfAbsent(cls, j52Var);
                if (putIfAbsent2 == null) {
                    Set<u42> set = this.handlersByType.get(cls);
                    if (set != null && !set.isEmpty()) {
                        for (u42 u42Var : set) {
                            a(u42Var, j52Var);
                        }
                    }
                } else {
                    throw new IllegalArgumentException("Producer method for type " + cls + " found on type " + j52Var.a.getClass() + ", but already registered by type " + putIfAbsent2.a.getClass() + ".");
                }
            }
            Map a2 = this.handlerFinder.a(obj);
            for (Class<?> cls2 : a2.keySet()) {
                Set<u42> set2 = this.handlersByType.get(cls2);
                if (set2 == null && (putIfAbsent = this.handlersByType.putIfAbsent(cls2, (set2 = new CopyOnWriteArraySet<>()))) != null) {
                    set2 = putIfAbsent;
                }
                if (!set2.addAll((Set) a2.get(cls2))) {
                    throw new IllegalArgumentException("Object already registered.");
                }
            }
            for (Map.Entry entry : a2.entrySet()) {
                j52 j52Var2 = this.producersByType.get((Class) entry.getKey());
                if (j52Var2 != null && j52Var2.b()) {
                    for (u42 u42Var2 : (Set) entry.getValue()) {
                        if (!j52Var2.b()) {
                            break;
                        } else if (u42Var2.c()) {
                            a(u42Var2, j52Var2);
                        }
                    }
                }
            }
            return;
        }
        throw new NullPointerException("Object to register must not be null.");
    }

    public String toString() {
        return "[Bus \"" + this.identifier + "\"]";
    }

    public void unregister(Object obj) {
        if (obj != null) {
            this.enforcer.a(this);
            for (Map.Entry entry : this.handlerFinder.b(obj).entrySet()) {
                Class<?> cls = (Class) entry.getKey();
                j52 producerForEventType = getProducerForEventType(cls);
                j52 j52Var = (j52) entry.getValue();
                if (j52Var != null && j52Var.equals(producerForEventType)) {
                    this.producersByType.remove(cls).a();
                } else {
                    throw new IllegalArgumentException("Missing event producer for an annotated method. Is " + obj.getClass() + " registered?");
                }
            }
            for (Map.Entry entry2 : this.handlerFinder.a(obj).entrySet()) {
                Set<u42> handlersForEventType = getHandlersForEventType((Class) entry2.getKey());
                Collection<?> collection = (Collection) entry2.getValue();
                if (handlersForEventType != null && handlersForEventType.containsAll(collection)) {
                    for (u42 u42Var : handlersForEventType) {
                        if (collection.contains(u42Var)) {
                            u42Var.b();
                        }
                    }
                    handlersForEventType.removeAll(collection);
                } else {
                    throw new IllegalArgumentException("Missing event handler for an annotated method. Is " + obj.getClass() + " registered?");
                }
            }
            return;
        }
        throw new NullPointerException("Object to unregister must not be null.");
    }

    public fe0(String str) {
        this(y08.b, str);
    }

    public fe0(y08 y08Var) {
        this(y08Var, "default");
    }

    public fe0(y08 y08Var, String str) {
        this(y08Var, str, g13.a);
    }

    public fe0(y08 y08Var, String str, g13 g13Var) {
        this.handlersByType = new ConcurrentHashMap();
        this.producersByType = new ConcurrentHashMap();
        this.eventsToDispatch = new a();
        this.isDispatching = new b();
        this.flattenHierarchyCache = new ConcurrentHashMap();
        this.enforcer = y08Var;
        this.identifier = str;
        this.handlerFinder = g13Var;
    }
}
