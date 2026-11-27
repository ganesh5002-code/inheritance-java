class Parent {
    void naming(String name) {
        System.out.println("Name: " + name);
    }
}

class Child extends Parent {
    
    void age(int age) {
        System.out.println("The age is " + age);
    }
}

class main {
    public static void main(String[] args) {
        Child s = new Child();
        s.naming("Aadish");
        s.age(14);
    }
}