/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import a.Class1;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import javassist.ByteArrayClassPath;
import javassist.CannotCompileException;
import javassist.ClassPath;
import javassist.ClassPool;
import javassist.CtClass;
import javassist.CtMethod;
import javassist.LoaderClassPath;
import javassist.NotFoundException;
import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class1196;
import manthe.Class228;
import manthe.Class270;
import manthe.Class281;
import manthe.Class467;
import manthe.Class474;
import manthe.Class938;

public abstract class Class1179
implements Class474 {
    static ClassPool field_0 = ClassPool.getDefault();
    static List<Class> field_1 = new ArrayList<Class>();
    static int field_2 = 0;
    protected Class field_3;
    protected byte[] field_4;
    protected byte[] field_5;
    private CtClass field_6;
    private boolean field_7;

    public Class1179(Class clazz) {
        this.field_3 = clazz;
        Class281[] class281Array = Class1196.g();
        this.field_4 = Class1.gcb(clazz);
        if (class281Array == null) {
            if (!Class938.field_6.h()) {
                Class467.f().h().put(clazz.getName(), clazz);
            }
            this.h();
            this.field_6.defrost();
            Class1179.a(new LoaderClassPath(clazz.getClassLoader()), clazz);
        }
        if (Class281.b()) {
            Class1196.b(new Class281[1]);
        }
    }

    public static void a(ClassPath classPath, Class clazz) {
        if (field_1.contains(clazz)) {
            return;
        }
        field_1.add(clazz);
        field_0.insertClassPath(classPath);
    }

    public static void b(Class clazz) {
        if (clazz == null) {
            return;
        }
        if (field_1.contains(clazz)) {
            return;
        }
        Class1179.a(new ByteArrayClassPath(clazz.getName(), Class1.gcb(clazz)), clazz);
        if (clazz.getSuperclass() != null && clazz.getSuperclass() != Object.class) {
            Class1179.b(clazz.getSuperclass());
        }
    }

    public static void a(Class clazz) {
        if (clazz == null) {
            return;
        }
        if (field_1.contains(clazz)) {
            return;
        }
        Class1179.a(new ByteArrayClassPath(clazz.getName(), Class1.gcb(clazz)), clazz);
        if (clazz.getSuperclass() != null && clazz.getSuperclass() != Object.class) {
            Class1179.a(clazz.getSuperclass());
        }
    }

    public static void c(Class clazz) {
        if (!Class938.field_6.h()) {
            Class1.gcb(clazz);
            String string = clazz.getName();
            Set set = Class467.f().g();
            set.remove(string);
            Class467.f().h().put(string, clazz);
            if (clazz.getSuperclass() != null && clazz.getSuperclass() != Object.class) {
                Class1179.c(clazz.getSuperclass());
            }
        }
    }

    @Override
    public abstract void c();

    public void a(String string) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(string));
            fileOutputStream.write(this.field_5);
            fileOutputStream.close();
        }
        catch (Exception exception) {
            Class938.a(exception);
        }
    }

    public void g() {
    }

    @Override
    public boolean e() {
        return this.field_7;
    }

    @Override
    public void a() {
        int n;
        Class281[] class281Array = Class1196.g();
        Class1179 class1179 = this;
        if (class281Array == null) {
            if (class1179.field_5 == null) {
                return;
            }
            class1179 = this;
        }
        if ((n = Class1.scb(class1179.field_3, this.field_5)) != 0) {
            // empty if block
        }
        if (n == 0) {
            this.field_7 = true;
        }
    }

    @Override
    public void b() {
        int n = Class1.scb(this.field_3, this.field_4);
    }

    @Override
    public Class f() {
        return this.field_3;
    }

    public CtClass h() {
        try {
            this.field_6 = field_0.makeClass(new ByteArrayInputStream(this.field_4), false);
            return this.field_6;
        }
        catch (IOException iOException) {
            Class938.a(iOException);
            return null;
        }
    }

    public CtClass d(Class clazz) {
        try {
            return field_0.get(clazz.getName());
        }
        catch (NotFoundException notFoundException) {
            Class938.a(notFoundException);
            return null;
        }
    }

    public String a(Class clazz, String string, String string2, String string3, String string4) {
        String string5 = clazz.getName() + " " + string + " = new " + clazz.getName() + "(" + string2 + ");\n";
        string5 = string5 + "if(" + string + ".fire()) { return " + string3 + "; } " + string4;
        string5 = "{ " + string5 + " }";
        Class281[] class281Array = Class1196.g();
        if (class281Array != null) {
            Class281.b(!Class281.b());
        }
        return string5;
    }

    public CtMethod b(Class228 class228) {
        try {
            return this.field_6.getMethod(class228.d(), class228.b());
        }
        catch (NotFoundException notFoundException) {
            Class938.a(notFoundException);
            return null;
        }
    }

    public String a(CtMethod ctMethod, Class clazz, String string, boolean bl, String string2, String string3) {
        Class1179.c(clazz);
        Class1179.a(clazz);
        String string4 = "";
        try {
            string4 = "event" + ++field_2;
            string3 = string3.replace("$event", string4);
            ctMethod.addLocalVariable(string4, this.d(clazz));
            String string5 = this.a(clazz, string4, string, string2, string3);
            if (bl) {
                ctMethod.insertBefore(string5);
            } else {
                ctMethod.insertAfter(string5);
            }
        }
        catch (CannotCompileException cannotCompileException) {
            Class938.a(cannotCompileException);
        }
        this.field_6.defrost();
        return string4;
    }

    public void a(Class270 class270) {
        Class1179.c(class270.e());
        Class1179.a(class270.e());
        try {
            CtMethod ctMethod = this.b(class270.a());
            if (class270.c()) {
                ctMethod.insertBefore(class270.b());
            } else {
                ctMethod.insertAfter(class270.b());
            }
        }
        catch (CannotCompileException cannotCompileException) {
            Class938.a(cannotCompileException);
        }
        this.field_6.defrost();
    }

    public void c(Class228 class228) {
        CtMethod ctMethod = this.b(class228);
        try {
            ctMethod.insertBefore("System.out.println(\"test\");");
        }
        catch (CannotCompileException cannotCompileException) {
            Class938.a(cannotCompileException);
        }
    }

    public String b(CtMethod ctMethod, Class clazz, String string, String string2, String string3) {
        return this.a(ctMethod, clazz, string, true, string2, string3);
    }

    public String a(CtMethod ctMethod, Class clazz, String string, String string2, String string3) {
        return this.a(ctMethod, clazz, string, false, string2, string3);
    }

    public String a(Class228 class228, Class clazz, String string) {
        return this.b(this.b(class228), clazz, string, "", "");
    }

    public String b(Class228 class228, Class clazz, String string) {
        return this.a(this.b(class228), clazz, string, "", "");
    }

    public String b(Class228 class228, Class clazz, String string, String string2) {
        return this.b(this.b(class228), clazz, string, string2, "");
    }

    public String a(Class228 class228, Class clazz, String string, String string2) {
        return this.a(this.b(class228), clazz, string, string2, "");
    }

    public String b(Class228 class228, Class clazz, String string, String string2, String string3) {
        return this.b(this.b(class228), clazz, string, string2, string3);
    }

    public String a(Class228 class228, Class clazz, String string, String string2, String string3) {
        return this.a(this.b(class228), clazz, string, string2, string3);
    }

    public void a(Class228 class228) {
        try {
            CtClass ctClass = ClassPool.getDefault().get("java.lang.Exception");
            this.b(class228).addCatch("{ return; }", ctClass);
        }
        catch (Exception exception) {
            Class938.a(exception);
        }
    }

    @Override
    public void d() {
        try {
            this.field_5 = this.field_6.toBytecode();
        }
        catch (Exception exception) {
            Class938.a(exception);
        }
    }

    private static CodeAttribute$RuntimeCopyException method_0(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }
}

