package com.SofiaMiguel9.projeto.view;

public abstract class Viewer<T> {
    private final T model;

    public Viewer(T model) {
        this.model = model;
    }

}
