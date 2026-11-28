/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import a.Class1;
import javassist.CtClass;
import javassist.CtMethod;
import manthe.Class1179;
import manthe.Class1442;
import manthe.Class15;
import manthe.Class192;
import manthe.Class228;
import manthe.Class730;
import manthe.Class747;
import manthe.Class762;
import manthe.Class938;

public class Class1149
extends Class1179 {
    private String field_0;
    private String field_1;
    private String field_2;
    private String field_3;
    private String field_4;
    private CtClass field_5;
    private Class228 field_6 = null;
    private Class228 field_7 = null;

    public Class1149(Class clazz) {
        super(clazz);
    }

    private void method_0() {
        this.field_6 = Class192.c() >= 15 ? Class938.field_6.M().field_11.field_3 : Class938.field_6.M().field_56.field_12;
        this.field_7 = Class938.field_6.M().field_7.field_72;
        this.field_0 = Class938.field_6.M().field_23.field_1.a();
        this.field_4 = Class938.field_6.M().field_23.field_1.c();
        this.field_1 = Class938.field_6.M().field_7.field_7.a();
        this.field_2 = Class938.field_6.M().field_7.field_8.a();
        this.field_3 = Class938.field_6.M().field_7.field_9.a();
        this.field_5 = this.d(Class15.field_182);
        String string = Class762.class.getName();
        CtMethod ctMethod = this.b(this.field_6);
        this.a(this.field_6, Class730.class, "$0");
        this.b(this.field_6, Class747.class, "$0");
        boolean bl = Class938.field_6.h();
        if (bl && Class1.gc("aaa") == null) {
            bl = false;
        }
        boolean bl2 = bl;
        try {
            CtClass ctClass = this.d(Class15.field_2);
            ctMethod.instrument(new Class1442(this, bl2, ctClass, string));
        }
        catch (Exception exception) {
            Class938.a(exception);
        }
    }

    @Override
    public void c() {
        this.method_0();
    }

    static String method_1(Class1149 class1149) {
        return class1149.field_1;
    }

    static String method_2(Class1149 class1149) {
        return class1149.field_2;
    }

    static String method_3(Class1149 class1149) {
        return class1149.field_3;
    }

    static String method_4(Class1149 class1149) {
        return class1149.field_0;
    }

    static String method_5(Class1149 class1149) {
        return class1149.field_4;
    }

    static CtClass method_6(Class1149 class1149) {
        return class1149.field_5;
    }
}

