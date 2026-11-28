/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.Class1405;
import manthe.Class280;
import manthe.Class341;
import manthe.Class351;
import manthe.Class404;
import manthe.Class784;
import manthe.Class938;

public class Class789
extends Class784 {
    private final Class351 field_0;
    private final Class404 field_1;
    private final Class341 field_2;
    private final double field_3;
    private float field_4;
    private float field_5;
    private float field_6;

    public Class789(Class280 class280, Class351 class351, Class404 class404, Class341 class341, double d3, float f10, float f11, float f12) {
        super(class280);
        this.field_0 = class351;
        this.field_1 = class404;
        this.field_2 = class341;
        this.field_3 = d3;
        this.field_4 = f10;
        this.field_5 = f11;
        this.field_6 = f12;
    }

    @Override
    public boolean fire() {
        Iterator<Class1405> iterator = Class938.field_6.H().e().iterator();
        while (iterator.hasNext()) {
            Class1405 class1405 = iterator.next();
            if (!class1405.N()) continue;
            class1405.a(this);
        }
        return this.d();
    }

    public Class351 getRenderer() {
        return this.field_0;
    }

    public Class404 getEntity() {
        return this.field_1;
    }

    public Class341 getBlock() {
        return this.field_2;
    }

    public double getPartial() {
        return this.field_3;
    }

    public float getRed() {
        return this.field_4;
    }

    public void setRed(float f10) {
        this.field_4 = f10;
    }

    public float getGreen() {
        return this.field_5;
    }

    public void setGreen(float f10) {
        this.field_5 = f10;
    }

    public float getBlue() {
        return this.field_6;
    }

    public void setBlue(float f10) {
        this.field_6 = f10;
    }
}

