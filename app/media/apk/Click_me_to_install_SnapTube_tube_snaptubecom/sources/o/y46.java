package o;
/* loaded from: classes5.dex */
public final class y46 implements x46 {
    public static final x46 g = new a();
    public long a;
    public x46 b;
    public boolean c;
    public long d;
    public long e;
    public x46 f;

    public void a() {
        while (true) {
            synchronized (this) {
                try {
                    long j = this.d;
                    long j2 = this.e;
                    x46 x46Var = this.f;
                    int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    if (i == 0 && j2 == 0 && x46Var == null) {
                        this.c = false;
                        return;
                    }
                    this.d = 0L;
                    this.e = 0L;
                    this.f = null;
                    long j3 = this.a;
                    if (j3 != Long.MAX_VALUE) {
                        long j4 = j3 + j;
                        if (j4 >= 0 && j4 != Long.MAX_VALUE) {
                            j3 = j4 - j2;
                            if (j3 >= 0) {
                                this.a = j3;
                            } else {
                                throw new IllegalStateException("more produced than requested");
                            }
                        } else {
                            this.a = Long.MAX_VALUE;
                            j3 = Long.MAX_VALUE;
                        }
                    }
                    if (x46Var != null) {
                        if (x46Var == g) {
                            this.b = null;
                        } else {
                            this.b = x46Var;
                            x46Var.request(j3);
                        }
                    } else {
                        x46 x46Var2 = this.b;
                        if (x46Var2 != null && i != 0) {
                            x46Var2.request(j);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void b(long j) {
        if (j > 0) {
            synchronized (this) {
                try {
                    if (this.c) {
                        this.e += j;
                        return;
                    }
                    this.c = true;
                    try {
                        long j2 = this.a;
                        if (j2 != Long.MAX_VALUE) {
                            long j3 = j2 - j;
                            if (j3 >= 0) {
                                this.a = j3;
                            } else {
                                throw new IllegalStateException("more items arrived than were requested");
                            }
                        }
                        a();
                        return;
                    } catch (Throwable th) {
                        synchronized (this) {
                            this.c = false;
                            throw th;
                        }
                    }
                } finally {
                }
            }
        }
        throw new IllegalArgumentException("n > 0 required");
    }

    public void c(x46 x46Var) {
        synchronized (this) {
            try {
                if (this.c) {
                    if (x46Var == null) {
                        x46Var = g;
                    }
                    this.f = x46Var;
                    return;
                }
                this.c = true;
                try {
                    this.b = x46Var;
                    if (x46Var != null) {
                        x46Var.request(this.a);
                    }
                    a();
                } catch (Throwable th) {
                    synchronized (this) {
                        this.c = false;
                        throw th;
                    }
                }
            } finally {
            }
        }
    }

    @Override // o.x46
    public void request(long j) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i >= 0) {
            if (i == 0) {
                return;
            }
            synchronized (this) {
                try {
                    if (this.c) {
                        this.d += j;
                        return;
                    }
                    this.c = true;
                    try {
                        long j2 = this.a + j;
                        if (j2 < 0) {
                            j2 = Long.MAX_VALUE;
                        }
                        this.a = j2;
                        x46 x46Var = this.b;
                        if (x46Var != null) {
                            x46Var.request(j);
                        }
                        a();
                        return;
                    } catch (Throwable th) {
                        synchronized (this) {
                            this.c = false;
                            throw th;
                        }
                    }
                } finally {
                }
            }
        }
        throw new IllegalArgumentException("n >= 0 required");
    }

    /* loaded from: classes5.dex */
    public static class a implements x46 {
        @Override // o.x46
        public void request(long j) {
        }
    }
}
