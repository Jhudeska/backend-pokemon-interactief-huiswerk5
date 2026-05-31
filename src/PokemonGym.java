import java.util.List;

public interface PokemonGym {

    void enteredTheGym(PokemonTrainer player1);
    void printPokemon(List<Pokemon> pokemons);
    Pokemon selectPokemon(String pokemon, PokemonTrainer trainer);
    void fightRound(PokemonTrainer trainer, PokemonGymOwner owner, Pokemon pokemon, Pokemon gymPokemon);
    Pokemon chooseGymPokemon(PokemonGymOwner gymOwner);
    Pokemon choosePokemon(PokemonTrainer trainer);
    int randomAttackByGymOwner();
    String chooseAttackPlayer(Pokemon p);
    void performAttackPlayer(Pokemon pokemon, Pokemon gymPokemon, String attack);
    void gymOwnerAttacks(Pokemon gymPokemon, Pokemon pokemon);
    void attackOrChange(Pokemon pokemon, Pokemon gymPokemon, PokemonTrainer trainer, PokemonGymOwner gym);

    void surf(Pokemon name, Pokemon enemy);
    void fireLash(Pokemon name, Pokemon enemy);
    void leafStorm(Pokemon name, Pokemon enemy);
    void hydroPump(Pokemon name, Pokemon enemy);
    void thunderPunch(Pokemon name, Pokemon enemy);
    void electroBall(Pokemon name, Pokemon enemy);
    void solarBeam(Pokemon name, Pokemon enemy);
    void flameThrower(Pokemon name, Pokemon enemy);
    void hydroCanon(Pokemon name, Pokemon enemy);
    void pyroBall(Pokemon name, Pokemon enemy);
    void thunder(Pokemon name, Pokemon enemy);
    void rainDance(Pokemon name, Pokemon enemy);
    void leechSeed(Pokemon name, Pokemon enemy);
    void leaveBlade(Pokemon name, Pokemon enemy);
    void inferno(Pokemon name, Pokemon enemy);
    void voltTackle(Pokemon name, Pokemon enemy);
}
