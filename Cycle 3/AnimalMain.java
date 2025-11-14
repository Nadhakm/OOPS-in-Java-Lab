import animalpackage.herbivorous.Cow;
import animalpackage.herbivorous.Elephant;
import animalpackage.carnivorous.Bear;
import animalpackage.carnivorous.Lion;

public class AnimalMain
{
    public static void main(String[] args)
    {
        Cow cow=new Cow();
        Elephant elephant=new Elephant();
        Bear bear=new Bear();
        Lion lion=new Lion();

        cow.get_crying();
        cow.get_eating_types();
        elephant.get_crying();
        elephant.get_eating_types();

        bear.get_crying();
        bear.get_eating_types();
        lion.get_crying();
        lion.get_eating_types();
    }
}