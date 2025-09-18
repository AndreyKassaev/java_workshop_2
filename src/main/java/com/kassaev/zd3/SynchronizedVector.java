package com.kassaev.zd3;

public class SynchronizedVector implements Vector {
    private final Vector delegate;

    public SynchronizedVector(Vector delegate) {
        this.delegate = delegate;
    }

    @Override
    public synchronized int size() {
        return delegate.size();
    }

    @Override
    public synchronized double get(int index) {
        return delegate.get(index);
    }

    @Override
    public synchronized void set(int index, double value) {
        delegate.set(index, value);
    }

    @Override
    public synchronized String toString() {
        return delegate.toString();
    }

    @Override
    public synchronized boolean equals(Object o) {
        return delegate.equals(o);
    }

    @Override
    public synchronized int hashCode() {
        return delegate.hashCode();
    }
}

