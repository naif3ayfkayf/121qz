/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import a.Class1;
import java.io.File;
import java.io.FileOutputStream;
import manthe.Class1006;
import manthe.Class1266;
import manthe.Class1400;
import manthe.Class192;
import manthe.Class228;
import manthe.Class281;
import manthe.Class467;
import manthe.Class474;
import manthe.Class938;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.tree.ClassNode;

public abstract class Class1196
implements Class474 {
    protected Class field_0;
    protected byte[] field_1;
    protected byte[] field_2;
    private boolean field_3;
    protected ClassNode field_4;
    private static Class281[] field_5;

    public Class1196(Class clazz) {
        if (!Class938.field_6.h()) {
            Class467.f().h().put(clazz.getName(), clazz);
        }
        this.field_0 = clazz;
        this.field_1 = Class1.gcb(clazz);
        this.field_2 = new byte[this.field_1.length];
        System.arraycopy(this.field_1, 0, this.field_2, 0, this.field_1.length);
        ClassReader classReader = new ClassReader(this.field_1);
        this.field_4 = new ClassNode();
        classReader.accept(this.field_4, 0);
    }

    @Override
    public abstract void c();

    @Override
    public void d() {
    }

    public void h() {
        int n = 3;
        if (Class192.c() >= 23) {
            n = 2;
        }
        ClassWriter classWriter = new ClassWriter(n);
        this.field_4.accept(classWriter);
        this.field_2 = classWriter.toByteArray();
    }

    public void a(String string) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(string));
            fileOutputStream.write(this.field_2);
            fileOutputStream.close();
        }
        catch (Exception exception) {
            Class938.a(exception);
        }
    }

    @Override
    public void a() {
        this.h();
        int n = Class1.scb(this.field_0, this.field_2);
    }

    @Override
    public void b() {
        Class1.scb(this.field_0, this.field_1);
    }

    @Override
    public boolean e() {
        return this.field_3;
    }

    @Override
    public Class f() {
        return this.field_0;
    }

    public void a(Class228 class228, Class clazz, Class1400 ... class1400Array) {
        Class1266 class1266 = new Class1266(0, clazz, this.field_4, new Class1006(class228.d(), class228.b()), class228.c(), class1400Array);
        class1266.a();
        class1266.b();
    }

    public void b(Class228 class228, Class clazz, Class1400 ... class1400Array) {
        Class1266 class1266 = new Class1266(-1, clazz, this.field_4, new Class1006(class228.d(), class228.b()), class228.c(), class1400Array);
        class1266.a();
        class1266.b();
    }

    public static void b(Class281[] class281Array) {
        field_5 = class281Array;
    }

    public static Class281[] g() {
        return field_5;
    }

    static {
        if (Class1196.g() != null) {
            Class1196.b(new Class281[4]);
        }
    }
}

