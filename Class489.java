/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import a.Class1;
import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class1146;
import manthe.Class228;
import manthe.Class64;

public class Class489 {
    protected Class field_0;
    private static int field_1;

    public Class489(String string) {
        this.field_0 = Class1.gc(string);
        Class1146.field_0.add(this);
    }

    public Class489(Class clazz) {
        this.field_0 = clazz;
        Class1146.field_0.add(this);
    }

    protected Class228 method_0(String string, boolean bl, Class clazz, Class ... classArray) {
        return new Class228(this.field_0, string, bl, false, clazz, classArray);
    }

    protected Class228 method_1(Class clazz, String string, boolean bl, Class clazz2, Class ... classArray) {
        return new Class228(clazz, string, bl, false, clazz2, classArray);
    }

    protected Class228 method_2(String string, boolean bl, String string2) {
        return new Class228(this.field_0, string, bl, false, string2);
    }

    protected Class228 method_3(String string, boolean bl, Class clazz, Class ... classArray) {
        return new Class228(this.field_0, string, bl, true, clazz, classArray);
    }

    protected Class228 method_4(Class clazz, String string, boolean bl, Class clazz2, Class ... classArray) {
        return new Class228(clazz, string, bl, true, clazz2, classArray);
    }

    protected Class64 method_5(String string, boolean bl, Class clazz) {
        return new Class64(this.field_0, string, bl, false, clazz);
    }

    protected Class64 method_6(String string, boolean bl, String string2) {
        return new Class64(this.field_0, string, bl, false, string2);
    }

    protected Class64 method_7(String string, boolean bl, Class clazz) {
        return new Class64(this.field_0, string, bl, true, clazz);
    }

    protected Class64 method_8(Class clazz, String string, boolean bl, Class clazz2) {
        return new Class64(clazz, string, bl, true, clazz2);
    }

    protected Class64 method_9(String string, boolean bl, String string2) {
        return new Class64(this.field_0, string, bl, true, string2);
    }

    public Class c() {
        return this.field_0;
    }

    public static void b(int n) {
        field_1 = n;
    }

    public static int b() {
        return field_1;
    }

    public static int a() {
        int n = Class489.b();
        if (n == 0) {
            return 68;
        }
        return 0;
    }

    private static CodeAttribute$RuntimeCopyException method_10(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (Class489.b() == 0) {
            Class489.b(6);
        }
    }
}

