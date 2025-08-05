package lt.plugin;

import com.cobblemon.mod.common.api.data.ShowdownIdentifiable;
import com.cobblemon.mod.common.api.pokemon.PokemonSpecies;
import com.cobblemon.mod.common.pokemon.Species;
import com.google.common.collect.ImmutableMap;
import net.minecraft.util.Language;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

public class PokemonUtil {


    Map<String, String> values = new HashMap<>();

    Map<String,Species> speciesMap = new HashMap<>();

    public PokemonUtil() {
        InputStream resourceAsStream = Language.class.getResourceAsStream("/assets/cobblemon/lang/zh_cn.json");
        ImmutableMap.Builder<String, String> builder = ImmutableMap.builder();
        BiConsumer<String, String> biconsumer = builder::put;
        Language.load(resourceAsStream,biconsumer);
        values = new HashMap(builder.build());

        for (Species species : PokemonSpecies.INSTANCE.getSpecies()) {
            speciesMap.put(getTranslatedName(species),species);
        }

    }



    public String getTranslatedName(Species species){
        String replace = ShowdownIdentifiable.Companion.getREGEX$common().replace(species.getName().toLowerCase(), "");
        String s = species.getResourceIdentifier().getNamespace() + ".species." + replace+".name";
        return values.getOrDefault(s,species.getTranslatedName().getString());
    }


    public Species getSpecies(String translatedName){
        return speciesMap.getOrDefault(translatedName,null);
    }




}
