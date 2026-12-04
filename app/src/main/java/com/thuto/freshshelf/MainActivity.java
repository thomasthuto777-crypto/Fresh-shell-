package com.thuto.freshshelf;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.EditText;
import android.text.TextWatcher;
import android.text.Editable;

import java.util.List;

public class MainActivity extends NavigationActivity {
    private DatabaseHelper databaseHelper;
    private ListView pantryList;
    private TextView emptyText;
    private EditText searchInput;
    private List<Ingredient> pantry = new java.util.ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        databaseHelper = new DatabaseHelper(this);
        pantryList = findViewById(R.id.pantryList);
        emptyText = findViewById(R.id.emptyText);
        searchInput = findViewById(R.id.searchInput);
        searchInput.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) { }
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) { showFilteredPantry(); }
            @Override public void afterTextChanged(Editable value) { }
        });
        Button addButton = findViewById(R.id.addButton);
        Button suggestedButton = findViewById(R.id.suggestedButton);
        Button settingsButton = findViewById(R.id.settingsButton);

        addButton.setOnClickListener(v -> startActivity(new Intent(this, IngredientFormActivity.class)));
        suggestedButton.setOnClickListener(v -> startActivity(new Intent(this, SuggestedRecipesActivity.class)));
        settingsButton.setOnClickListener(v -> startActivity(new Intent(this, SettingsActivity.class)));
        pantryList.setOnItemClickListener((parent, view, position, id) -> {
            Ingredient ingredient = (Ingredient) parent.getItemAtPosition(position);
            Intent intent = new Intent(this, IngredientFormActivity.class);
            intent.putExtra("ingredient_id", ingredient.id);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadPantry();
    }

    private void loadPantry() {
        pantry = databaseHelper.getAllIngredients();
        showFilteredPantry();
    }

    private void showFilteredPantry() {
        List<Ingredient> visible = PantrySearch.filter(pantry, searchInput.getText().toString());
        pantryList.setAdapter(new PantryAdapter(this, visible));
        emptyText.setText(pantry.isEmpty() ? "Your pantry is empty. Add an ingredient."
                : "No ingredients match this search.");
        emptyText.setVisibility(visible.isEmpty() ? View.VISIBLE : View.GONE);
    }
}
