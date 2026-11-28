/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import manthe.Class1006;
import manthe.Class1400;
import manthe.Class1437;
import manthe.Class938;
import org.objectweb.asm.Label;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.LineNumberNode;
import org.objectweb.asm.tree.LocalVariableNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TypeInsnNode;
import org.objectweb.asm.tree.VarInsnNode;

public class Class1266 {
    private Class field_0;
    private ClassNode field_1;
    private MethodNode field_2;
    private List<Class1400> field_3 = new ArrayList<Class1400>();
    private LabelNode field_4 = new LabelNode(new Label());
    private boolean field_5;
    private Class1400 field_6;
    private Class field_7;
    private int field_8;
    private InsnList field_9;
    private boolean field_10;
    private String field_11;
    private int field_12;
    private String field_13;
    private static String field_14;
    private static int field_15;
    private boolean field_16;
    private static int[] field_17;

    public Class1266(int n, Class clazz, ClassNode classNode, Class1006 class1006, boolean bl, Class1400 ... class1400Array) {
        for (MethodNode methodNode : classNode.methods) {
            if (!class1006.a(methodNode.name, methodNode.desc)) continue;
            this.field_2 = methodNode;
        }
        if (this.field_2 == null) {
            Class938.a("Couldnt find method node");
        }
        this.field_8 = n;
        this.field_0 = clazz;
        this.field_1 = classNode;
        Class1400[] class1400Array2 = class1400Array;
        int n6 = class1400Array2.length;
        int n10 = 0;
        while (true) {
            if (n10 >= n6) {
                this.field_16 = bl;
                return;
            }
            Class1400 class1400 = class1400Array2[n10];
            class1400.a(classNode, this.field_2);
            this.field_3.add(class1400);
            ++n10;
        }
    }

    public void a() {
        this.field_13 = this.field_0.getName().replace(".", "/");
        if (this.field_8 == 0) {
            for (Class1400 object22 : this.field_3) {
                if (!(object22 instanceof Class1437)) continue;
                ((Class1437)object22).method_0(this.field_4);
            }
        }
        InsnList insnList = new InsnList();
        LabelNode labelNode = new LabelNode(new Label());
        this.field_12 = ++this.field_2.maxLocals;
        TypeInsnNode typeInsnNode = new TypeInsnNode(187, this.field_13);
        InsnNode insnNode = new InsnNode(89);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("(");
        for (Class1400 class1400 : this.field_3) {
            stringBuilder.append(class1400.c());
        }
        stringBuilder.append(")V");
        MethodInsnNode methodInsnNode = new MethodInsnNode(183, this.field_13, "<init>", stringBuilder.toString(), false);
        VarInsnNode varInsnNode = new VarInsnNode(58, this.field_12);
        VarInsnNode varInsnNode2 = new VarInsnNode(25, this.field_12);
        MethodInsnNode methodInsnNode2 = new MethodInsnNode(182, this.field_13, field_14, "()Z", false);
        insnList.add(this.field_4);
        if (this.field_8 == 0 && !this.field_16) {
            for (LocalVariableNode localVariableNode : this.field_2.localVariables) {
                if (localVariableNode.index != 0) continue;
                localVariableNode.start = this.field_4;
            }
        }
        insnList.add(typeInsnNode);
        insnList.add(insnNode);
        Iterator<Object> iterator = this.field_3.iterator();
        while (true) {
            if (!iterator.hasNext()) {
                insnList.add(methodInsnNode);
                insnList.add(methodInsnNode2);
                this.field_9 = insnList;
                return;
            }
            Class1400 class1400 = (Class1400)iterator.next();
            insnList.add(class1400.e());
        }
    }

    public Class1266 b() {
        if (this.field_8 == 0) {
            for (AbstractInsnNode abstractInsnNode : this.field_2.instructions) {
                if (!(abstractInsnNode instanceof LabelNode)) continue;
                this.field_2.instructions.insertBefore(abstractInsnNode, this.field_9);
            }
        } else if (this.field_8 == -1) {
            Iterator iterator = this.field_2.instructions.iterator();
            while (iterator.hasNext()) {
                iterator.next();
                if (iterator.hasNext()) continue;
                while (iterator.hasPrevious()) {
                    AbstractInsnNode abstractInsnNode = (AbstractInsnNode)iterator.previous();
                    if (!(abstractInsnNode instanceof LineNumberNode)) continue;
                    this.field_2.instructions.insertBefore(abstractInsnNode, this.field_9);
                    return this;
                }
            }
        } else {
            for (AbstractInsnNode abstractInsnNode : this.field_2.instructions) {
                if (!(abstractInsnNode instanceof LineNumberNode)) continue;
                LineNumberNode lineNumberNode = (LineNumberNode)abstractInsnNode;
                if (lineNumberNode.line != this.field_8) continue;
                this.field_2.instructions.insertBefore((AbstractInsnNode)lineNumberNode, this.field_9);
                return this;
            }
        }
        return this;
    }

    public static int b(String string) {
        switch (string) {
            case "D": {
                return 24;
            }
            case "I": {
                return 21;
            }
            case "F": {
                return 23;
            }
            case "Z": {
                return 21;
            }
            case "J": {
                return 22;
            }
        }
        return 25;
    }

    public static int d(String string) {
        switch (string) {
            case "D": {
                return 57;
            }
            case "I": {
                return 21;
            }
            case "F": {
                return 56;
            }
            case "Z": {
                return 54;
            }
            case "J": {
                return 55;
            }
        }
        return 58;
    }

    public static int c(String string) {
        int n = string.indexOf(")") + 1;
        switch (string = string.substring(n, n + 1)) {
            case "I": 
            case "Z": {
                return 172;
            }
            case "F": {
                return 174;
            }
            case "D": {
                return 175;
            }
            case "V": {
                return 177;
            }
            case "J": {
                return 173;
            }
        }
        return 176;
    }

    public static String e(String string) {
        int n = string.indexOf(")") + 1;
        string = string.substring(n, n + 1);
        return string;
    }

    public static List<String> a(String string) {
        ArrayList<String> arrayList = new ArrayList<String>();
        char[] cArray = string.toCharArray();
        for (int i = 0; i < cArray.length; ++i) {
            char c2 = cArray[i];
            if (c2 == '(') continue;
            if (c2 == ')') break;
            if (c2 == 'L') {
                String string2 = "";
                while ((c2 = cArray[i++]) != ';') {
                    string2 = string2 + c2;
                }
                --i;
                arrayList.add(string2);
                continue;
            }
            arrayList.add(Character.toString(c2));
        }
        return arrayList;
    }

    static {
        field_15 = 1;
        field_14 = "fire";
        Class1266.b(new int[5]);
    }

    public static void b(int[] nArray) {
        field_17 = nArray;
    }

    public static int[] c() {
        return field_17;
    }
}

