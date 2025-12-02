package com.market.cart;

import com.market.bookitem.Book;

public class CartItem {

    private Book itemBook;
    private String bookID;
    private int quantity;
    private int totalPrice;
    private boolean favorite = false;  // 즐겨찾기 추가

    public CartItem() {
    }

    public CartItem(Book booklist) {
        this.itemBook = booklist;
        this.bookID = booklist.getBookId();
        this.quantity = 1;
        updateTotalPrice();
    }

    public Book getItemBook() { return itemBook; }
    public void setItemBook(Book itemBook) { this.itemBook = itemBook; }

    public String getBookID() { return bookID; }
    public void setBookID(String bookID) { 
        this.bookID = bookID;
        updateTotalPrice();
    }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { 
        this.quantity = quantity;
        updateTotalPrice();
    }

    public int getTotalPrice() { return totalPrice; }
    public void setTotalPrice(int totalPrice) { this.totalPrice = totalPrice; }

    public void updateTotalPrice() {
        totalPrice = this.itemBook.getUnitPrice() * this.quantity;
    }

    // ------------------------------
    // 즐겨찾기 기능
    // ------------------------------
    public boolean isFavorite() { return favorite; }
    public void setFavorite(boolean favorite) { this.favorite = favorite; }
}
