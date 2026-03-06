package com.example.smartketfinal;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.smartketfinal.adapter.ProductComparisonAdapter;
import com.example.smartketfinal.data.FakeDataSource;
import com.example.smartketfinal.model.CartItem;
import com.example.smartketfinal.model.ProductComparison;
import com.example.smartketfinal.repository.CartRepository;

import java.util.ArrayList;

public class ProductComparisonActivity extends AppCompatActivity {

    private RecyclerView recyclerViewComparison;
    private Button btnBack;

    private ProductComparisonAdapter comparisonAdapter;
    private ArrayList<ProductComparison> comparisonList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_comparison);

        recyclerViewComparison = findViewById(R.id.recyclerViewComparison);
        btnBack = findViewById(R.id.btnBack);

        ArrayList<CartItem> cartItems = CartRepository.getInstance().getCartItems();
        comparisonList = FakeDataSource.getProductComparisonsForCart(cartItems);

        comparisonAdapter = new ProductComparisonAdapter(comparisonList);
        recyclerViewComparison.setLayoutManager(new LinearLayoutManager(this));
        recyclerViewComparison.setAdapter(comparisonAdapter);

        btnBack.setOnClickListener(v -> finish());
    }
}