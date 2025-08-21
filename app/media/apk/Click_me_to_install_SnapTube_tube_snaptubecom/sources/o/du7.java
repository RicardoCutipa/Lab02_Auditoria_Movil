package o;

import android.util.SparseArray;
import java.util.concurrent.locks.ReentrantReadWriteLock;
/* loaded from: classes3.dex */
public final class du7 extends SparseArray {
    public ReentrantReadWriteLock a = new ReentrantReadWriteLock();

    @Override // android.util.SparseArray
    public void append(int i, Object obj) {
        ReentrantReadWriteLock.WriteLock writeLock = this.a.writeLock();
        writeLock.lock();
        try {
            super.append(i, obj);
            dd8 dd8Var = dd8.a;
        } finally {
            writeLock.unlock();
        }
    }

    @Override // android.util.SparseArray
    public void clear() {
        ReentrantReadWriteLock.WriteLock writeLock = this.a.writeLock();
        writeLock.lock();
        try {
            super.clear();
            dd8 dd8Var = dd8.a;
        } finally {
            writeLock.unlock();
        }
    }

    @Override // android.util.SparseArray
    public void delete(int i) {
        ReentrantReadWriteLock.WriteLock writeLock = this.a.writeLock();
        writeLock.lock();
        try {
            super.delete(i);
            dd8 dd8Var = dd8.a;
        } finally {
            writeLock.unlock();
        }
    }

    @Override // android.util.SparseArray
    public Object get(int i) {
        ReentrantReadWriteLock.ReadLock readLock = this.a.readLock();
        readLock.lock();
        try {
            return super.get(i);
        } finally {
            readLock.unlock();
        }
    }

    @Override // android.util.SparseArray
    public int indexOfKey(int i) {
        ReentrantReadWriteLock.ReadLock readLock = this.a.readLock();
        readLock.lock();
        try {
            return super.indexOfKey(i);
        } finally {
            readLock.unlock();
        }
    }

    @Override // android.util.SparseArray
    public int indexOfValue(Object obj) {
        ReentrantReadWriteLock.ReadLock readLock = this.a.readLock();
        readLock.lock();
        try {
            return super.indexOfValue(obj);
        } finally {
            readLock.unlock();
        }
    }

    @Override // android.util.SparseArray
    public int keyAt(int i) {
        ReentrantReadWriteLock.ReadLock readLock = this.a.readLock();
        readLock.lock();
        try {
            return super.keyAt(i);
        } finally {
            readLock.unlock();
        }
    }

    @Override // android.util.SparseArray
    public void put(int i, Object obj) {
        ReentrantReadWriteLock.WriteLock writeLock = this.a.writeLock();
        writeLock.lock();
        try {
            super.put(i, obj);
            dd8 dd8Var = dd8.a;
        } finally {
            writeLock.unlock();
        }
    }

    @Override // android.util.SparseArray
    public void remove(int i) {
        ReentrantReadWriteLock.WriteLock writeLock = this.a.writeLock();
        writeLock.lock();
        try {
            super.remove(i);
            dd8 dd8Var = dd8.a;
        } finally {
            writeLock.unlock();
        }
    }

    @Override // android.util.SparseArray
    public void removeAt(int i) {
        ReentrantReadWriteLock.WriteLock writeLock = this.a.writeLock();
        writeLock.lock();
        try {
            super.removeAt(i);
            dd8 dd8Var = dd8.a;
        } finally {
            writeLock.unlock();
        }
    }

    @Override // android.util.SparseArray
    public void removeAtRange(int i, int i2) {
        ReentrantReadWriteLock.WriteLock writeLock = this.a.writeLock();
        writeLock.lock();
        try {
            super.removeAtRange(i, i2);
            dd8 dd8Var = dd8.a;
        } finally {
            writeLock.unlock();
        }
    }

    @Override // android.util.SparseArray
    public void setValueAt(int i, Object obj) {
        ReentrantReadWriteLock.WriteLock writeLock = this.a.writeLock();
        writeLock.lock();
        try {
            super.setValueAt(i, obj);
            dd8 dd8Var = dd8.a;
        } finally {
            writeLock.unlock();
        }
    }

    @Override // android.util.SparseArray
    public int size() {
        ReentrantReadWriteLock.ReadLock readLock = this.a.readLock();
        readLock.lock();
        try {
            return super.size();
        } finally {
            readLock.unlock();
        }
    }

    @Override // android.util.SparseArray
    public Object valueAt(int i) {
        ReentrantReadWriteLock.ReadLock readLock = this.a.readLock();
        readLock.lock();
        try {
            return super.valueAt(i);
        } finally {
            readLock.unlock();
        }
    }

    @Override // android.util.SparseArray
    public SparseArray clone() {
        ReentrantReadWriteLock.WriteLock writeLock = this.a.writeLock();
        writeLock.lock();
        try {
            SparseArray clone = super.clone();
            cr3.e(clone, "super.clone()");
            return clone;
        } finally {
            writeLock.unlock();
        }
    }

    @Override // android.util.SparseArray
    public Object get(int i, Object obj) {
        ReentrantReadWriteLock.ReadLock readLock = this.a.readLock();
        readLock.lock();
        try {
            return super.get(i, obj);
        } finally {
            readLock.unlock();
        }
    }
}
