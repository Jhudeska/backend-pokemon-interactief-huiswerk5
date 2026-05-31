import java.util.List;

abstract class Pokemon {

    String name;
    int level;
    int hp;
    String food;
    String sound;

    public Pokemon(String name, int level, int hp, String food, String sound) {
        this.name = name;
        this.level = level;
        this.hp = hp;
        this.food = food;
        this.sound = sound;
    }

    public String getType() {
        return "";
    }

    public String getName() {
        return "";
    }

    public int getLevel() {
        return 1;
    }

    public int getHp() {
        return 1;
    }

    public String getFood() {
        return "";
    }

    public String getSound() {
        return "";
    }

    public void pyroBall(Pokemon pokemon, Pokemon gymPokemon) {
    }

    public void fireLash(Pokemon pokemon, Pokemon gymPokemon) {
    }

    public void flameThrower(Pokemon pokemon, Pokemon gymPokemon) {
    }

    public void surf(Pokemon pokemon, Pokemon gymPokemon) {
    }

    public abstract List<String> getAttacks();

    public void rainDance(Pokemon gymPokemon, Pokemon pokemon) {
    }

    public void hydroCanon(Pokemon gymPokemon, Pokemon pokemon) {
    }

    public void hydroPump(Pokemon gymPokemon, Pokemon pokemon) {
    }

    public void voltTackle(Pokemon gymPokemon, Pokemon pokemon) {
    }

    public void thunder(Pokemon gymPokemon, Pokemon pokemon) {
    }

    public void electroBall(Pokemon gymPokemon, Pokemon pokemon) {
    }

    public void thunderPunch(Pokemon gymPokemon, Pokemon pokemon) {
    }

    public void leafStorm(Pokemon pokemon, Pokemon gymPokemon) {
    }

    public void solarBeam(Pokemon pokemon, Pokemon gymPokemon) {
    }

    public void leechSeed(Pokemon pokemon, Pokemon gymPokemon) {
    }

    public void leaveBlade(Pokemon pokemon, Pokemon gymPokemon) {
    }

    protected void setHp(int i) {
    }
}
