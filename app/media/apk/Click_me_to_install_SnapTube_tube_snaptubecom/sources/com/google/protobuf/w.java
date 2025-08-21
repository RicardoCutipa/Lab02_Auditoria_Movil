package com.google.protobuf;

import com.google.protobuf.s;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import o.q14;
import o.qd8;
import o.s36;
/* loaded from: classes2.dex */
public abstract class w {
    private static final w FULL_INSTANCE = new b();
    private static final w LITE_INSTANCE = new c();

    /* loaded from: classes2.dex */
    public static final class b extends w {
        private static final Class<?> UNMODIFIABLE_LIST_CLASS = Collections.unmodifiableList(Collections.emptyList()).getClass();

        private b() {
            super();
        }

        public static <E> List<E> getList(Object obj, long j) {
            return (List) o0.getObject(obj, j);
        }

        @Override // com.google.protobuf.w
        public void makeImmutableListAt(Object obj, long j) {
            Object unmodifiableList;
            List list = (List) o0.getObject(obj, j);
            if (list instanceof q14) {
                unmodifiableList = ((q14) list).getUnmodifiableView();
            } else if (UNMODIFIABLE_LIST_CLASS.isAssignableFrom(list.getClass())) {
                return;
            } else {
                if ((list instanceof s36) && (list instanceof s.i)) {
                    s.i iVar = (s.i) list;
                    if (iVar.isModifiable()) {
                        iVar.makeImmutable();
                        return;
                    }
                    return;
                }
                unmodifiableList = Collections.unmodifiableList(list);
            }
            o0.putObject(obj, j, unmodifiableList);
        }

        @Override // com.google.protobuf.w
        public <E> void mergeListsAt(Object obj, Object obj2, long j) {
            List list = getList(obj2, j);
            List mutableListAt = mutableListAt(obj, j, list.size());
            int size = mutableListAt.size();
            int size2 = list.size();
            if (size > 0 && size2 > 0) {
                mutableListAt.addAll(list);
            }
            if (size > 0) {
                list = mutableListAt;
            }
            o0.putObject(obj, j, list);
        }

        @Override // com.google.protobuf.w
        public <L> List<L> mutableListAt(Object obj, long j) {
            return mutableListAt(obj, j, 10);
        }

        /* JADX WARN: Multi-variable type inference failed */
        private static <L> List<L> mutableListAt(Object obj, long j, int i) {
            v vVar;
            List<L> arrayList;
            List<L> list = getList(obj, j);
            if (list.isEmpty()) {
                if (list instanceof q14) {
                    arrayList = new v(i);
                } else if ((list instanceof s36) && (list instanceof s.i)) {
                    arrayList = ((s.i) list).mutableCopyWithCapacity(i);
                } else {
                    arrayList = new ArrayList<>(i);
                }
                o0.putObject(obj, j, arrayList);
                return arrayList;
            }
            if (UNMODIFIABLE_LIST_CLASS.isAssignableFrom(list.getClass())) {
                ArrayList arrayList2 = new ArrayList(list.size() + i);
                arrayList2.addAll(list);
                o0.putObject(obj, j, arrayList2);
                vVar = arrayList2;
            } else if (list instanceof qd8) {
                v vVar2 = new v(list.size() + i);
                vVar2.addAll((qd8) list);
                o0.putObject(obj, j, vVar2);
                vVar = vVar2;
            } else if ((list instanceof s36) && (list instanceof s.i)) {
                s.i iVar = (s.i) list;
                if (iVar.isModifiable()) {
                    return list;
                }
                s.i mutableCopyWithCapacity = iVar.mutableCopyWithCapacity(list.size() + i);
                o0.putObject(obj, j, mutableCopyWithCapacity);
                return mutableCopyWithCapacity;
            } else {
                return list;
            }
            return vVar;
        }
    }

    /* loaded from: classes2.dex */
    public static final class c extends w {
        private c() {
            super();
        }

        public static <E> s.i getProtobufList(Object obj, long j) {
            return (s.i) o0.getObject(obj, j);
        }

        @Override // com.google.protobuf.w
        public void makeImmutableListAt(Object obj, long j) {
            getProtobufList(obj, j).makeImmutable();
        }

        @Override // com.google.protobuf.w
        public <E> void mergeListsAt(Object obj, Object obj2, long j) {
            s.i protobufList = getProtobufList(obj, j);
            s.i protobufList2 = getProtobufList(obj2, j);
            int size = protobufList.size();
            int size2 = protobufList2.size();
            if (size > 0 && size2 > 0) {
                if (!protobufList.isModifiable()) {
                    protobufList = protobufList.mutableCopyWithCapacity(size2 + size);
                }
                protobufList.addAll(protobufList2);
            }
            if (size > 0) {
                protobufList2 = protobufList;
            }
            o0.putObject(obj, j, protobufList2);
        }

        @Override // com.google.protobuf.w
        public <L> List<L> mutableListAt(Object obj, long j) {
            int i;
            s.i protobufList = getProtobufList(obj, j);
            if (!protobufList.isModifiable()) {
                int size = protobufList.size();
                if (size == 0) {
                    i = 10;
                } else {
                    i = size * 2;
                }
                s.i mutableCopyWithCapacity = protobufList.mutableCopyWithCapacity(i);
                o0.putObject(obj, j, mutableCopyWithCapacity);
                return mutableCopyWithCapacity;
            }
            return protobufList;
        }
    }

    private w() {
    }

    public static w full() {
        return FULL_INSTANCE;
    }

    public static w lite() {
        return LITE_INSTANCE;
    }

    public abstract void makeImmutableListAt(Object obj, long j);

    public abstract <L> void mergeListsAt(Object obj, Object obj2, long j);

    public abstract <L> List<L> mutableListAt(Object obj, long j);
}
