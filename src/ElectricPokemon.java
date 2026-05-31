import java.util.List;

public class ElectricPokemon extends Pokemon {


    public ElectricPokemon(String name, int level, int hp, String food, String sound) {
        super(name, level, hp, food, sound);
    }

    @Override
    public List<String> getAttacks() {
        return List.of();
    }
}
