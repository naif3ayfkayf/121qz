/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import manthe.Class1217;
import manthe.Class1297;
import manthe.Class250;
import manthe.Class281;
import manthe.Class968;

public abstract class Class1293
extends Class1297 {
    private Color field_0;
    private Color field_1;
    private List<Class968> field_2 = new ArrayList<Class968>();
    private static Class281[] field_3;

    @Override
    public void a(Class1217 class1217) {
        if (this.b()) {
            if (class1217.c().equals((Object)Class250.LEFT_CLICK)) {
                this.J();
            }
            if (class1217.c().equals((Object)Class250.RIGHT_CLICK)) {
                this.l();
            }
        }
    }

    public void J() {
        Iterator<Class968> iterator = this.field_2.iterator();
        while (iterator.hasNext()) {
            Class968 class968 = iterator.next();
            class968.b();
        }
        return;
    }

    public void l() {
        Iterator<Class968> iterator = this.field_2.iterator();
        while (iterator.hasNext()) {
            Class968 class968 = iterator.next();
            class968.a();
        }
        return;
    }

    public Class1293 c(Class968 class968) {
        this.field_2.add(class968);
        return this;
    }

    public void b(Class968 class968) {
        this.field_2 = new ArrayList<Class968>();
        this.field_2.add(class968);
    }

    public void m() {
        this.field_2.clear();
    }

    public void a(Class968 class968) {
        this.field_2.remove(class968);
    }

    public List<Class968> L() {
        return this.field_2;
    }

    public Color M() {
        return this.field_0;
    }

    public Color K() {
        return this.field_1;
    }

    public void b(Color color) {
        this.field_0 = color;
    }

    public void c(Color color) {
        this.field_1 = color;
    }

    public static void b(Class281[] class281Array) {
        field_3 = class281Array;
    }

    public static Class281[] n() {
        return field_3;
    }

    static {
        if (Class1293.n() != null) {
            Class1293.b(new Class281[4]);
        }
    }
}

