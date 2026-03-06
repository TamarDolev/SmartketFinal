package com.example.smartketfinal;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.smartketfinal.adapter.CartAdapter;
import com.example.smartketfinal.model.CartItem;
import com.example.smartketfinal.repository.CartRepository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Locale;

public class MainActivity extends AppCompatActivity implements CartAdapter.OnCartActionListener {

    private RecyclerView recyclerViewCart;
    private TextView tvTotal;
    private TextView tvEmptyCart;

    private Button btnCompareProducts;
    private Button btnAddProduct;
    private Button btnSortByPrice;
    private Button btnSortByName;

    private CartAdapter cartAdapter;
    private ArrayList<CartItem> cartItems;
    private CartRepository cartRepository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerViewCart = findViewById(R.id.recyclerViewCart);
        tvTotal = findViewById(R.id.tvTotal);
        tvEmptyCart = findViewById(R.id.tvEmptyCart);

        btnCompareProducts = findViewById(R.id.btnCompareProducts);
        btnAddProduct = findViewById(R.id.btnAddProduct);
        btnSortByPrice = findViewById(R.id.btnSortByPrice);
        btnSortByName = findViewById(R.id.btnSortByName);

        cartRepository = CartRepository.getInstance();
        cartItems = cartRepository.getCartItems();

        cartAdapter = new CartAdapter(cartItems, this);
        recyclerViewCart.setLayoutManager(new LinearLayoutManager(this));
        recyclerViewCart.setAdapter(cartAdapter);

        updateTotal();
        updateEmptyCartState();

        btnCompareProducts.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ProductComparisonActivity.class);
            startActivity(intent);
        });

        btnAddProduct.setOnClickListener(v -> showAddProductDialog());

        btnSortByPrice.setOnClickListener(v -> {
            Collections.sort(cartItems, Comparator.comparingDouble(CartItem::getUnitPrice));
            cartAdapter.notifyDataSetChanged();
            Toast.makeText(this, "Sorted by price", Toast.LENGTH_SHORT).show();
        });

        btnSortByName.setOnClickListener(v -> {
            Collections.sort(cartItems, Comparator.comparing(CartItem::getName));
            cartAdapter.notifyDataSetChanged();
            Toast.makeText(this, "Sorted by name", Toast.LENGTH_SHORT).show();
        });
    }

    private void showAddProductDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Add Product");

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        int padding = 40;
        layout.setPadding(padding, padding, padding, padding);

        EditText etName = new EditText(this);
        etName.setHint("Product name");
        layout.addView(etName);

        EditText etBrand = new EditText(this);
        etBrand.setHint("Brand");
        layout.addView(etBrand);

        EditText etPrice = new EditText(this);
        etPrice.setHint("Price");
        etPrice.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
        layout.addView(etPrice);

        builder.setView(layout);

        builder.setPositiveButton("Add", (dialog, which) -> {
            String name = etName.getText().toString().trim();
            String brand = etBrand.getText().toString().trim();
            String priceText = etPrice.getText().toString().trim();

            if (name.isEmpty() || brand.isEmpty() || priceText.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            double price;
            try {
                price = Double.parseDouble(priceText);
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Invalid price", Toast.LENGTH_SHORT).show();
                return;
            }

            int newId = cartItems.size() + 1;
            CartItem newItem = new CartItem(newId, name, brand, price, 1);

            cartRepository.addItem(newItem);
            cartAdapter.notifyItemInserted(cartItems.size() - 1);
            updateTotal();
            updateEmptyCartState();

            Toast.makeText(this, "Product added", Toast.LENGTH_SHORT).show();
        });

        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());

        builder.show();
    }

    private void updateTotal() {
        double total = cartRepository.getCartTotal();
        tvTotal.setText(String.format(Locale.getDefault(), "Total: ₪%.2f", total));
    }

    private void updateEmptyCartState() {
        if (cartItems.isEmpty()) {
            recyclerViewCart.setVisibility(RecyclerView.GONE);
            tvEmptyCart.setVisibility(TextView.VISIBLE);
            tvTotal.setVisibility(TextView.GONE);
        } else {
            recyclerViewCart.setVisibility(RecyclerView.VISIBLE);
            tvEmptyCart.setVisibility(TextView.GONE);
            tvTotal.setVisibility(TextView.VISIBLE);
        }
    }

    @Override
    public void onPlusClick(int position) {
        cartRepository.increaseQuantity(position);
        cartAdapter.notifyItemChanged(position);
        updateTotal();
    }

    @Override
    public void onMinusClick(int position) {
        cartRepository.decreaseQuantity(position);
        cartAdapter.notifyItemChanged(position);
        updateTotal();
    }

    @Override
    public void onDeleteClick(int position) {
        cartRepository.removeItem(position);
        cartAdapter.notifyItemRemoved(position);
        cartAdapter.notifyItemRangeChanged(position, cartItems.size());
        updateTotal();
        updateEmptyCartState();

        Toast.makeText(this, "Item removed from cart", Toast.LENGTH_SHORT).show();
    }
}