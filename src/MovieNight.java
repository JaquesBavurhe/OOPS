interface watchable {
    void watch();
}

abstract class Movie implements watchable{
    String title;

    Movie(String title){
        this.title = title;
    }
}

class ActionMovie extends Movie{

    ActionMovie(String title){
        super(title);
    }

    @Override
    public void watch() {
        System.out.println("watching action movie "+ title);
    }
}

class ComedyMovie extends Movie{
    ComedyMovie(String title){
        super(title);
    }

    @Override
    public void watch() {
        System.out.println("watching comdey movie " + title);
    }
}

public class MovieNight {
    static void main() {
        Movie avengers = new ActionMovie("avengers end game");
        Movie bigBangTheory = new ComedyMovie("big bang theory 2020");

        avengers.watch();
        bigBangTheory.watch();
    }
}
