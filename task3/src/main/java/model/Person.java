package model;

public class Person extends Object {
    public Feeling feeling;

    public Person(String name, Feeling feeling) {
        super(name);
        this.feeling = feeling;
    }


    public Feeling getFeeling() {
        return feeling;
    }

    public void setFeeling(Feeling feeling) {
        this.feeling = feeling;
    }

    public String description(Feeling feeling) {
        if (feeling == Feeling.LAZY) {
            return "лениво";
        } else if (feeling == Feeling.HAPPY) {
            return "довольно";
        } else if (feeling == Feeling.SHOCK){
            return "шокированно";
        }
        return "так же";
    }

}
