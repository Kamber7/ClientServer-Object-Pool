package org.example.semestr4newlaba;

public class Main {
    public void main(String[] args) {
        abstract class Animal {

            private String name;

            public Animal(String name) {
                this.name = name;
            }

            public String getName() {
                return name;
            }

            // Абстрактный метод, который должен быть переопределен в подклассах
            public abstract void speak();
        }
        class Dog extends Animal {
            public Dog(String name) {
                super(name);
            }

            @Override
            public void speak() {
                System.out.println("Гав-гав!");
            }
        }
        class Cat extends Animal {

            public Cat(String name) {
                super(name);
            }

            @Override
            public void speak() {
                System.out.println("Мяу-мяу!");
            }
        }
    }
}


