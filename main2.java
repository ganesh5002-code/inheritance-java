class animal {
    void eat() {
        System.out.println("eat ... animal ... eat");
    }
}

class Lion extends animal {
    void roar() {
        System.out.println("roar ... lion ... roar");
    }
}

class BabyLion extends Lion {
    void weep() {
        System.out.println("weep ... babylion ... weep");
    }
}

class main2 {
    public static void main(String[] args) {
        BabyLion obj = new BabyLion();
        obj.eat();
        obj.roar();
        obj.weep();
    }
}