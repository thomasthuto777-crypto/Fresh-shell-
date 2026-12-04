package com.thuto.freshshelf;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PantrySearch {
    private PantrySearch() { }

    public static List<Ingredient> filter(List<Ingredient> pantry, String query) {
        String term = query == null ? "" : query.trim().toLowerCase(Locale.ROOT);
        List<Ingredient> matches = new ArrayList<>();
        for (Ingredient ingredient : pantry) {
            String name = ingredient.name == null ? "" : ingredient.name.toLowerCase(Locale.ROOT);
            if (name.contains(term)) matches.add(ingredient);
        }
        return matches;
    }
}
