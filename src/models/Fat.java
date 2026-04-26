package models;

public class Fat extends Abstract {
    public String fatty;
    public int calories;
    public final int MAX_CALORIES = 100000;

    public Fat(String fatty) {
        // 10,000 here is the default calories for all fatties
        this(fatty, 10000);
    }

    public Fat(String fatty, int calories) {
        super("abstract");
        this.fatty = fatty;
        this.calories = calories;
    }

    @Override
    public void print() {
        super.print();
        System.out.println("It is a " + fatty + " and has " + calories + " calories." + " The max calories is " + MAX_CALORIES);
    }

}
